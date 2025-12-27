# 🚇 Smart Metro Navigator: Pro Edition

A high-performance transit routing engine implemented in Java. This system models a complex metropolitan subway network and calculates the most efficient travel paths while accounting for real-time constraints like station maintenance and line-change penalties.


Unlike standard pathfinding projects, this engine includes:
* **Dynamic Rerouting**: Recalculates paths in real-time if a station is flagged as "Under Maintenance" (Node Blocking).
* **Transfer Penalty Logic**: Adds a 5-minute time weight to routes requiring a line change, accurately simulating real-world platform transfers.
* **Weighted Multi-Line Graph**: Supports multiple distinct lines (Yellow, Blue, Magenta) within a single integrated network.

## 🛠️ Technical Architecture & DSA
This project demonstrates mastery of advanced Data Structures and Algorithms:

* **Graph Structure**: Implemented using an **Adjacency List** with a `HashMap<String, Station>`. This provides $O(1)$ average-case lookup and efficient neighbor traversal.
* **Dijkstra's Algorithm**: The core engine uses a greedy approach to guarantee mathematical optimality for the fastest route.
* **PriorityQueue Optimization**: Optimized search complexity to $O((E + V) \log V)$ by utilizing a Min-Heap for node exploration.
* **Backtracking**: Reconstructs the full path including the specific metro lines used for each segment of the journey.



## 💻 How to Run
1. **Compile**:
   ```bash
   javac MetroNavigator.java

## 2.Execute:

Bash

java MetroNavigator



## Live Demonstration Logic
Test Case: The "Rajiv Chowk" Hub Closure

Run the program and enter Rajiv Chowk when asked for maintenance.

Set Start as Kashmere Gate and Destination as Noida City Centre.

Result: The system will intelligently avoid the blocked interchange and find an alternative route (e.g., via the Magenta line), proving the resilience of the algorithm.

## Future Scalability
BFS Implementation: Adding a Breadth-First Search toggle to allow users to choose between "Fastest Route" vs. "Fewest Stops."

Real-time API Integration: Connecting to live transit APIs to automate station status updates.

Visual GUI: Developing a JavaFX frontend to render the graph and the calculated path visually.