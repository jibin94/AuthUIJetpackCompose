# Grocery App - Jetpack Compose Auth UI

## Project Structure

```
app/src/main/java/com/jibin/authuijetpackcompose/
├── domain/model/          # User data models
├── presentation/
│   ├── components/        # Reusable UI components
│   ├── navigation/        # Navigation logic
│   └── screens/          # Auth screens (welcome/login/signup)
├── utils/                # Validation & string constants
└── ui/theme/            # Grocery app theme (green colors)
```

## Key Components

### Reusable Components
- **AuthButton**: Dark green buttons with validation states
- **AuthTextField**: Text inputs with real-time validation and error messages
- **AuthNavigationRow**: Navigation links between screens

### Form Validation
- **Real-time validation**: Email format, password length (6+ chars), name length (2+ chars)

## Navigation Routes
- `WELCOME`: Fresh Mart landing page
- `LOGIN`: Sign in for grocery shopping
- `SIGNUP`: Account creation for delivery