import edu.princeton.cs.algs4.StdRandom;
import edu.princeton.cs.algs4.StdStats;
import edu.princeton.cs.algs4.Stopwatch;

public class PercolationStats {

    //  constant in confidence intervals is used twice, so make it a
    //  global variable
    private static final double CONFIDENCE_LEVEL = 1.96;

    //  array to keep track of all trial results (fraction of open sites)
    private double[] results;

    //  number of trials to simulate
    private int trials;


    //  perform independent trials on an n-by-n grid
    public PercolationStats(int n, int trials) {
        if (n <= 0) {
            throw new IllegalArgumentException("Grid dimensions must be positive.");
        }
        if (trials <= 0) {
            throw new IllegalArgumentException("Number of trials must be positive.");
        }

        this.trials = trials;
        results = new double[trials];

        //  run MC simulations
        for (int i = 0; i < trials; i++) {
            Percolation p = new Percolation(n);

            while (!p.percolates()) {
                int randomRow = StdRandom.uniformInt(n);
                int randomCol = StdRandom.uniformInt(n);
                while (p.isOpen(randomRow, randomCol)) {
                    randomRow = StdRandom.uniformInt(n);
                    randomCol = StdRandom.uniformInt(n);
                }
                p.open(randomRow, randomCol);
            }

            results[i] = (double) (p.numberOfOpenSites()) / (n * n);
        }
    }

    //  sample mean of percolation threshold
    public double mean() {
        return StdStats.mean(results);
    }

    //  sample standard deviation of percolation threshold
    public double stddev() {
        return StdStats.stddev(results);
    }

    //  low endpoint of 95% confidence interval
    public double confidenceLow() {
        double SE = (CONFIDENCE_LEVEL * stddev()) / (Math.sqrt(trials));
        return (mean() - SE);
    }

    //  high endpoint of 95% confidence interval
    public double confidenceHigh() {
        double SE = (CONFIDENCE_LEVEL * stddev()) / (Math.sqrt(trials));
        return (mean() + SE);
    }

    //  test client
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        int trials = Integer.parseInt(args[1]);

        //  stopwatch object allows us to track time to run trials on nxn grid
        Stopwatch stopwatch = new Stopwatch();
        PercolationStats stats = new PercolationStats(n, trials);
        double time = stopwatch.elapsedTime();

        //  6 digits after decimal and 3 for elapsed time
        System.out.printf("mean()           = %.6f%n", stats.mean());
        System.out.printf("stddev()         = %.6f%n", stats.stddev());
        System.out.printf("confidenceLow()  = %.6f%n", stats.confidenceLow());
        System.out.printf("confidenceHigh() = %.6f%n", stats.confidenceHigh());
        System.out.printf("elapsed time     = %.3f%n", time);
    }
}
