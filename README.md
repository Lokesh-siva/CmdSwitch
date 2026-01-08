# CmdSwitch

An IntelliJ IDEA plugin that lets you switch between open project windows using `Cmd+number` shortcuts (or `Ctrl+number` on Windows/Linux).

## Features

- **Quick window switching**: Press `Cmd+1` to switch to the 1st window, `Cmd+2` for the 2nd, and so on up to `Cmd+9`
- **Cross-platform**: Uses `Cmd` on macOS and `Ctrl` on Windows/Linux
- **Overrides default shortcuts**: Replaces the default tool window shortcuts (Find, Run, Debug, etc.) with window switching

## Installation

### From ZIP (Recommended)

1. Build the plugin:
   ```bash
   ./gradlew buildPlugin
   ```

2. The ZIP file will be created at:
   ```
   build/distributions/CmdSwitch-1.0-SNAPSHOT.zip
   ```

3. In IntelliJ IDEA:
   - Go to **Settings/Preferences** → **Plugins**
   - Click the gear icon → **Install Plugin from Disk...**
   - Select the ZIP file
   - Restart the IDE

### Development Mode

Run the plugin in a sandbox IDE for testing:
```bash
./gradlew runIde
```

## Usage

| Shortcut | Action |
|----------|--------|
| `Cmd+1` / `Ctrl+1` | Switch to 1st project window |
| `Cmd+2` / `Ctrl+2` | Switch to 2nd project window |
| `Cmd+3` / `Ctrl+3` | Switch to 3rd project window |
| `Cmd+4` / `Ctrl+4` | Switch to 4th project window |
| `Cmd+5` / `Ctrl+5` | Switch to 5th project window |
| `Cmd+6` / `Ctrl+6` | Switch to 6th project window |
| `Cmd+7` / `Ctrl+7` | Switch to 7th project window |
| `Cmd+8` / `Ctrl+8` | Switch to 8th project window |
| `Cmd+9` / `Ctrl+9` | Switch to 9th project window |

**Note**: Windows are numbered in the order they were opened.

## Project Structure

```
src/main/
├── kotlin/com/cmdswitch/cmdswitch/
│   ├── SwitchWindowAction.kt         # Main action that switches windows
│   └── WindowSwitchActionPromoter.kt # Ensures our actions take priority
└── resources/META-INF/
    ├── plugin.xml                    # Plugin configuration
    └── pluginIcon.svg                # Plugin icon
```

## Requirements

- IntelliJ IDEA 2025.2 or later
- JDK 21

## Building

```bash
# Build the plugin ZIP
./gradlew buildPlugin

# Run in sandbox IDE
./gradlew runIde

# Run tests
./gradlew test
```

## License

MIT License
