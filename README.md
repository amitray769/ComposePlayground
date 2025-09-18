# Compose Playground

A comprehensive learning app for Android developers to explore Jetpack Compose building blocks and experiment with their parameters in real-time.

## 🎯 Purpose

Compose Playground allows developers to:
- Explore core Compose components (Row, Column, Box, LazyColumn, etc.)
- Tweak parameters live to see how layouts change
- Learn Compose through interactive experimentation
- Understand component behavior without writing code

## 🏗️ Architecture

This project follows **MVVM architecture** with clean separation of concerns:

```
com.example.composeplayground/
├── data/
│   └── model/
│       └── ComponentMeta.kt          # Component metadata model
├── domain/                           # Domain layer (expandable)
├── ui/
│   ├── navigation/
│   │   ├── NavRoutes.kt             # Navigation routes
│   │   └── AppNavGraph.kt           # Navigation graph
│   ├── theme/                       # Material 3 theming
│   │   ├── Color.kt
│   │   ├── Type.kt
│   │   └── Theme.kt
│   ├── home/
│   │   ├── HomeViewModel.kt         # Home screen logic
│   │   └── HomeScreen.kt            # Component list screen
│   ├── components/
│   │   ├── common/                  # Reusable UI components
│   │   │   ├── PlaygroundScaffold.kt
│   │   │   ├── PlaygroundStage.kt
│   │   │   ├── PlaygroundControlPanel.kt
│   │   │   └── ParameterControls.kt
│   │   ├── row/                     # Row component demo
│   │   │   ├── RowViewModel.kt
│   │   │   └── RowScreen.kt
│   │   ├── column/                  # Column component demo
│   │   │   ├── ColumnViewModel.kt
│   │   │   └── ColumnScreen.kt
│   │   └── [other components...]
│   └── utils/
│       ├── Enums.kt                 # Compose parameter enums
│       └── PreviewData.kt           # Sample data
└── MainActivity.kt                   # Single activity entry point
```

## ✨ Features

### Core Components Implemented
- ✅ **Row** - Horizontal layout with arrangement, alignment, spacing, and weight controls
- ✅ **Column** - Vertical layout with arrangement, alignment, spacing, and weight controls  
- ✅ **Box** - Stack layout with alignment, match parent, and Z-order demos
- ✅ **LazyColumn** - Scrollable list with item count, content padding, and arrangement controls
- ✅ **Text** - Typography with font size, weight, alignment, line height, and wrapping options
- 🚧 **LazyRow, Button, Image, ConstraintLayout, FlowRow** - Placeholder screens (ready for implementation)

### Key Features
- **Live Parameter Tweaking** - Instant visual feedback as you adjust controls
- **Dark Mode Support** - Toggle between light and dark themes
- **Reset Functionality** - Restore default parameters with one tap
- **Searchable Component List** - Find components by name, description, or tags
- **Grid Background** - Visual aid for understanding spacing and alignment
- **Parameter Display** - Current settings shown for easy reference

### Reusable Controls
- `SliderControl` - Numeric parameter adjustment
- `EnumRadioRow` - Selection between enumerated options
- `SwitchControl` - Boolean toggles
- `DropdownControl` - Selection from lists
- `NumberField` - Direct numeric input

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog | 2023.1.1 or newer
- Android SDK API 24+ (Android 7.0)
- Kotlin 2.0+

### Setup
1. Clone the repository
2. Open in Android Studio
3. Sync the project 
4. Run the app

### Dependencies
Key libraries used:
- **Jetpack Compose** - Modern UI toolkit
- **Navigation Compose** - Type-safe navigation
- **ViewModel Compose** - State management
- **Material 3** - Design system
- **ConstraintLayout Compose** - Complex layouts (optional)
- **Accompanist FlowLayout** - Flow layouts (optional)

## 🎮 Usage

1. **Browse Components** - Start on the home screen to see all available components
2. **Search & Filter** - Use the search bar to find specific components by name or tags
3. **Experiment** - Tap any component to open its interactive playground
4. **Adjust Parameters** - Use sliders, toggles, and dropdowns to modify behavior
5. **Observe Changes** - Watch the preview update in real-time
6. **Reset** - Use the reset button to restore default values
7. **Toggle Theme** - Switch between light and dark modes

## 🔧 Adding New Components

To add a new component screen:

### 1. Create ViewModel with Parameters
```kotlin
// ui/components/mycomponent/MyComponentViewModel.kt
@Stable
data class MyComponentParams(
    val someProperty: Float = 0f,
    val someEnum: MyEnum = MyEnum.DEFAULT
)

class MyComponentViewModel : ViewModel() {
    private val _params = MutableStateFlow(MyComponentParams())
    val params: StateFlow<MyComponentParams> = _params.asStateFlow()
    
    // Update methods...
}
```

### 2. Create Screen Composable
```kotlin
// ui/components/mycomponent/MyComponentScreen.kt
@Composable
fun MyComponentScreen(
    navController: NavController,
    viewModel: MyComponentViewModel = viewModel()
) {
    val params by viewModel.params.collectAsState()
    
    PlaygroundScaffold(/* ... */) {
        // Preview stage with your component
        PlaygroundStage {
            MyComponent(/* params */)
        }
        
        // Control panel
        PlaygroundControlPanel {
            // Parameter controls
        }
    }
}
```

### 3. Add Navigation Route
```kotlin
// ui/navigation/NavRoutes.kt
sealed class NavRoutes(val route: String) {
    // ... existing routes
    data object MyComponent : NavRoutes("my_component")
}
```

### 4. Register in Navigation Graph
```kotlin
// ui/navigation/AppNavGraph.kt
composable(NavRoutes.MyComponent.route) {
    MyComponentScreen(navController = navController)
}
```

### 5. Add to Home Screen List
```kotlin
// ui/home/HomeViewModel.kt
private val allComponents = listOf(
    // ... existing components
    ComponentMeta(
        route = NavRoutes.MyComponent.route,
        title = "My Component",
        description = "Description of what this component does",
        tags = listOf("Layout", "Custom")
    )
)
```

## 🧪 Testing

The project includes UI tests using Compose Testing:

```kotlin
// Example test
@Test
fun componentScreen_displaysCorrectly() {
    composeTestRule.setContent {
        MyComponentScreen(navController = rememberNavController())
    }
    
    composeTestRule.onNodeWithText("My Component").assertIsDisplayed()
}
```

Run tests with:
```bash
./gradlew connectedAndroidTest
```

## 🎨 Theming

The app uses **Material 3** theming with:
- Dynamic color support (Android 12+)
- Light/dark theme switching
- Consistent typography and color schemes
- Custom component theming

## 📱 Screenshots

*Coming Soon - Add screenshots of the app in action*

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Follow the existing architecture patterns
4. Add tests for new components
5. Update documentation
6. Submit a pull request

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 🔮 Future Enhancements

- **More Components** - TextField, Card, FAB, BottomSheet, etc.
- **Advanced Layouts** - Custom layouts, Modifier chains
- **Animation Playground** - Animation APIs and transitions
- **Code Generation** - Export current parameters as Kotlin code
- **Favorites** - Save and organize favorite configurations
- **Sharing** - Share configurations with others
- **Tutorials** - Guided learning paths for beginners

## 📧 Support

For questions or support, please open an issue on GitHub.

---

**Happy Composing! 🚀**
