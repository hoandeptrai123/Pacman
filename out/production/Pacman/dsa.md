# DSA (Data Structures & Algorithms) trong Project Pacman

## Tổng Quan

Project Pacman sử dụng các cấu trúc dữ liệu và thuật toán nâng cao để tạo nên một hệ thống pathfinding và navigation thông minh cho ghosts và Pacman.

---

## 1. Data Structures (Cấu Trúc Dữ Liệu)

### 1.1. Graph (Đồ Thị)

**Mục đích**: Chuyển đổi tile map thành graph structure để hỗ trợ pathfinding.

#### 1.1.1. Graph Representation - Adjacency List

**File**: `core/graph/Graph.java`

```java
public class Graph {
    // Adjacency List: Map<Node, List<Edge>>
    private final Map<Node, List<Edge>> adjacencyList;
    private final Map<String, Node> nodeMap;  // Fast lookup: "gridX,gridY" -> Node
    
    public Graph() {
        this.adjacencyList = new HashMap<>();
        this.nodeMap = new HashMap<>();
    }
}
```

**Cấu trúc**:
- **Adjacency List**: `Map<Node, List<Edge>>` - Mỗi node có danh sách các edge kết nối
- **Node Map**: `Map<String, Node>` - Lookup nhanh node theo grid coordinates

**Ưu điểm**:
- **Space Complexity**: O(V + E) - Chỉ lưu các edge thực sự tồn tại
- **Neighbor Lookup**: O(1) average case với HashMap
- **Memory Efficient**: Không lưu các edge không tồn tại (như adjacency matrix)

**Ví dụ**:
```
Node(5,5) -> [Edge(Node(5,4)), Edge(Node(6,5)), Edge(Node(5,6))]
Node(5,4) -> [Edge(Node(5,5)), Edge(Node(5,3))]
...
```

#### 1.1.2. Node (Nút)

**File**: `core/graph/Node.java`

```java
public class Node {
    private final int x;        // Pixel X coordinate
    private final int y;        // Pixel Y coordinate
    private final int gridX;    // Grid X coordinate
    private final int gridY;    // Grid Y coordinate
    
    // Immutable - không thể thay đổi sau khi tạo
}
```

**Đặc điểm**:
- **Immutable**: `final` fields, không có setters
- **Dual Coordinates**: Lưu cả pixel và grid coordinates
- **Equals & HashCode**: Override để dùng trong HashMap/HashSet

#### 1.1.3. Edge (Cạnh)

**File**: `core/graph/Edge.java`

```java
public class Edge {
    private final Node target;  // Node đích
    private final double cost; // Cost để đi qua edge này
    
    public Edge(Node target, double cost) {
        this.target = target;
        this.cost = cost;
    }
}
```

**Đặc điểm**:
- **Weighted Edge**: Có cost (mặc định 1.0)
- **Bidirectional**: Graph được xây dựng bidirectional (có thể đi 2 chiều)

### 1.2. Collections Sử Dụng

#### 1.2.1. HashMap

**Sử dụng trong**:
- `Graph.adjacencyList`: O(1) lookup nodes
- `Graph.nodeMap`: O(1) lookup node theo grid coordinates
- `AStar.gScore`, `AStar.fScore`: O(1) lookup scores
- `BFS.parentMap`: O(1) lookup parent nodes

**Time Complexity**:
- Insert: O(1) average, O(n) worst case
- Lookup: O(1) average, O(n) worst case
- Delete: O(1) average, O(n) worst case

#### 1.2.2. HashSet

**Sử dụng trong**:
- `BFS.visited`: O(1) check visited nodes
- `AStar.closedSet`: O(1) check explored nodes
- `Dijkstra.visited`: O(1) check visited nodes
- `Graph.getAllNodes()`: Return Set<Node>

**Time Complexity**:
- Add: O(1) average, O(n) worst case
- Contains: O(1) average, O(n) worst case
- Remove: O(1) average, O(n) worst case

#### 1.2.3. PriorityQueue

**Sử dụng trong**:
- `AStar.openSet`: Priority queue cho nodes cần explore
- `Dijkstra.priorityQueue`: Priority queue cho nodes cần explore

**Time Complexity**:
- Insert: O(log n)
- Extract Min: O(log n)
- Peek: O(1)

**Implementation**: Java's `PriorityQueue` sử dụng binary heap

#### 1.2.4. Queue (LinkedList)

**Sử dụng trong**:
- `BFS.queue`: Queue cho BFS traversal

**Time Complexity**:
- Enqueue: O(1)
- Dequeue: O(1)
- Peek: O(1)

**Implementation**: Java's `LinkedList` implements `Queue`

#### 1.2.5. ArrayList

**Sử dụng trong**:
- `Graph.adjacencyList`: List<Edge> cho mỗi node
- Path reconstruction: List<Node> cho path

**Time Complexity**:
- Add: O(1) amortized
- Get: O(1)
- Remove: O(n)

---

## 2. Algorithms (Thuật Toán)

### 2.1. Breadth-First Search (BFS)

**File**: `core/pathfinding/BFS.java`

**Mục đích**: Tìm đường đi ngắn nhất trong unweighted graph.

#### 2.1.1. Algorithm

```java
public List<Node> findPath(Node start, Node target) {
    Queue<Node> queue = new LinkedList<>();
    Map<Node, Node> parentMap = new HashMap<>();
    Set<Node> visited = new HashSet<>();
    
    queue.offer(start);
    visited.add(start);
    
    while (!queue.isEmpty()) {
        Node current = queue.poll();
        
        if (current.equals(target)) {
            return reconstructPath(parentMap, start, target);
        }
        
        for (Node neighbor : graph.getNeighbors(current)) {
            if (!visited.contains(neighbor)) {
                visited.add(neighbor);
                parentMap.put(neighbor, current);
                queue.offer(neighbor);
            }
        }
    }
    
    return Collections.emptyList(); // No path found
}
```

#### 2.1.2. Time & Space Complexity

- **Time Complexity**: O(V + E)
  - V: Số lượng nodes
  - E: Số lượng edges
  - Mỗi node và edge được visit đúng 1 lần

- **Space Complexity**: O(V)
  - Queue: O(V) worst case
  - Visited set: O(V)
  - Parent map: O(V)

#### 2.1.3. Sử dụng trong Project

- **Frightened Ghosts**: Dùng BFS cho random movement
- **Clyde (Random Strategy)**: Dùng BFS khi random
- **Simple Pathfinding**: Khi không cần heuristic

**Ưu điểm**:
- Đơn giản, dễ implement
- Guarantee shortest path trong unweighted graph
- Không cần heuristic function

**Nhược điểm**:
- Chỉ phù hợp unweighted graph
- Có thể explore nhiều nodes không cần thiết

### 2.2. A* (A-Star) Algorithm

**File**: `core/pathfinding/AStar.java`

**Mục đích**: Tìm đường đi tối ưu với heuristic function.

#### 2.2.1. Algorithm

```java
public List<Node> findPath(Node start, Node target) {
    PriorityQueue<AStarNode> openSet = new PriorityQueue<>();
    Map<Node, Node> cameFrom = new HashMap<>();
    Map<Node, Double> gScore = new HashMap<>();  // Cost from start
    Map<Node, Double> fScore = new HashMap<>();  // gScore + heuristic
    
    gScore.put(start, 0.0);
    fScore.put(start, heuristic(start, target));
    openSet.offer(new AStarNode(start, fScore.get(start)));
    
    while (!openSet.isEmpty()) {
        Node current = openSet.poll().node;
        
        if (current.equals(target)) {
            return reconstructPath(cameFrom, start, target);
        }
        
        for (Node neighbor : graph.getNeighbors(current)) {
            double tentativeGScore = gScore.get(current) + 
                                     graph.getEdgeCost(current, neighbor);
            
            if (!gScore.containsKey(neighbor) || 
                tentativeGScore < gScore.get(neighbor)) {
                cameFrom.put(neighbor, current);
                gScore.put(neighbor, tentativeGScore);
                fScore.put(neighbor, tentativeGScore + heuristic(neighbor, target));
                openSet.offer(new AStarNode(neighbor, fScore.get(neighbor)));
            }
        }
    }
    
    return Collections.emptyList();
}
```

#### 2.2.2. Heuristic Function - Manhattan Distance

```java
private double heuristic(Node a, Node b) {
    // Manhattan distance: |x1 - x2| + |y1 - y2|
    return Math.abs(a.getGridX() - b.getGridX()) + 
           Math.abs(a.getGridY() - b.getGridY());
}
```

**Đặc điểm**:
- **Admissible**: Không bao giờ overestimate (đảm bảo optimal)
- **Consistent**: Thỏa mãn triangle inequality
- **Fast**: O(1) calculation

#### 2.2.3. Time & Space Complexity

- **Time Complexity**: O(b^d)
  - b: Branching factor (số neighbors trung bình)
  - d: Depth của solution
  - Với heuristic tốt, thực tế nhanh hơn nhiều so với BFS

- **Space Complexity**: O(V)
  - Open set: O(V) worst case
  - Closed set: O(V)
  - Maps: O(V)

#### 2.2.4. Sử dụng trong Project

- **Blinky (Chase Strategy)**: Dùng A* để chase trực tiếp
- **Pinky (Ambush Strategy)**: Dùng A* để đi đến ambush point
- **Inky (Support Strategy)**: Dùng A* cho complex pathfinding
- **Chase State**: Dùng A* cho intelligent ghost movement

**Ưu điểm**:
- Intelligent: Sử dụng heuristic để guide search
- Optimal: Tìm được optimal path (với admissible heuristic)
- Efficient: Thường nhanh hơn BFS/Dijkstra

**Nhược điểm**:
- Cần heuristic function
- Phức tạp hơn BFS

### 2.3. Dijkstra's Algorithm

**File**: `core/pathfinding/Dijkstra.java`

**Mục đích**: Tìm đường đi ngắn nhất trong weighted graph.

#### 2.3.1. Algorithm

```java
public List<Node> findPath(Node start, Node target) {
    PriorityQueue<DijkstraNode> priorityQueue = new PriorityQueue<>();
    Map<Node, Double> distances = new HashMap<>();
    Map<Node, Node> previous = new HashMap<>();
    Set<Node> visited = new HashSet<>();
    
    distances.put(start, 0.0);
    priorityQueue.offer(new DijkstraNode(start, 0.0));
    
    while (!priorityQueue.isEmpty()) {
        Node current = priorityQueue.poll().node;
        
        if (visited.contains(current)) continue;
        visited.add(current);
        
        if (current.equals(target)) {
            return reconstructPath(previous, start, target);
        }
        
        for (Node neighbor : graph.getNeighbors(current)) {
            if (visited.contains(neighbor)) continue;
            
            double edgeCost = graph.getEdgeCost(current, neighbor);
            double newDistance = distances.get(current) + edgeCost;
            
            if (!distances.containsKey(neighbor) || 
                newDistance < distances.get(neighbor)) {
                distances.put(neighbor, newDistance);
                previous.put(neighbor, current);
                priorityQueue.offer(new DijkstraNode(neighbor, newDistance));
            }
        }
    }
    
    return Collections.emptyList();
}
```

#### 2.3.2. Time & Space Complexity

- **Time Complexity**: O((V + E) log V)
  - V: Số nodes
  - E: Số edges
  - log V: Priority queue operations

- **Space Complexity**: O(V)
  - Priority queue: O(V)
  - Distance map: O(V)
  - Previous map: O(V)
  - Visited set: O(V)

#### 2.3.3. Sử dụng trong Project

- **Eaten State**: Ghost quay về start position
- **Uniform-cost movement**: Khi cần tính cost chính xác

**Ưu điểm**:
- Optimal: Tìm shortest path trong weighted graph
- Reliable: Luôn tìm được path nếu tồn tại

**Nhược điểm**:
- Chậm hơn A* (không có heuristic)
- Phức tạp hơn BFS

### 2.4. Graph Building Algorithm

**File**: `core/map/GraphBuilder.java`

**Mục đích**: Chuyển đổi tile map thành graph structure.

#### 2.4.1. Algorithm

```java
public Graph buildGraph() {
    Graph graph = new Graph();
    
    // Step 1: Tạo nodes cho tất cả walkable tiles
    for (int row = 0; row < tileMapLoader.getRowCount(); row++) {
        for (int col = 0; col < tileMapLoader.getColumnCount(); col++) {
            if (tileMapLoader.isWalkable(row, col)) {
                Node node = createNode(col, row);
                graph.addNode(node);
            }
        }
    }
    
    // Step 2: Connect adjacent nodes
    for (Node node : graph.getAllNodes()) {
        connectAdjacentNodes(graph, node, row, col);
    }
    
    return graph;
}

private void connectAdjacentNodes(Graph graph, Node node, int row, int col) {
    int[][] directions = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}}; // Up, Down, Left, Right
    
    for (int[] dir : directions) {
        int newRow = row + dir[1];
        int newCol = col + dir[0];
        
        if (tileMapLoader.isWalkable(newRow, newCol)) {
            Node neighbor = graph.getNode(newCol, newRow);
            if (neighbor == null) {
                neighbor = createNode(newCol, newRow);
                graph.addNode(neighbor);
            }
            graph.addEdge(node, neighbor);  // Bidirectional
        }
    }
}
```

#### 2.4.2. Time & Space Complexity

- **Time Complexity**: O(V + E)
  - V: Số walkable tiles
  - E: Số connections (thường 4 * V cho grid)

- **Space Complexity**: O(V + E)
  - Graph structure: O(V + E)

#### 2.4.3. Đặc điểm

- **Bidirectional Edges**: Mỗi edge được add 2 chiều
- **Grid-based**: Dựa trên tile map grid
- **Efficient Lookup**: Sử dụng HashMap cho O(1) lookup

### 2.5. Path Reconstruction

**Sử dụng trong**: Tất cả pathfinding algorithms

```java
private List<Node> reconstructPath(Map<Node, Node> parentMap, 
                                   Node start, Node target) {
    List<Node> path = new LinkedList<>();
    Node current = target;
    
    while (current != null) {
        path.add(0, current);  // Add to front
        current = parentMap.get(current);
    }
    
    return path;
}
```

**Time Complexity**: O(L) với L là length của path

---

## 3. So Sánh Các Algorithms

### 3.1. BFS vs A* vs Dijkstra

| Algorithm | Use Case | Time Complexity | Optimal | Heuristic |
|-----------|----------|----------------|---------|-----------|
| **BFS** | Unweighted graph, simple paths | O(V + E) | ✅ (unweighted) | ❌ |
| **A*** | Weighted graph, intelligent search | O(b^d) | ✅ (với admissible heuristic) | ✅ |
| **Dijkstra** | Weighted graph, uniform cost | O((V + E) log V) | ✅ | ❌ |

### 3.2. Khi Nào Dùng Algorithm Nào?

**BFS**:
- Frightened ghosts (random movement)
- Simple pathfinding
- Unweighted graph

**A***:
- Intelligent ghost chase
- Cần heuristic để guide search
- Weighted graph với heuristic tốt

**Dijkstra**:
- Eaten state (ghost về start)
- Cần optimal path trong weighted graph
- Không có heuristic

---

## 4. Data Structure Choices - Rationale

### 4.1. Tại Sao Dùng Adjacency List?

**So với Adjacency Matrix**:
- **Space**: O(V + E) vs O(V²) - Tiết kiệm memory
- **Sparse Graph**: Maze là sparse graph (ít connections)
- **Neighbor Lookup**: O(1) với HashMap

**So với Edge List**:
- **Neighbor Lookup**: O(1) vs O(E) - Nhanh hơn nhiều
- **Efficient**: Phù hợp cho pathfinding algorithms

### 4.2. Tại Sao Dùng PriorityQueue?

**Cho A* và Dijkstra**:
- **Extract Min**: O(log n) - Cần node có fScore/distance nhỏ nhất
- **Efficient**: Binary heap implementation
- **Standard**: Java's PriorityQueue đã optimize tốt

### 4.3. Tại Sao Dùng HashMap/HashSet?

**Cho Lookup Operations**:
- **O(1) Average**: Nhanh hơn ArrayList (O(n))
- **Visited Check**: Cần check nhanh trong pathfinding
- **Parent Map**: Cần lookup nhanh khi reconstruct path

---

## 5. Performance Analysis

### 5.1. Graph Building

**Time**: O(V + E) ≈ O(5V) cho grid (mỗi node có ~4 neighbors)
**Space**: O(V + E) ≈ O(5V)

**Với map 21x19 = 399 tiles**:
- Walkable tiles: ~200-250
- Edges: ~800-1000
- Memory: ~10-15KB (ước tính)

### 5.2. Pathfinding Performance

**BFS**:
- Worst case: O(V + E) = O(250 + 1000) = O(1250) operations
- Thực tế: Thường < 100 nodes được explore

**A***:
- Worst case: O(b^d) với b=4, d=20 → O(4^20) (lý thuyết)
- Thực tế: Với heuristic tốt, thường < 50 nodes được explore
- Nhanh hơn BFS 2-3 lần trong practice

**Dijkstra**:
- Worst case: O((V + E) log V) = O(1250 * log(250)) ≈ O(10,000) operations
- Thực tế: Tương tự A* nhưng không có heuristic guide

### 5.3. Memory Usage

**Graph Structure**:
- Nodes: ~250 nodes * 32 bytes = ~8KB
- Edges: ~1000 edges * 24 bytes = ~24KB
- Maps: ~10KB
- **Total**: ~42KB

**Pathfinding (per search)**:
- BFS: ~5-10KB (queue + visited + parent map)
- A*: ~10-15KB (priority queue + maps)
- Dijkstra: ~10-15KB (tương tự A*)

---

## 6. Optimization Opportunities

### 6.1. Có Thể Tối Ưu

1. **Path Caching**: Cache paths cho các target thường dùng
2. **Incremental A***: Update path khi target di chuyển
3. **Hierarchical Pathfinding**: Pre-compute paths cho các regions
4. **Bidirectional Search**: Search từ cả start và target

### 6.2. Đã Được Tối Ưu

1. **HashMap Lookup**: O(1) node lookup
2. **Immutable Nodes**: Tránh unnecessary object creation
3. **Early Termination**: Stop khi tìm thấy target
4. **Efficient Collections**: Chọn collection phù hợp

---

## 7. Tổng Kết

### Data Structures Sử Dụng:
✅ **Graph (Adjacency List)**: O(V + E) space, O(1) neighbor lookup
✅ **HashMap**: O(1) average lookup
✅ **HashSet**: O(1) average membership test
✅ **PriorityQueue**: O(log n) insert/extract
✅ **Queue (LinkedList)**: O(1) enqueue/dequeue
✅ **ArrayList**: O(1) get, O(1) amortized add

### Algorithms Sử Dụng:
✅ **BFS**: O(V + E) - Simple pathfinding
✅ **A***: O(b^d) - Intelligent pathfinding với heuristic
✅ **Dijkstra**: O((V + E) log V) - Optimal weighted pathfinding
✅ **Graph Building**: O(V + E) - Convert tile map to graph

### Performance:
✅ **Efficient**: Sử dụng appropriate data structures
✅ **Scalable**: Có thể handle larger maps
✅ **Optimal**: Algorithms tìm optimal paths
✅ **Fast**: O(1) lookups, efficient pathfinding

---

**Kết luận**: Project sử dụng các cấu trúc dữ liệu và thuật toán phù hợp, tạo nên một hệ thống pathfinding hiệu quả và thông minh cho game Pacman.

