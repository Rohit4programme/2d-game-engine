# Architecture Overview

## System Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                      GameEngine (Core)                       │
│  - Maintains current scene                                   │
│  - Coordinates all systems                                   │
│  - Manages game loop (update/render cycle)                   │
└─────────────────────────────────────────────────────────────┘
                              ↑
        ┌─────────────────────┼─────────────────────┐
        │                     │                     │
        ↓                     ↓                     ↓
┌──────────────┐    ┌──────────────┐    ┌──────────────┐
│   Scene      │    │ Render       │    │ Physics      │
│              │    │ Engine       │    │ Engine       │
│ - GameObjects│    │              │    │              │
│ - Hierarchy  │    │ - Sprite     │    │ - Collision  │
│ - Lifecycle  │    │ - Camera     │    │ - Gravity    │
└──────────────┘    │ - Layers     │    │ - Forces     │
                    └──────────────┘    └──────────────┘
                            ↑
                    ┌───────┴────────┐
                    ↓                ↓
            ┌──────────────┐  ┌──────────────┐
            │ Asset        │  │ Input        │
            │ Manager      │  │ Manager      │
            │              │  │              │
            │ - Load       │  │ - Keyboard   │
            │ - Cache      │  │ - Mouse      │
            │ - Sprites    │  └──────────────┘
            └──────────────┘
```

## Game Object Component System

```
GameObject
├── Transform (Position, Rotation, Scale)
├── SpriteRenderer (Visual representation)
├── Colliders (Physics boundaries)
│   ├── BoxCollider2D
│   └── CircleCollider2D
├── Rigidbody2D (Physics simulation)
└── Custom Components (Extensible)
```

## Scene Hierarchy

```
Scene
├── Root GameObjects
│   ├── Player
│   │   ├── Child 1
│   │   └── Child 2
│   ├── Enemy
│   └── Platform
└── Z-sorting for rendering
```

## Rendering Pipeline

```
Input (Mouse, Keyboard)
        ↓
    Update Scene
        ↓
    Update Physics
        ↓
    Render Engine
        ├─ Get all GameObjects
        ├─ Sort by Z-index
        ├─ Get Transform + SpriteRenderer
        ├─ Apply Camera transform
        ├─ Draw sprite to canvas
        └─ Present frame
```

## Physics Simulation

```
For each collider pair:
1. Check intersection (AABB or Circle)
2. If intersecting:
   - Fire collision event (ENTER/STAY/EXIT)
   - Apply forces if Rigidbody2D
3. Update velocities
4. Update positions based on physics
```

## Data Flow Example: Creating a Player

```
User Input (Editor)
    ↓
HierarchyPanel.addGameObject()
    ↓
Scene.addGameObject(player)
    ↓
Player.addComponent(Transform)
Player.addComponent(SpriteRenderer)
    ↓
InspectorPanel displays properties
    ↓
User edits Transform.x, Transform.y
    ↓
Update reflected in real-time
    ↓
User clicks Play
    ↓
GameEngine.start()
   ↓
Scene.onStart() called
   ↓
Components.onStart() called
   ↓
Game Loop: Update → Physics → Render
```

## Component System Design

```
┌─────────────────────┐
│   <<abstract>>      │
│    Component        │
├─────────────────────┤
│ - gameObject        │
│ - enabled           │
├─────────────────────┤
│ + onStart()         │
│ + onUpdate(dt)      │
│ + onDestroy()       │
│ + serialize()       │
└─────────────────────┘
         △
         │
    ┌────┴────┬──────────────┬─────────────┐
    │          │              │             │
┌───┴──┐  ┌────┴──┐  ┌───────┴──┐  ┌────────┴────┐
│Tranfm│  │Sprite │  │Collider2D│  │Rigidbody2D  │
│orm   │  │Renderer│  │          │  │             │
└──────┘  └───────┘  └──────────┘  └─────────────┘
```

## Editor Architecture

```
GameEngineEditor (Main Window)
├─ Toolbar (Play, Stop, Save, Load)
├─ SplitPane Container
│   ├─ Left: HierarchyPanel
│   ├─ Center: 
│   │   ├─ SceneViewPanel (Editor viewport)
│   │   └─ GameViewPanel (Runtime viewport)
│   └─ Right:
│       ├─ InspectorPanel (Properties)
│       └─ AssetBrowserPanel (Assets)
└─ Bottom: ConsolePanel (Logs)
```

## Serialization Format (JSON)

```json
{
  "id": "scene-uuid",
  "name": "Scene Name",
  "gameObjects": [
    {
      "id": "object-uuid",
      "name": "Player",
      "active": true,
      "components": [
        {
          "type": "Transform",
          "x": 100,
          "y": 100,
          "rotation": 0,
          "scaleX": 1,
          "scaleY": 1,
          "z": 0
        }
      ],
      "children": []
    }
  ]
}
```

## Threading Model

- **Single-threaded**: All game logic on JavaFX Application Thread
- **Input**: Handled via event system (non-blocking)
- **Rendering**: Immediate mode (JavaFX Canvas)
- **Physics**: Simulated each frame (deterministic)

## Key Design Patterns

### 1. Component Pattern
- GameObjects are containers for components
- Loose coupling between systems
- Easy to add/remove functionality

### 2. Observer Pattern
- Editor listens to scene changes
- Panels update on events
- Decoupled UI from engine

### 3. Factory Pattern
- Component creation in Inspector
- GameObject instantiation
- Asset loading

### 4. Serialization Pattern
- JSON representation of scenes
- Component data persistence
- Game state saving

## Extension Points

```
To extend the engine:

1. Custom Components
   └─ Extend Component class
   └─ Override onUpdate(), onStart()
   └─ Implement serialize()

2. Custom Rendering
   └─ Extend RenderCanvas
   └─ Override drawSprite()

3. Custom Physics
   └─ Override Collider2D
   └─ Implement intersectsWith()

4. Custom Editor Panels
   └─ Extend BorderPane
   └─ Add UI controls
   └─ Connect to engine
```

## Performance Considerations

### Memory
- GameObject pooling (future enhancement)
- Sprite caching in AssetManager
- Component reuse

### CPU
- Z-index sorting O(n log n)
- Collision detection O(n²) with optimizations
- Physics O(n) per frame
- Rendering O(n) with camera culling

### Optimization Strategies
- Disable inactive GameObjects
- Use triggers for non-physical collisions
- Limit max GameObjects per scene
- Profile with JVM tools

## Future Architecture Enhancements

### Level 1 (Next)
- [ ] Scripting system (Groovy or custom DSL)
- [ ] Animation system
- [ ] Audio engine

### Level 2 
- [ ] Lighting system
- [ ] Particle effects
- [ ] Tilemap support

### Level 3 (Advanced)
- [ ] Networking
- [ ] Save/load states
- [ ] Replay system

---

This architecture provides a solid foundation for 2D game development with clear separation of concerns and extensibility for future enhancements.
