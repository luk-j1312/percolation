import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Percolation {

    //  simple way to keep track of grid dimension
    private int n;

    //  simple way to keep track of number of open sites
    private int openings;

    //  tracks what sites are blocked (false) and open (true)
    private boolean[][] sites;

    //  uses quick-find and weighted quick-union on sites
    private WeightedQuickUnionUF uf;

    //  index for top row elements
    private int topIndex;

    //  index for low row elements
    private int lowIndex;


    //  creates n-by-n grid, with all sites initially blocked
    public Percolation(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Invalid grid dimensions.");
        }

        this.n = n;
        this.openings = 0;

        //  all entries are false by default
        sites = new boolean[n][n];

        //  add two indices on top of what already cover grid
        topIndex = n * n;
        lowIndex = n * n + 1;

        //  number of elements plus 2 that track top and bottom rows
        uf = new WeightedQuickUnionUF(n * n + 2);
    }

    //  opens the site (row, col) if it is not open already
    public void open(int row, int col) {
        validate(row, col);
        if (!sites[row][col]) openings++;
        else return;
        sites[row][col] = true;

        int p = getIndex(row, col);

        if (row == 0) uf.union(p, topIndex);
        if (row == n - 1) uf.union(p, lowIndex);

        if (row > 0 && isOpen(row - 1, col)) {
            int q = getIndex(row - 1, col);
            uf.union(p, q);
        }

        if (col > 0 && isOpen(row, col - 1)) {
            int q = getIndex(row, col - 1);
            uf.union(p, q);
        }

        if (col < n - 1 && isOpen(row, col + 1)) {
            int q = getIndex(row, col + 1);
            uf.union(p, q);
        }

        if (row < n - 1 && isOpen(row + 1, col)) {
            int q = getIndex(row + 1, col);
            uf.union(p, q);
        }
    }

    //  is the site (row, col) open?
    public boolean isOpen(int row, int col) {
        validate(row, col);
        return sites[row][col];
    }

    //  is the site (row, col) full?
    public boolean isFull(int row, int col) {
        validate(row, col);

        int p = getIndex(row, col);
        return (uf.find(p) == uf.find(topIndex));
    }

    //  returns the number of open sites
    public int numberOfOpenSites() {
        return openings;
    }

    //  does the system percolate?
    public boolean percolates() {
        return (uf.find(topIndex) == uf.find(lowIndex));
    }

    //  returns a 1-D union–find index
    private int getIndex(int row, int col) {
        return (row * n) + col;
    }

    //  returns whether indices are valid
    private void validate(int row, int col) {
        if (row < 0 || row > n - 1 || col < 0 || col > n - 1) {
            throw new
                    IllegalArgumentException("Invalid index. "
                                                     + "Indices are "
                                                     + "bounded [0, n-1]");
        }
    }

    //  unit testing (optional for this class)
    public static void main(String[] args) {
    }

}
