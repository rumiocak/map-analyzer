# Map Analyzer 🗺️

A Java-based road network analysis tool developed for BBM104: Introduction to Programming Laboratory II at Hacettepe University.

## About the Project

This project analyzes road maps using two classic graph algorithms: **Dijkstra's Algorithm** for finding the fastest route, and a **Minimum Spanning Tree (MST)** approach for building a barely connected map. It then compares both maps statistically.

## Features

- **Fastest Route** — Finds the shortest path between two points using Dijkstra's Algorithm
- **Barely Connected Map** — Builds a minimum spanning tree (no cycles, minimum total road length) using Union-Find data structure with path compression
- **Analysis** — Compares construction material usage and route distances between the original and barely connected maps

## Algorithms

- **Dijkstra's Algorithm** — Shortest path with priority queue, tie-broken by road ID
- **Kruskal-like MST** — Roads sorted by distance (then ID), cycles detected via Union-Find
- **Union-Find with Path Compression** — Efficient cycle detection during MST construction

## Technologies

- Java 8
- Object-Oriented Programming
- JavaDoc commenting style

## How to Run

```bash
javac *.java
java -cp . MapAnalyzer input.txt output.txt
```

## Input Format

```
StartPoint[tab]EndPoint
Point1[tab]Point2[tab]Distance[tab]ID
...
```

## Output

1. Fastest route on the original map
2. Roads in the barely connected map
3. Fastest route on the barely connected map
4. Comparative analysis (distance and construction material ratios)

## Course

**BBM104** - Introduction to Programming Laboratory II  
Hacettepe University, Spring 2024
