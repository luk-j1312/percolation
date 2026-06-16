# Percolation

## Overview
This project models **percolation**, a process used to study connectivity in systems with randomly distributed open and blocked components.

Examples include:
- Determining the fraction of metallic material needed for a composite to conduct electricity
- Modeling whether water can flow through porous rock or soil

The goal is to determine when a system transitions from mostly disconnected to connected.

## The Model
The percolation system is represented as an **n-by-n grid** of sites.

Each site is either:
- **Open**, allows flow
- **Blocked**, prevents flow

A **full site** is an open site connected to the top row through a chain of adjacent open sites.

Adjacency is defined using four directions:
- Up
- Down
- Left
- Right

The system **percolates** if at least one full site exists in the bottom row. In other words, the system percolates when there is a continuous path of open sites from the top to the bottom.

## Problem
Each site is independently open with probability **p** and blocked with probability **1 − p**.

Key observations:
- When **p = 0**, no sites are open, so the system does **not** percolate
- When **p = 1**, all sites are open, so the system **does** percolate

As grid size increases, there exists a critical threshold **p\*** called the **percolation threshold**:

- If **p < p\***, the system almost never percolates  
- If **p > p\***, the system almost always percolates  

The exact threshold cannot be solved analytically for many systems, so it must be estimated computationally.

## Implementation
This project simulates percolation using:
- An **n-by-n grid**
- Random site opening
- Connectivity tracking using **Union-Find (Disjoint Sets)**

The program repeatedly opens random blocked sites until the system percolates.

## Features
- Open sites dynamically
- Check whether a site is open
- Check whether a site is full
- Determine whether the system percolates
- Estimate the percolation threshold through simulation

## Concepts Used
- Monte Carlo simulation
- Probability and statistics
- Union-Find / Disjoint Set data structure
- Graph connectivity
- Algorithmic performance optimization

## Purpose
This assignment demonstrates how randomized simulation and efficient connectivity algorithms can be used to study phase transitions in physical systems.