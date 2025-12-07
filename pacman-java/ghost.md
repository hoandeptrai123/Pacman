# Hệ Thống Ghost AI - Pathfinding và Chiến Lược

## Tổng Quan

Hệ thống Ghost trong game Pacman sử dụng các thuật toán pathfinding tiên tiến (A*, BFS, Dijkstra) kết hợp với Design Patterns (Strategy Pattern, State Pattern) để tạo ra AI thông minh và đa dạng cho từng loại ghost.

---

## 1. Kiến Trúc Tổng Thể

### 1.1. Luồng Hoạt Động Chính

```
Game Loop (mỗi frame)
    ↓
Ghost.update(Pacman, gameTime, powerPelletActive)
    ↓
1. Lấy vị trí Ghost và Pacman trên graph
    ↓
2. Tạo GhostContext (chứa thông tin cần thiết)
    ↓
3. Check State Transition (Scatter/Chase/Frightened/Eaten)
    ↓
4. Strategy tính toán Target Node
    ↓
5. Chọn Pathfinding Algorithm (A*/BFS/Dijkstra)
    ↓
6. Compute Path từ Ghost → Target
    ↓
7. Follow Path (di chuyển theo path)
```

### 1.2. Các Thành Phần Chính

- **Ghost.java**: Abstract base class, quản lý pathfinding và movement
- **GhostState**: Interface cho các trạng thái (Chase, Scatter, Frightened, Eaten)
- **GhostMovementStrategy**: Interface cho các chiến lược di chuyển
- **Pathfinding Algorithms**: A*, BFS, Dijkstra

---

## 2. Các Loại Ghost và Chiến Lược

### 2.1. Blinky (Red Ghost) - "Shadow"

**Chiến Lược**: `BlinkyChaseStrategy`

**Mục Tiêu**: Đuổi trực tiếp đến vị trí hiện tại của Pacman

**Thuật Toán**: **A* (A-Star)**

**Code**:
```java
public class BlinkyChaseStrategy implements GhostMovementStrategy {
    @Override
    public Node getTargetNode(GhostContext context) {
        // Target trực tiếp vị trí Pacman
        return context.getPacmanNode();
    }
    
    @Override
    public String getPathfindingAlgorithm() {
        return "AStar"; // Sử dụng A* cho intelligent chase
    }
}
```

**Đặc Điểm**:
- **Aggressive**: Luôn đuổi trực tiếp, không dự đoán
- **Fast**: A* tìm đường nhanh nhất
- **Predictable**: Dễ dự đoán hành vi

**Khi Nào Sử Dụng A***:
- Cần tìm đường tối ưu với heuristic
- Target thay đổi liên tục (Pacman di chuyển)
- Cần performance tốt

**Ví Dụ Pathfinding**:
```
Ghost tại (5, 10)
Pacman tại (12, 8)

A* Algorithm:
1. Start: Node(5, 10)
2. Heuristic: |12-5| + |8-10| = 7 + 2 = 9
3. Explore neighbors với f(n) = g(n) + h(n)
4. Tìm path: (5,10) → (6,10) → (7,10) → ... → (12,8)
5. Return path: [Node(5,10), Node(6,10), ..., Node(12,8)]
```

### 2.2. Pinky (Pink Ghost) - "Speedy"

**Chiến Lược**: `PinkyAmbushStrategy`

**Mục Tiêu**: Ambush - Target 4 tiles phía trước Pacman theo hướng di chuyển

**Thuật Toán**: **A* (A-Star)**

**Code**:
```java
public class PinkyAmbushStrategy implements GhostMovementStrategy {
    @Override
    public Node getTargetNode(GhostContext context) {
        Node pacmanNode = context.getPacmanNode();
        char pacmanDirection = context.getPacman().getDirection();
        
        // Tính điểm 4 tiles phía trước
        int targetGridX = pacmanNode.getGridX();
        int targetGridY = pacmanNode.getGridY();
        
        switch (pacmanDirection) {
            case 'U': targetGridY -= 4; break;
            case 'D': targetGridY += 4; break;
            case 'L': targetGridX -= 4; break;
            case 'R': targetGridX += 4; break;
        }
        
        return graph.getNode(targetGridX, targetGridY);
    }
    
    @Override
    public String getPathfindingAlgorithm() {
        return "AStar";
    }
}
```

**Đặc Điểm**:
- **Predictive**: Dự đoán vị trí Pacman sẽ đến
- **Tactical**: Cắt đường thay vì đuổi trực tiếp
- **Challenging**: Làm game khó hơn

**Ví Dụ**:
```
Pacman tại (10, 10), di chuyển RIGHT
Target: (14, 10) - 4 tiles phía trước

A* tìm path từ Ghost → (14, 10)
Ghost sẽ đi đến điểm đó để chặn đường
```

### 2.3. Inky (Blue Ghost) - "Bashful"

**Chiến Lược**: `InkySupportStrategy`

**Mục Tiêu**: Tính toán phức tạp dựa trên vị trí Blinky và Pacman

**Thuật Toán**: **A* (A-Star)**

**Code**:
```java
public class InkySupportStrategy implements GhostMovementStrategy {
    private final Ghost blinky;
    
    @Override
    public Node getTargetNode(GhostContext context) {
        // Lấy điểm 2 tiles phía trước Pacman
        Node pacmanNode = context.getPacmanNode();
        int aheadX = pacmanNode.getGridX();
        int aheadY = pacmanNode.getGridY();
        
        // Tính toán dựa trên hướng Pacman
        char direction = context.getPacman().getDirection();
        // ... tính toán aheadX, aheadY ...
        
        // Lấy vị trí Blinky
        Node blinkyNode = blinky.getCurrentNode();
        
        // Tính target: double vector từ Blinky đến ahead point
        int targetX = aheadX + (aheadX - blinkyNode.getGridX());
        int targetY = aheadY + (aheadY - blinkyNode.getGridY());
        
        return graph.getNode(targetX, targetY);
    }
    
    @Override
    public String getPathfindingAlgorithm() {
        return "AStar";
    }
}
```

**Đặc Điểm**:
- **Complex**: Strategy phức tạp nhất
- **Cooperative**: Phối hợp với Blinky
- **Unpredictable**: Khó dự đoán

**Công Thức**:
```
Target = 2 * (Ahead Point) - Blinky Position

Trong đó:
- Ahead Point = Pacman + 2 tiles theo hướng di chuyển
- Blinky Position = Vị trí hiện tại của Blinky
```

### 2.4. Clyde (Orange Ghost) - "Pokey"

**Chiến Lược**: `ClydeRandomStrategy`

**Mục Tiêu**: 
- Nếu gần Pacman (< 8 tiles): Chase trực tiếp
- Nếu xa Pacman (≥ 8 tiles): Random movement

**Thuật Toán**: **BFS (Breadth-First Search)**

**Code**:
```java
public class ClydeRandomStrategy implements GhostMovementStrategy {
    private static final int CHASE_DISTANCE = 8;
    
    @Override
    public Node getTargetNode(GhostContext context) {
        Node ghostNode = context.getGhostNode();
        Node pacmanNode = context.getPacmanNode();
        
        // Tính Manhattan distance
        int distance = Math.abs(ghostNode.getGridX() - pacmanNode.getGridX()) +
                      Math.abs(ghostNode.getGridY() - pacmanNode.getGridY());
        
        if (distance < CHASE_DISTANCE) {
            return pacmanNode; // Chase khi gần
        } else {
            // Random khi xa
            List<Node> neighbors = graph.getNeighbors(ghostNode);
            return neighbors.get(random.nextInt(neighbors.size()));
        }
    }
    
    @Override
    public String getPathfindingAlgorithm() {
        return "BFS"; // BFS cho simple pathfinding
    }
}
```

**Đặc Điểm**:
- **Conditional**: Hành vi thay đổi theo khoảng cách
- **Simple**: Dùng BFS đơn giản
- **Unpredictable**: Random khi xa

**Khi Nào Sử Dụng BFS**:
- Unweighted graph (tất cả edges có cost = 1)
- Cần shortest path đơn giản
- Không cần heuristic

---

## 3. Các Thuật Toán Pathfinding

### 3.1. A* (A-Star) Algorithm

**Sử Dụng Bởi**: Blinky, Pinky, Inky (trong Chase state)

**File**: `core/pathfinding/AStar.java`

**Đặc Điểm**:
- **Heuristic**: Manhattan distance `h(n) = |x1-x2| + |y1-y2|`
- **Optimal**: Tìm đường tối ưu (với admissible heuristic)
- **Efficient**: Nhanh hơn BFS/Dijkstra trong practice

**Cấu Trúc Dữ Liệu**:
- `PriorityQueue<AStarNode>`: Open set (nodes cần explore)
- `Set<Node>`: Closed set (nodes đã explore)
- `Map<Node, Double>`: gScore, fScore
- `Map<Node, Node>`: cameFrom (để reconstruct path)

**Algorithm**:
```java
1. Khởi tạo:
   - gScore[start] = 0
   - fScore[start] = heuristic(start, target)
   - openSet = {start}

2. Loop:
   - current = node trong openSet có fScore nhỏ nhất
   - Nếu current == target: return path
   - Đánh dấu current là explored
   - Với mỗi neighbor:
     - tentativeGScore = gScore[current] + edgeCost
     - Nếu tentativeGScore < gScore[neighbor]:
       - Update gScore, fScore
       - Add neighbor vào openSet

3. Reconstruct path từ cameFrom map
```

**Time Complexity**: O(b^d) với b = branching factor, d = depth
**Space Complexity**: O(V) với V = số nodes

**Ví Dụ**:
```
Ghost: (5, 10)
Pacman: (12, 8)

A* Steps:
1. Start: (5, 10), f = 0 + 9 = 9
2. Explore (6, 10): f = 1 + 8 = 9
3. Explore (5, 9): f = 1 + 8 = 9
4. Continue... tìm path tối ưu
5. Path: [(5,10), (6,10), (7,10), (8,10), (9,9), (10,8), (11,8), (12,8)]
```

### 3.2. BFS (Breadth-First Search)

**Sử Dụng Bởi**: Clyde (khi chase), Frightened ghosts

**File**: `core/pathfinding/BFS.java`

**Đặc Điểm**:
- **Simple**: Thuật toán đơn giản nhất
- **Guaranteed**: Luôn tìm shortest path trong unweighted graph
- **No Heuristic**: Không cần heuristic function

**Cấu Trúc Dữ Liệu**:
- `Queue<Node>`: Queue cho BFS traversal
- `Set<Node>`: Visited nodes
- `Map<Node, Node>`: Parent map (để reconstruct path)

**Algorithm**:
```java
1. Khởi tạo:
   - queue = {start}
   - visited = {start}
   - parent = {}

2. Loop:
   - current = queue.dequeue()
   - Nếu current == target: return path
   - Với mỗi neighbor chưa visited:
     - visited.add(neighbor)
     - parent[neighbor] = current
     - queue.enqueue(neighbor)

3. Reconstruct path từ parent map
```

**Time Complexity**: O(V + E)
**Space Complexity**: O(V)

**Ví Dụ**:
```
Ghost: (5, 10)
Target: (12, 8)

BFS explores level by level:
Level 0: (5, 10)
Level 1: (4,10), (6,10), (5,9), (5,11)
Level 2: ...
...
Tìm shortest path (có thể không optimal về cost nếu có weights)
```

### 3.3. Dijkstra's Algorithm

**Sử Dụng Bởi**: Eaten state (ghost về start position)

**File**: `core/pathfinding/Dijkstra.java`

**Đặc Điểm**:
- **Weighted**: Xử lý weighted graph
- **Optimal**: Tìm shortest path trong weighted graph
- **Reliable**: Luôn tìm được path nếu tồn tại

**Cấu Trúc Dữ Liệu**:
- `PriorityQueue<DijkstraNode>`: Priority queue với distance
- `Map<Node, Double>`: Distances từ start
- `Set<Node>`: Visited nodes
- `Map<Node, Node>`: Previous nodes

**Algorithm**:
```java
1. Khởi tạo:
   - distances[start] = 0
   - priorityQueue = {start với distance 0}

2. Loop:
   - current = node trong queue có distance nhỏ nhất
   - Nếu current == target: return path
   - Đánh dấu current là visited
   - Với mỗi neighbor chưa visited:
     - newDistance = distances[current] + edgeCost
     - Nếu newDistance < distances[neighbor]:
       - Update distances[neighbor]
       - Add neighbor vào queue

3. Reconstruct path từ previous map
```

**Time Complexity**: O((V + E) log V)
**Space Complexity**: O(V)

**Ví Dụ**:
```
Ghost (eaten): (15, 10)
Start position: (9, 9)

Dijkstra tìm path với cost nhỏ nhất:
- Có thể đi đường dài hơn nhưng cost thấp hơn
- Đảm bảo reliable path về home
```

---

## 4. State Pattern - Trạng Thái Ghost

### 4.1. Chase State

**Mục Đích**: Ghost đuổi theo Pacman

**Strategy**: Sử dụng movement strategy của ghost

**Pathfinding**: Tùy theo strategy (A* hoặc BFS)

**Transition**:
- → Frightened: Khi power pellet active
- → Eaten: Khi bị Pacman ăn (chưa implement đầy đủ)

### 4.2. Scatter State

**Mục Đích**: Ghost di chuyển về góc (scatter target)

**Target**: Scatter target node (thường là góc map)

**Pathfinding**: A*

**Transition**:
- → Frightened: Khi power pellet active
- → Chase: Sau một khoảng thời gian (chưa implement timer)

### 4.3. Frightened State

**Mục Đích**: Ghost chạy trốn khi power pellet active

**Target**: Random neighbor node

**Pathfinding**: BFS (simple)

**Transition**:
- → Chase: Khi power pellet hết hiệu lực

**Code**:
```java
public class FrightenedState implements GhostState {
    @Override
    public Node getTargetNode(GhostContext context) {
        // Chọn random neighbor
        List<Node> neighbors = graph.getNeighbors(context.getGhostNode());
        return neighbors.get(random.nextInt(neighbors.size()));
    }
    
    @Override
    public String getPathfindingAlgorithm() {
        return "BFS"; // Simple pathfinding
    }
}
```

### 4.4. Eaten State

**Mục Đích**: Ghost quay về vị trí ban đầu sau khi bị ăn

**Target**: Start node

**Pathfinding**: Dijkstra (reliable)

**Transition**:
- → Chase: Khi về đến start node

---

## 5. Quá Trình Pathfinding Chi Tiết

### 5.1. Update Cycle (Mỗi Frame)

```java
public void update(Pacman pacman, long gameTime, boolean powerPelletActive) {
    // Step 1: Lấy vị trí trên graph
    Node ghostNode = getCurrentNode(); // Từ pixel → graph node
    Node pacmanNode = findNearestNode(pacman); // Từ pixel → graph node
    
    // Step 2: Tạo context
    GhostContext context = new GhostContext(ghost, pacman, ghostNode, pacmanNode, ...);
    
    // Step 3: Check state transition
    GhostState newState = currentState.checkTransition(context);
    if (newState != currentState) {
        currentState = newState; // Chuyển state
        currentPath = List.of(); // Clear path
    }
    
    // Step 4: Tính target node (từ strategy)
    Node target = currentState.getTargetNode(context);
    
    // Step 5: Compute path nếu cần
    if (targetChanged || pathEmpty || reachedEnd || pacmanMovedSignificantly) {
        computePath(ghostNode, target);
    }
    
    // Step 6: Follow path
    followPath();
}
```

### 5.2. Compute Path

```java
private void computePath(Node start, Node target) {
    // Lấy algorithm từ state
    String algorithmName = currentState.getPathfindingAlgorithm();
    
    // Tạo algorithm instance
    PathfindingAlgorithm algorithm = getPathfindingAlgorithm(algorithmName);
    
    // Tìm path
    currentPath = algorithm.findPath(start, target);
    pathIndex = 0; // Reset path index
}
```

### 5.3. Follow Path

```java
private void followPath() {
    if (currentPath.isEmpty()) return;
    
    Node targetNode = currentPath.get(pathIndex);
    
    // Check nếu đã đến node hiện tại trong path
    if (distanceTo(targetNode) < threshold) {
        pathIndex++; // Chuyển sang node tiếp theo
    }
    
    // Tính direction đến target node
    int dx = targetNode.getX() - getCenterX();
    int dy = targetNode.getY() - getCenterY();
    
    // Set direction
    if (Math.abs(dx) > Math.abs(dy)) {
        setDirection(dx > 0 ? 'R' : 'L');
    } else {
        setDirection(dy > 0 ? 'D' : 'U');
    }
}
```

---

## 6. So Sánh Các Thuật Toán

| Thuật Toán | Sử Dụng Bởi | Ưu Điểm | Nhược Điểm | Time Complexity |
|------------|-------------|---------|------------|-----------------|
| **A*** | Blinky, Pinky, Inky | Intelligent, Optimal, Fast | Cần heuristic | O(b^d) |
| **BFS** | Clyde, Frightened | Simple, Guaranteed shortest | Chậm hơn A* | O(V + E) |
| **Dijkstra** | Eaten state | Weighted, Reliable | Chậm nhất | O((V+E)log V) |

### 6.1. Khi Nào Dùng Thuật Toán Nào?

**A***:
- ✅ Cần intelligent pathfinding
- ✅ Target thay đổi liên tục
- ✅ Cần performance tốt
- ✅ Có heuristic tốt (Manhattan distance)

**BFS**:
- ✅ Unweighted graph
- ✅ Cần simple pathfinding
- ✅ Không cần heuristic
- ✅ Random movement (Frightened)

**Dijkstra**:
- ✅ Weighted graph
- ✅ Cần reliable path
- ✅ Eaten state (về home)

---

## 7. Tối Ưu Hóa và Cải Thiện

### 7.1. Path Recompute Logic

**Vấn Đề**: Path chỉ được recompute khi target thay đổi, nhưng Pacman di chuyển liên tục

**Giải Pháp**:
```java
// Recompute nếu:
1. Target node thay đổi
2. Path rỗng
3. Đã đến cuối path
4. Pacman di chuyển đáng kể (> 2 tiles) - MỚI THÊM
```

**Code**:
```java
boolean pacmanMovedSignificantly = false;
if (target.equals(pacmanNode) && currentTargetNode.equals(pacmanNode)) {
    // Check nếu Pacman di chuyển > 2 tiles từ path target
    int dist = Math.abs(pacmanNode.getGridX() - currentPathTarget.getGridX()) +
               Math.abs(pacmanNode.getGridY() - currentPathTarget.getGridY());
    pacmanMovedSignificantly = dist > 2;
}
```

### 7.2. Fallback Mechanism

**Vấn Đề**: Nếu không tìm được path, ghost đứng yên

**Giải Pháp**:
```java
if (currentPath.isEmpty()) {
    // Chọn neighbor gần nhất làm fallback
    List<Node> neighbors = graph.getNeighbors(ghostNode);
    if (!neighbors.isEmpty()) {
        currentPath = List.of(neighbors.get(0));
    }
}
```

### 7.3. Smooth Movement

**Threshold**: Tăng từ 8 → 12 pixels để movement mượt hơn

**Direction Change**: Chỉ đổi hướng khi có khoảng cách đáng kể (> 4 pixels)

---

## 8. Ví Dụ Thực Tế

### 8.1. Blinky Chase Pacman

```
Frame 1:
- Ghost: (5, 10)
- Pacman: (12, 8)
- Strategy: BlinkyChaseStrategy → Target: (12, 8)
- Algorithm: A*
- Path: [(5,10), (6,10), (7,10), (8,10), (9,9), (10,8), (11,8), (12,8)]
- Direction: RIGHT

Frame 2:
- Ghost: (6, 10) - đã di chuyển
- Pacman: (13, 8) - đã di chuyển
- Target thay đổi → Recompute path
- New Path: [(6,10), (7,10), ..., (13,8)]
```

### 8.2. Pinky Ambush

```
Frame 1:
- Pacman: (10, 10), Direction: RIGHT
- Strategy: PinkyAmbushStrategy
- Target: (14, 10) - 4 tiles phía trước
- Ghost: (5, 5)
- A* tìm path: Ghost → (14, 10)
- Ghost đi đến điểm đó để chặn đường
```

### 8.3. Clyde Random/Chase

```
Khoảng cách < 8 tiles:
- Strategy: Chase → Target: Pacman
- Algorithm: BFS
- Ghost đuổi trực tiếp

Khoảng cách ≥ 8 tiles:
- Strategy: Random → Target: Random neighbor
- Algorithm: BFS
- Ghost di chuyển random
```

---

## 9. Debug và Monitoring

### 9.1. Kiểm Tra Path

Để debug, có thể thêm logging:
```java
System.out.println("Ghost: " + ghostNode);
System.out.println("Target: " + target);
System.out.println("Path: " + currentPath);
System.out.println("Algorithm: " + currentState.getPathfindingAlgorithm());
```

### 9.2. Visualize Path

Có thể vẽ path lên screen để debug:
```java
// Trong renderer
for (int i = 0; i < ghost.currentPath.size() - 1; i++) {
    Node n1 = ghost.currentPath.get(i);
    Node n2 = ghost.currentPath.get(i + 1);
    g.drawLine(n1.getX(), n1.getY(), n2.getX(), n2.getY());
}
```

---

## 10. Tổng Kết

### Ghost AI System:

✅ **Pathfinding Algorithms**: A*, BFS, Dijkstra
✅ **Strategy Pattern**: Mỗi ghost có strategy riêng
✅ **State Pattern**: Chase, Scatter, Frightened, Eaten
✅ **Intelligent**: Ghosts sử dụng pathfinding để tìm Pacman
✅ **Diverse**: Mỗi ghost có hành vi khác nhau
✅ **Optimized**: Path được recompute khi cần thiết

### Các Thuật Toán:

| Ghost | Strategy | Algorithm | Target |
|-------|----------|-----------|--------|
| **Blinky** | Direct Chase | A* | Pacman |
| **Pinky** | Ambush | A* | 4 tiles ahead |
| **Inky** | Support | A* | Complex calculation |
| **Clyde** | Random/Chase | BFS | Pacman (near) / Random (far) |
| **Frightened** | Run Away | BFS | Random neighbor |
| **Eaten** | Return Home | Dijkstra | Start position |

### Kết Luận:

Hệ thống Ghost AI sử dụng các thuật toán pathfinding tiên tiến để tạo ra gameplay thú vị và thách thức. Mỗi ghost có personality riêng thông qua strategy và state patterns, tạo nên trải nghiệm game đa dạng và không thể đoán trước.

---

**Tài Liệu Tham Khảo**:
- `core/entity/ghost/Ghost.java` - Main ghost class
- `core/pathfinding/AStar.java` - A* algorithm
- `core/pathfinding/BFS.java` - BFS algorithm
- `core/pathfinding/Dijkstra.java` - Dijkstra algorithm
- `core/entity/ghost/*Strategy.java` - Movement strategies
- `core/entity/ghost/*State.java` - Ghost states

