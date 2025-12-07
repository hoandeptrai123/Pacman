# OOP (Object-Oriented Programming) trong Project Pacman

## Tổng Quan

Project Pacman được xây dựng dựa trên các nguyên lý OOP cốt lõi và các Design Pattern phổ biến, tạo nên một kiến trúc linh hoạt, dễ mở rộng và bảo trì.

---

## 1. Các Nguyên Lý OOP Cốt Lõi

### 1.1. Encapsulation (Đóng Gói)

**Định nghĩa**: Ẩn giấu chi tiết triển khai và chỉ expose các interface cần thiết.

**Ví dụ trong Project**:

#### Entity.java
```java
public abstract class Entity {
    protected int x, y;  // Protected - chỉ lớp con mới truy cập
    private final int startX, startY;  // Private - không thể thay đổi từ bên ngoài
    
    // Public getters - kiểm soát truy cập
    public int getX() { return x; }
    public int getY() { return y; }
    
    // Không có public setters - đảm bảo tính toàn vẹn dữ liệu
}
```

**Lợi ích**:
- Bảo vệ dữ liệu khỏi truy cập trực tiếp
- Dễ dàng thay đổi implementation mà không ảnh hưởng code khác
- Validation có thể được thêm vào getters/setters

#### GameConfig.java
```java
public class GameConfig {
    // Tất cả constants là public static final
    public static final int FPS = 20;
    public static final int INITIAL_LIVES = 3;
    
    private GameConfig() {
        // Ngăn chặn instantiation - utility class
    }
}
```

### 1.2. Inheritance (Kế Thừa)

**Định nghĩa**: Cho phép lớp con kế thừa thuộc tính và phương thức từ lớp cha.

**Cây Kế Thừa trong Project**:

```
Entity (abstract)
    ├── MovingEntity (abstract)
    │       ├── Pacman
    │       └── Ghost (abstract)
    │               ├── Blinky
    │               ├── Pinky
    │               ├── Inky
    │               └── Clyde
    ├── Food
    └── Wall
```

**Ví dụ**:

#### Entity.java (Lớp Cơ Sở)
```java
public abstract class Entity {
    protected int x, y, width, height;
    
    public boolean collidesWith(Entity other) {
        // Logic chung cho tất cả entities
    }
    
    public void reset() {
        // Logic chung
    }
}
```

#### MovingEntity.java (Kế Thừa Entity)
```java
public abstract class MovingEntity extends Entity {
    protected int velocityX, velocityY;
    protected char direction;
    
    // Thêm chức năng movement
    public void move() {
        this.x += velocityX;
        this.y += velocityY;
    }
    
    protected void updateVelocity() {
        // Logic chung cho movement
    }
}
```

#### Pacman.java (Kế Thừa MovingEntity)
```java
public class Pacman extends MovingEntity {
    private Image currentImage;
    
    // Thêm chức năng riêng của Pacman
    public Image getCurrentImage() {
        return currentImage;
    }
    
    @Override
    public void setDirection(char newDirection) {
        super.setDirection(newDirection);  // Gọi phương thức cha
        updateImage();  // Logic riêng
    }
}
```

**Lợi ích**:
- Code reuse: Không cần viết lại logic chung
- Polymorphism: Có thể xử lý các entity khác nhau qua interface chung
- Dễ mở rộng: Thêm entity mới chỉ cần extend base class

### 1.3. Polymorphism (Đa Hình)

**Định nghĩa**: Khả năng một object có thể có nhiều hình thái khác nhau.

**Ví dụ trong Project**:

#### 1.3.1. Polymorphism qua Inheritance

```java
// Có thể xử lý tất cả entities qua base class
Set<Entity> entities = new HashSet<>();
entities.add(new Pacman(...));
entities.add(new Food(...));
entities.add(new Wall(...));

// Tất cả đều có thể gọi collidesWith()
for (Entity e1 : entities) {
    for (Entity e2 : entities) {
        if (e1.collidesWith(e2)) {
            // Xử lý collision
        }
    }
}
```

#### 1.3.2. Polymorphism qua Interface

```java
// PathfindingAlgorithm interface
public interface PathfindingAlgorithm {
    List<Node> findPath(Node start, Node target);
}

// Các implementation khác nhau
PathfindingAlgorithm bfs = new BFS(graph);
PathfindingAlgorithm astar = new AStar(graph);
PathfindingAlgorithm dijkstra = new Dijkstra(graph);

// Cùng interface, khác implementation
List<Node> path1 = bfs.findPath(start, target);
List<Node> path2 = astar.findPath(start, target);
```

#### 1.3.3. Polymorphism trong Ghost States

```java
// GhostState interface
public interface GhostState {
    Node getTargetNode(GhostContext context);
    GhostState checkTransition(GhostContext context);
}

// Runtime polymorphism - ghost có thể thay đổi state
GhostState currentState = new ChaseState(strategy);
currentState = currentState.checkTransition(context);  // Có thể trả về FrightenedState
currentState = currentState.checkTransition(context);  // Có thể trả về ScatterState
```

**Lợi ích**:
- Flexibility: Có thể thay đổi behavior tại runtime
- Extensibility: Thêm implementation mới không cần sửa code cũ
- Code reuse: Xử lý nhiều loại object qua interface chung

### 1.4. Abstraction (Trừu Tượng Hóa)

**Định nghĩa**: Ẩn giấu chi tiết phức tạp, chỉ expose những gì cần thiết.

**Ví dụ trong Project**:

#### 1.4.1. Abstract Classes

```java
// Entity - abstract class
public abstract class Entity {
    // Có thể có implementation
    public boolean collidesWith(Entity other) {
        // Logic cụ thể
    }
    
    // Abstract method - lớp con phải implement
    // (Trong trường hợp này không có, nhưng có thể thêm)
}

// MovingEntity - abstract class
public abstract class MovingEntity extends Entity {
    // Implementation chung
    public void move() { ... }
    
    // Abstract - mỗi entity con có cách update khác nhau
    // (Có thể thêm nếu cần)
}

// Ghost - abstract class
public abstract class Ghost extends MovingEntity {
    // Implementation chung cho tất cả ghosts
    public void update(Pacman pacman, long gameTime, boolean powerPelletActive) {
        // Logic chung
    }
    
    // Mỗi ghost con có strategy riêng (qua composition)
}
```

#### 1.4.2. Interfaces

```java
// PathfindingAlgorithm - interface
public interface PathfindingAlgorithm {
    // Chỉ định nghĩa contract, không có implementation
    List<Node> findPath(Node start, Node target);
}

// GhostState - interface
public interface GhostState {
    Node getTargetNode(GhostContext context);
    String getPathfindingAlgorithm();
    GhostState checkTransition(GhostContext context);
}

// GhostMovementStrategy - interface
public interface GhostMovementStrategy {
    Node getTargetNode(GhostContext context);
    String getPathfindingAlgorithm();
}
```

**Lợi ích**:
- Đơn giản hóa complexity: Client code chỉ cần biết interface
- Loose coupling: Code phụ thuộc vào abstraction, không phải implementation
- Dễ test: Có thể mock interfaces

---

## 2. Design Patterns

### 2.1. Strategy Pattern

**Mục đích**: Cho phép chọn algorithm tại runtime.

**Implementation trong Project**:

#### GhostMovementStrategy Interface
```java
public interface GhostMovementStrategy {
    Node getTargetNode(GhostContext context);
    String getPathfindingAlgorithm();
}
```

#### Các Strategy Implementations

**BlinkyChaseStrategy** - Chase trực tiếp:
```java
public class BlinkyChaseStrategy implements GhostMovementStrategy {
    @Override
    public Node getTargetNode(GhostContext context) {
        return context.getPacmanNode();  // Target trực tiếp Pacman
    }
    
    @Override
    public String getPathfindingAlgorithm() {
        return "AStar";  // Dùng A* cho intelligent chase
    }
}
```

**PinkyAmbushStrategy** - Ambush 4 tiles phía trước:
```java
public class PinkyAmbushStrategy implements GhostMovementStrategy {
    @Override
    public Node getTargetNode(GhostContext context) {
        // Tính toán điểm 4 tiles phía trước Pacman
        Node pacmanNode = context.getPacmanNode();
        char direction = context.getPacman().getDirection();
        // ... logic tính toán
        return targetNode;
    }
}
```

**InkySupportStrategy** - Strategy phức tạp:
```java
public class InkySupportStrategy implements GhostMovementStrategy {
    private final Ghost blinky;  // Phụ thuộc vào Blinky
    
    @Override
    public Node getTargetNode(GhostContext context) {
        // Tính toán vector phức tạp dựa trên Blinky và Pacman
        // ...
    }
}
```

**ClydeRandomStrategy** - Random khi xa, chase khi gần:
```java
public class ClydeRandomStrategy implements GhostMovementStrategy {
    @Override
    public Node getTargetNode(GhostContext context) {
        int distance = calculateDistance(...);
        if (distance < CHASE_DISTANCE) {
            return context.getPacmanNode();  // Chase
        } else {
            return randomNeighbor();  // Random
        }
    }
}
```

#### Sử dụng trong Ghost
```java
public abstract class Ghost extends MovingEntity {
    protected GhostMovementStrategy movementStrategy;
    
    public Ghost(..., GhostMovementStrategy movementStrategy) {
        this.movementStrategy = movementStrategy;
    }
    
    public void update(...) {
        Node target = movementStrategy.getTargetNode(context);
        // Sử dụng strategy để tính target
    }
}
```

**Lợi ích**:
- Dễ thêm strategy mới: Chỉ cần implement interface
- Runtime flexibility: Có thể thay đổi strategy
- Testable: Mỗi strategy có thể test độc lập

### 2.2. State Pattern

**Mục đích**: Quản lý behavior của object dựa trên state.

**Implementation trong Project**:

#### GhostState Interface
```java
public interface GhostState {
    Node getTargetNode(GhostContext context);
    String getPathfindingAlgorithm();
    GhostState checkTransition(GhostContext context);
}
```

#### Các State Implementations

**ScatterState** - Di chuyển về góc:
```java
public class ScatterState implements GhostState {
    private final Node scatterTarget;
    
    @Override
    public Node getTargetNode(GhostContext context) {
        return scatterTarget;  // Luôn target về góc
    }
    
    @Override
    public GhostState checkTransition(GhostContext context) {
        if (context.isPowerPelletActive()) {
            return new FrightenedState();  // Chuyển sang frightened
        }
        return this;  // Giữ nguyên state
    }
}
```

**ChaseState** - Sử dụng strategy:
```java
public class ChaseState implements GhostState {
    private final GhostMovementStrategy strategy;
    
    @Override
    public Node getTargetNode(GhostContext context) {
        return strategy.getTargetNode(context);  // Delegate cho strategy
    }
    
    @Override
    public GhostState checkTransition(GhostContext context) {
        if (context.isPowerPelletActive()) {
            return new FrightenedState();
        }
        return this;
    }
}
```

**FrightenedState** - Chạy trốn:
```java
public class FrightenedState implements GhostState {
    @Override
    public Node getTargetNode(GhostContext context) {
        // Chọn node random gần đó
        List<Node> neighbors = ...;
        return neighbors.get(random.nextInt(neighbors.size()));
    }
    
    @Override
    public GhostState checkTransition(GhostContext context) {
        if (!context.isPowerPelletActive()) {
            return new ChaseState(strategy);  // Quay lại chase
        }
        return this;
    }
}
```

**EatenState** - Quay về vị trí ban đầu:
```java
public class EatenState implements GhostState {
    private final Node startNode;
    
    @Override
    public Node getTargetNode(GhostContext context) {
        return startNode;  // Target về start
    }
    
    @Override
    public GhostState checkTransition(GhostContext context) {
        if (context.getGhostNode().equals(startNode)) {
            return new ChaseState(strategy);  // Đã về start, quay lại chase
        }
        return this;
    }
}
```

#### Sử dụng trong Ghost
```java
public abstract class Ghost extends MovingEntity {
    protected GhostState currentState;
    
    public void update(...) {
        GhostContext context = new GhostContext(...);
        
        // Check state transition
        GhostState newState = currentState.checkTransition(context);
        if (newState != currentState) {
            currentState = newState;  // Chuyển state
        }
        
        // Sử dụng state để tính target
        Node target = currentState.getTargetNode(context);
    }
}
```

**Lợi ích**:
- Clean state management: Mỗi state có logic riêng
- Dễ thêm state mới: Chỉ cần implement interface
- Avoid if-else chains: Logic state được tách riêng

### 2.3. Factory Pattern

**Mục đích**: Tạo objects mà không cần specify class cụ thể.

**Implementation trong Project**:

#### GhostFactory
```java
public class GhostFactory {
    private final Graph graph;
    private final GraphBuilder graphBuilder;
    
    public Ghost createGhost(char ghostType, int gridX, int gridY,
                            Image normalImage, Image scaredImage,
                            Node scatterTarget) {
        // Tạo ghost dựa trên type
        switch (ghostType) {
            case MapConfig.TILE_RED_GHOST:
                return new Blinky(..., new BlinkyChaseStrategy());
            case MapConfig.TILE_PINK_GHOST:
                return new Pinky(..., new PinkyAmbushStrategy());
            case MapConfig.TILE_BLUE_GHOST:
                return new Inky(..., new InkySupportStrategy(blinky));
            case MapConfig.TILE_ORANGE_GHOST:
                return new Clyde(..., new ClydeRandomStrategy());
            default:
                throw new IllegalArgumentException("Unknown ghost type");
        }
    }
}
```

**Sử dụng**:
```java
GhostFactory factory = new GhostFactory(graph, graphBuilder);
Ghost blinky = factory.createGhost('r', x, y, redImage, scaredImage, scatterTarget);
Ghost pinky = factory.createGhost('p', x, y, pinkImage, scaredImage, scatterTarget);
```

**Lợi ích**:
- Centralized creation: Logic tạo object ở một nơi
- Loose coupling: Client không cần biết class cụ thể
- Dễ mở rộng: Thêm ghost type mới chỉ cần sửa factory

### 2.4. Template Method Pattern (Implicit)

**Mục đích**: Định nghĩa skeleton của algorithm, để subclass implement các bước.

**Ví dụ trong Project**:

#### Ghost.update() - Template Method
```java
public abstract class Ghost extends MovingEntity {
    public void update(Pacman pacman, long gameTime, boolean powerPelletActive) {
        // Step 1: Tạo context (chung)
        GhostContext context = new GhostContext(...);
        
        // Step 2: Check state transition (chung)
        GhostState newState = currentState.checkTransition(context);
        
        // Step 3: Update target (delegate cho state - polymorphic)
        Node target = currentState.getTargetNode(context);
        
        // Step 4: Compute path (chung)
        computePath(ghostNode, target);
        
        // Step 5: Follow path (chung)
        followPath();
    }
    
    // Các bước được định nghĩa, nhưng behavior phụ thuộc vào state/strategy
}
```

---

## 3. Composition vs Inheritance

### 3.1. Composition (Ưu Tiên)

**Ghost sử dụng Composition**:
```java
public abstract class Ghost extends MovingEntity {
    // Composition: Ghost HAS-A strategy
    protected GhostMovementStrategy movementStrategy;
    
    // Composition: Ghost HAS-A state
    protected GhostState currentState;
    
    // Composition: Ghost HAS-A graph
    protected final Graph graph;
}
```

**Lợi ích**:
- Flexibility: Có thể thay đổi strategy/state tại runtime
- Loose coupling: Ghost không phụ thuộc vào implementation cụ thể
- Favor composition over inheritance

### 3.2. Inheritance (Khi Cần)

**Entity Hierarchy**:
```java
Entity → MovingEntity → Pacman/Ghost
```

**Khi nào dùng Inheritance**:
- Có quan hệ "is-a" rõ ràng
- Cần code reuse
- Behavior chung có thể được định nghĩa ở base class

---

## 4. SOLID Principles

### 4.1. Single Responsibility Principle (SRP)

**Mỗi class chỉ có một trách nhiệm**:

- **Renderer**: Chỉ render, không có game logic
- **CollisionSystem**: Chỉ xử lý collision
- **MovementSystem**: Chỉ xử lý movement
- **GameLoop**: Chỉ quản lý game loop
- **SpriteManager**: Chỉ load và quản lý sprites

### 4.2. Open/Closed Principle (OCP)

**Open for extension, closed for modification**:

- **Thêm ghost mới**: Chỉ cần extend `Ghost` và implement strategy
- **Thêm pathfinding algorithm**: Chỉ cần implement `PathfindingAlgorithm`
- **Thêm game state**: Chỉ cần implement `GameState`

Không cần sửa code cũ!

### 4.3. Liskov Substitution Principle (LSP)

**Subclass có thể thay thế base class**:

```java
// Có thể dùng bất kỳ Ghost nào
Ghost ghost = new Blinky(...);
ghost = new Pinky(...);
ghost = new Inky(...);

// Tất cả đều có thể gọi update()
ghost.update(pacman, gameTime, powerPelletActive);
```

### 4.4. Interface Segregation Principle (ISP)

**Interface nên nhỏ và specific**:

- **PathfindingAlgorithm**: Chỉ có `findPath()`
- **GhostState**: Chỉ có methods liên quan đến state
- **GhostMovementStrategy**: Chỉ có methods liên quan đến movement

Không có "fat interface"!

### 4.5. Dependency Inversion Principle (DIP)

**Depend on abstractions, not concretions**:

```java
// Ghost phụ thuộc vào abstraction
protected GhostMovementStrategy movementStrategy;  // Interface, không phải class cụ thể
protected GhostState currentState;  // Interface

// GameLoop phụ thuộc vào abstraction
private final CollisionSystem collisionSystem;  // Interface có thể được extract
```

---

## 5. OOP Best Practices trong Project

### 5.1. Immutability

```java
// Node - immutable coordinates
public class Node {
    private final int x, y;  // final - không thể thay đổi
    
    public Node(int x, int y, int gridX, int gridY) {
        this.x = x;
        this.y = y;
        // ...
    }
    
    // Chỉ có getters, không có setters
}
```

### 5.2. Encapsulation

```java
// Entity - protected fields, public getters
public abstract class Entity {
    protected int x, y;  // Protected - chỉ lớp con truy cập
    
    public int getX() { return x; }  // Public getter
    // Không có public setter - kiểm soát truy cập
}
```

### 5.3. Method Overriding

```java
// Pacman override setDirection để thêm logic
public class Pacman extends MovingEntity {
    @Override
    public void setDirection(char newDirection) {
        super.setDirection(newDirection);  // Gọi phương thức cha
        updateImage();  // Logic riêng
    }
}
```

### 5.4. Abstract Methods & Classes

```java
// Entity - abstract class (không thể instantiate)
public abstract class Entity {
    // Có thể có implementation
    public boolean collidesWith(Entity other) { ... }
}

// Ghost - abstract class
public abstract class Ghost extends MovingEntity {
    // Implementation chung
    public void update(...) { ... }
}
```

---

## 6. Tổng Kết

### OOP Principles Được Áp Dụng:
✅ **Encapsulation**: Protected/private fields, public getters
✅ **Inheritance**: Entity hierarchy với 3 levels
✅ **Polymorphism**: Interface-based và inheritance-based
✅ **Abstraction**: Abstract classes và interfaces

### Design Patterns Được Sử Dụng:
✅ **Strategy Pattern**: Ghost movement strategies
✅ **State Pattern**: Ghost behavior states
✅ **Factory Pattern**: Ghost creation
✅ **Template Method**: Ghost.update() method

### SOLID Principles:
✅ **SRP**: Mỗi class một trách nhiệm
✅ **OCP**: Open for extension, closed for modification
✅ **LSP**: Subclass có thể thay thế base class
✅ **ISP**: Small, specific interfaces
✅ **DIP**: Depend on abstractions

### Best Practices:
✅ **Composition over Inheritance**: Ghost sử dụng composition
✅ **Immutability**: Node, config classes
✅ **Encapsulation**: Protected fields, public getters
✅ **Code Reuse**: Base classes với common functionality

---

**Kết luận**: Project Pacman được xây dựng với OOP principles mạnh mẽ, sử dụng các design patterns phù hợp, và tuân thủ SOLID principles, tạo nên một codebase dễ đọc, dễ bảo trì, và dễ mở rộng.

