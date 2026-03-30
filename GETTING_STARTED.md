# Getting Started Guide - 2D Game Engine

## Quick Start

### 1. Run the Editor

The easiest way to get started:

```bash
gradle run
```

This launches the full GUI editor where you can:
- Create GameObjects visually
- Edit properties in the Inspector
- Save and load scenes
- Run and test your game

### 2. Editor Interface Overview

```
┌─────────────────────────────────────────────────────────────┐
│  ▶ Play  ⏹ Stop  ⏸ Pause  │  💾 Save  📂 Load             │
├────────────────┬──────────────────┬──────────────────────────┤
│                │                  │                          │
│  Hierarchy     │  Scene View      │  Inspector               │
│                │                  │  (Properties)            │
│  ├─Player      │  [Grid]          │                          │
│  ├─Enemy       │  Player (sel)    │  Name: Player            │
│  ├─Ground      │  [Grid]          │  Transform               │
│                │                  │  ├─X: 100               │
│                │  [Game View]     │  ├─Y: 100               │
│                │  Output          │  └─Scale: 1             │
├────────────────┼──────────────────┼──────────────────────────┤
│  Asset Browser │ Console Output   │                          │
│                │ [Logs]           │                          │
└────────────────┴──────────────────┴──────────────────────────┘
```

### 3. Creating Your First Game

#### Step 1: Add a Player GameObject
1. Click the **+** button in the Hierarchy panel
2. Name it "Player"
3. Make sure it has a Transform component (automatic)

#### Step 2: Add a Sprite
1. Select Player in the Hierarchy
2. In the Inspector, click "Add Component"
3. Add a **Sprite Renderer**
4. Assign a sprite from the Asset Browser

#### Step 3: Add Physics
1. Add a **Rigidbody2D** component
2. Enable gravity
3. Set mass to 1.0

#### Step 4: Add Collision
1. Add a **Box Collider 2D** component
2. Adjust size to match sprite

#### Step 5: Test It
1. Click **Play**
2. Watch the player fall with gravity
3. Click **Stop** to end

### 4. Component Usage Examples

#### Transform Component
Controls position, rotation, and scale:

```json
{
  "type": "Transform",
  "x": 100.0,
  "y": 100.0,
  "rotation": 45.0,
  "scaleX": 2.0,
  "scaleY": 2.0,
  "z": 0.0
}
```

#### Rigidbody2D
Adds physics simulation:

```json
{
  "type": "Rigidbody2D",
  "mass": 1.0,
  "drag": 0.1,
  "gravityScale": 1.0,
  "useGravity": true,
  "isKinematic": false
}
```

#### SpriteRenderer
Renders 2D sprites:

```json
{
  "type": "SpriteRenderer",
  "sprite": "player.png",
  "opacity": 1.0,
  "flipX": false,
  "flipY": false
}
```

#### Colliders
For collision detection:

**Box (Rectangle):**
```json
{
  "type": "BoxCollider2D",
  "offsetX": 0.0,
  "offsetY": 0.0,
  "width": 64.0,
  "height": 64.0,
  "isTrigger": false
}
```

**Circle:**
```json
{
  "type": "CircleCollider2D",
  "offsetX": 0.0,
  "offsetY": 0.0,
  "radius": 32.0,
  "isTrigger": true
}
```

### 5. Creating Scenes Programmatically

If you want to create games without the editor:

```java
import com.gameengine.*;
import com.gameengine.core.*;
import com.gameengine.core.components.*;
import com.gameengine.render.components.*;
import com.gameengine.physics.components.*;

public class MyGame {
    public static void main(String[] args) {
        // Create a scene
        Scene scene = new Scene("My Game");
        
        // Create a player GameObject
        GameObject player = new GameObject("Player");
        player.addComponent(new Transform(player, 100, 100));
        player.addComponent(new SpriteRenderer(player));
        player.addComponent(new BoxCollider2D(player));
        player.addComponent(new Rigidbody2D(player));
        
        // Add to scene
        scene.addGameObject(player);
        
        // Use with engine...
    }
}
```

### 6. Common Game Patterns

#### Simple Player Movement (Programmatic)

```java
public class PlayerController extends Component {
    private Transform transform;
    private Rigidbody2D rigidbody;
    private float moveSpeed = 5.0f;

    public PlayerController(GameObject gameObject) {
        super(gameObject);
    }

    @Override
    public void onStart() {
        transform = gameObject.getComponent(Transform.class);
        rigidbody = gameObject.getComponent(Rigidbody2D.class);
    }

    @Override
    public void onUpdate(float deltaTime) {
        // Get input (would need access to InputManager)
        float moveX = 0;
        
        // Move player
        transform.setX(transform.getX() + moveX * moveSpeed * deltaTime);
    }
}
```

#### Platform Placement
1. Create a new GameObject
2. Add Transform at desired position
3. Add SpriteRenderer with platform sprite
4. Add BoxCollider2D (non-kinematic)
5. Don't add Rigidbody (platform stays still)

#### Enemy with Collision
1. Create GameObject for enemy
2. Add Transform
3. Add SpriteRenderer
4. Add CircleCollider2D
5. Set as trigger if you want to detect pickups
6. Add Rigidbody2D for gravity

### 7. Grid Snapping in Editor

For precise placement:
1. In Scene View, hold **Shift** while dragging
2. Objects snap to grid (default 32 pixels)
3. Adjust grid size in SceneViewPanel (change `gridSize`)

### 8. Tips and Best Practices

#### Organization
- Use parent-child relationships to group related objects
- Name objects meaningfully
- Use Z-index for layering (higher Z = on top)

#### Performance
- Disable objects when not visible
- Use triggers for non-colliding detectors
- Limit physics objects

#### Testing
- Use Play/Stop frequently
- Watch FPS counter
- Use Console to debug

#### Saving
- Save frequently during development
- Keep backups of working scenes
- Scene files are human-readable JSON

### 9. Troubleshooting

**Issue**: Objects don't appear in Scene View
- Make sure they have Transform and SpriteRenderer
- Check Z-index (should be > 0 usually)
- Verify sprite is loaded

**Issue**: Physics not working
- Check Rigidbody2D is added
- Verify useGravity is true
- Ensure colliders are set up

**Issue**: Can't drag objects in editor
- Click on object first to select
- Make sure it's active (checkbox in Hierarchy)
- Check that you're in edit mode (not playing)

### 10. Next Steps

1. **Create a complete level** using platforms and collectibles
2. **Experiment** with different component combinations
3. **Save and load** your scenes
4. **Extend the engine** with custom components
5. **Build your game** using the visual editor!

## Further Learning

See full documentation in [README.md](README.md)

For advanced usage, explore:
- `src/main/java/com/gameengine/core/` - Core systems
- `src/main/java/com/gameengine/render/` - Rendering
- `src/main/java/com/gameengine/physics/` - Physics
- `src/main/java/com/gameengine/editor/` - Editor UI

Happy game developing! 🎮

