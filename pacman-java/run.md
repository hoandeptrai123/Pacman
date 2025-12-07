# Hướng Dẫn Chạy Game Pacman Java

## Yêu Cầu Hệ Thống

### Phần Mềm Cần Thiết
- **Java Development Kit (JDK)**: Version 8 trở lên
  - Kiểm tra: `java -version` và `javac -version`
  - Download: [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) hoặc [OpenJDK](https://openjdk.org/)

### Hệ Điều Hành
- Windows, macOS, hoặc Linux

---

## Cách 1: Chạy Bằng Command Line (Terminal/CMD)

### Bước 1: Mở Terminal/Command Prompt

**Windows**:
- Nhấn `Win + R`, gõ `cmd` hoặc `powershell`
- Hoặc mở Command Prompt từ Start Menu

**macOS/Linux**:
- Mở Terminal (Applications > Utilities > Terminal)

### Bước 2: Di Chuyển Đến Thư Mục Project

```bash
cd C:\Pacman\pacman-java
```

**Lưu ý**: Thay đổi đường dẫn phù hợp với vị trí project của bạn.

### Bước 3: Compile Tất Cả Java Files

```bash
javac -d . -encoding UTF-8 core/**/*.java ui/**/*.java utils/**/*.java App.java PacManGame.java
```

**Hoặc compile từng package** (nếu lệnh trên không hoạt động):

```bash
# Windows (PowerShell)
javac -d . -encoding UTF-8 core\engine\*.java core\entity\*.java core\entity\ghost\*.java core\graph\*.java core\map\*.java core\pathfinding\*.java core\state\*.java ui\input\*.java ui\render\*.java utils\*.java App.java PacManGame.java

# macOS/Linux
javac -d . -encoding UTF-8 core/engine/*.java core/entity/*.java core/entity/ghost/*.java core/graph/*.java core/map/*.java core/pathfinding/*.java core/state/*.java ui/input/*.java ui/render/*.java utils/*.java App.java PacManGame.java
```

**Giải thích**:
- `-d .`: Output compiled classes vào thư mục hiện tại (giữ nguyên package structure)
- `-encoding UTF-8`: Đảm bảo encoding đúng cho các ký tự đặc biệt

### Bước 4: Chạy Game

```bash
java App
```

**Hoặc**:

```bash
java -cp . App
```

### Bước 5: Chơi Game

- Sử dụng **phím mũi tên** để di chuyển Pacman:
  - ⬆️ **UP**: Di chuyển lên
  - ⬇️ **DOWN**: Di chuyển xuống
  - ⬅️ **LEFT**: Di chuyển trái
  - ➡️ **RIGHT**: Di chuyển phải

- **Mục tiêu**: Ăn tất cả food pellets để tăng điểm
- **Tránh ghosts**: Nếu bị ghost bắt, mất 1 mạng
- **Game Over**: Khi hết mạng, nhấn phím bất kỳ để chơi lại

---

## Cách 2: Chạy Bằng IDE (IntelliJ IDEA, Eclipse, VS Code)

### IntelliJ IDEA

1. **Mở Project**:
   - File → Open → Chọn thư mục `pacman-java`

2. **Cấu Hình JDK**:
   - File → Project Structure → Project Settings → Project
   - Chọn JDK version (8 trở lên)

3. **Chạy Game**:
   - Mở file `App.java`
   - Click chuột phải → Run 'App.main()'
   - Hoặc nhấn `Shift + F10`

### Eclipse

1. **Import Project**:
   - File → Import → General → Existing Projects into Workspace
   - Chọn thư mục `pacman-java`

2. **Chạy Game**:
   - Mở file `App.java`
   - Click chuột phải → Run As → Java Application
   - Hoặc nhấn `Ctrl + F11`

### Visual Studio Code

1. **Cài Đặt Extension**:
   - Cài đặt "Extension Pack for Java" từ VS Code Marketplace

2. **Mở Project**:
   - File → Open Folder → Chọn thư mục `pacman-java`

3. **Chạy Game**:
   - Mở file `App.java`
   - Click vào nút "Run" phía trên method `main()`
   - Hoặc nhấn `F5`

---

## Cách 3: Tạo JAR File và Chạy

### Bước 1: Compile và Tạo JAR

```bash
# Compile tất cả files
javac -d . -encoding UTF-8 core/**/*.java ui/**/*.java utils/**/*.java App.java PacManGame.java

# Tạo JAR file (Windows)
jar cvfe Pacman.jar App core ui utils

# Tạo JAR file (macOS/Linux)
jar cvfe Pacman.jar App core/ ui/ utils/
```

### Bước 2: Chạy JAR File

```bash
java -jar Pacman.jar
```

**Lưu ý**: Cần đảm bảo các file ảnh (PNG) nằm cùng thư mục với JAR file.

---

## Xử Lý Lỗi Thường Gặp

### Lỗi 1: "javac: command not found"

**Nguyên nhân**: Java chưa được cài đặt hoặc chưa được thêm vào PATH.

**Giải pháp**:
1. Cài đặt JDK từ [Oracle](https://www.oracle.com/java/technologies/downloads/) hoặc [OpenJDK](https://openjdk.org/)
2. Thêm Java vào PATH:
   - **Windows**: Thêm `C:\Program Files\Java\jdk-xx\bin` vào System PATH
   - **macOS/Linux**: Thêm vào `~/.bashrc` hoặc `~/.zshrc`:
     ```bash
     export PATH=$PATH:/usr/lib/jvm/java-xx/bin
     ```

### Lỗi 2: "package does not exist"

**Nguyên nhân**: Compile không đúng thứ tự hoặc thiếu files.

**Giải pháp**:
```bash
# Compile từ thư mục gốc pacman-java
# Đảm bảo tất cả files .java đều có trong project
```

### Lỗi 3: "Could not find or load main class App"

**Nguyên nhân**: Class files không được compile đúng hoặc thiếu classpath.

**Giải pháp**:
```bash
# Kiểm tra xem có file App.class trong thư mục hiện tại
# Nếu không, compile lại:
javac -d . App.java

# Chạy với classpath rõ ràng:
java -cp . App
```

### Lỗi 4: "Exception in thread "main" java.lang.NoClassDefFoundError"

**Nguyên nhân**: Thiếu dependencies hoặc classpath không đúng.

**Giải pháp**:
```bash
# Compile lại tất cả files
javac -d . -encoding UTF-8 core/**/*.java ui/**/*.java utils/**/*.java App.java PacManGame.java

# Chạy với classpath:
java -cp . App
```

### Lỗi 5: Không Load Được Images (NullPointerException)

**Nguyên nhân**: File ảnh không tìm thấy.

**Giải pháp**:
1. Đảm bảo tất cả file PNG nằm trong thư mục `pacman-java`:
   - `wall.png`
   - `pacmanUp.png`, `pacmanDown.png`, `pacmanLeft.png`, `pacmanRight.png`
   - `redGhost.png`, `pinkGhost.png`, `blueGhost.png`, `orangeGhost.png`
   - `scaredGhost.png`
   - `cherry.png`, `powerFood.png`

2. Kiểm tra đường dẫn trong `SpriteManager.java`:
   - Nếu dùng classpath: `/wall.png`
   - Nếu dùng relative path: `../../wall.png`

### Lỗi 6: "UnsupportedClassVersionError"

**Nguyên nhân**: Version Java compile và run không khớp.

**Giải pháp**:
```bash
# Kiểm tra version:
java -version
javac -version

# Đảm bảo cả hai đều cùng version (8 trở lên)
# Nếu khác, cài đặt lại JDK
```

---

## Cấu Trúc Thư Mục Sau Khi Compile

Sau khi compile thành công, cấu trúc sẽ như sau:

```
pacman-java/
├── App.class
├── PacManGame.class
├── core/
│   ├── engine/
│   │   ├── CollisionSystem.class
│   │   ├── GameLoop.class
│   │   ├── MovementSystem.class
│   │   └── TileValidator.class
│   ├── entity/
│   │   ├── Entity.class
│   │   ├── MovingEntity.class
│   │   ├── Pacman.class
│   │   ├── Food.class
│   │   ├── Wall.class
│   │   └── ghost/
│   │       ├── Ghost.class
│   │       ├── Blinky.class
│   │       ├── Pinky.class
│   │       ├── Inky.class
│   │       ├── Clyde.class
│   │       └── [các class khác...]
│   ├── graph/
│   │   ├── Graph.class
│   │   ├── Node.class
│   │   └── Edge.class
│   ├── map/
│   │   ├── GraphBuilder.class
│   │   └── TileMapLoader.class
│   ├── pathfinding/
│   │   ├── BFS.class
│   │   ├── AStar.class
│   │   ├── Dijkstra.class
│   │   └── PathfindingAlgorithm.class
│   └── state/
│       ├── GameState.class
│       ├── PlayState.class
│       ├── PauseState.class
│       └── GameOverState.class
├── ui/
│   ├── input/
│   │   └── KeyboardController.class
│   └── render/
│       ├── Renderer.class
│       └── SpriteManager.class
├── utils/
│   ├── GameConfig.class
│   └── MapConfig.class
└── [Image files - PNG]
```

---

## Script Tự Động (Optional)

### Windows Batch Script (run.bat)

Tạo file `run.bat` trong thư mục `pacman-java`:

```batch
@echo off
echo Compiling Pacman Game...
javac -d . -encoding UTF-8 core\engine\*.java core\entity\*.java core\entity\ghost\*.java core\graph\*.java core\map\*.java core\pathfinding\*.java core\state\*.java ui\input\*.java ui\render\*.java utils\*.java App.java PacManGame.java

if %errorlevel% equ 0 (
    echo Compilation successful!
    echo Starting game...
    java App
) else (
    echo Compilation failed!
    pause
)
```

Chạy bằng cách double-click vào `run.bat` hoặc:
```bash
run.bat
```

### macOS/Linux Shell Script (run.sh)

Tạo file `run.sh` trong thư mục `pacman-java`:

```bash
#!/bin/bash

echo "Compiling Pacman Game..."
javac -d . -encoding UTF-8 core/engine/*.java core/entity/*.java core/entity/ghost/*.java core/graph/*.java core/map/*.java core/pathfinding/*.java core/state/*.java ui/input/*.java ui/render/*.java utils/*.java App.java PacManGame.java

if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo "Starting game..."
    java App
else
    echo "Compilation failed!"
    exit 1
fi
```

Cho phép execute:
```bash
chmod +x run.sh
```

Chạy:
```bash
./run.sh
```

---

## Kiểm Tra Game Đã Chạy Đúng

Sau khi chạy game, bạn sẽ thấy:

1. ✅ **Cửa sổ game** mở ra với kích thước 608x672 pixels (19x21 tiles × 32 pixels)
2. ✅ **Map hiển thị** với walls (màu xám), food pellets (màu trắng nhỏ)
3. ✅ **Pacman** xuất hiện ở vị trí ban đầu (màu vàng)
4. ✅ **4 Ghosts** xuất hiện (đỏ, hồng, xanh, cam)
5. ✅ **Score và Lives** hiển thị ở góc trên bên trái
6. ✅ **Pacman di chuyển** khi nhấn phím mũi tên
7. ✅ **Ghosts di chuyển** tự động với AI thông minh
8. ✅ **Collision detection** hoạt động (Pacman không đi xuyên tường)
9. ✅ **Food collection** hoạt động (ăn food tăng điểm)
10. ✅ **Game over** khi hết mạng

---

## Troubleshooting Nâng Cao

### Debug Mode

Chạy với verbose output:
```bash
java -verbose:class App
```

### Kiểm Tra Classpath

```bash
# Windows
java -cp .;core;ui;utils App

# macOS/Linux
java -cp .:core:ui:utils App
```

### Kiểm Tra Memory

Nếu game chạy chậm, tăng heap size:
```bash
java -Xmx512m App
```

---

## Tổng Kết

### Các Bước Chạy Game:

1. ✅ **Cài đặt JDK** (version 8+)
2. ✅ **Mở Terminal/CMD** và di chuyển đến thư mục project
3. ✅ **Compile** tất cả Java files: `javac -d . ...`
4. ✅ **Chạy game**: `java App`
5. ✅ **Chơi game** với phím mũi tên

### Lưu Ý:

- Đảm bảo tất cả file PNG nằm trong thư mục `pacman-java`
- Compile từ thư mục gốc `pacman-java`
- Sử dụng `-encoding UTF-8` để tránh lỗi encoding
- Nếu gặp lỗi, kiểm tra lại Java version và classpath

---

**Chúc bạn chơi game vui vẻ! 🎮**

