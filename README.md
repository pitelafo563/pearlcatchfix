# PearlMomentumRevert (source project)

Paper 26.3 plugin source intended to preserve the player's existing X/Y/Z velocity during an ender-pearl teleport by cancelling the original pearl teleport event and reissuing the same destination with Paper's relative velocity flags.

## Build

Requires JDK 25 and Gradle 8.14+ (or a compatible Gradle installation).

Run:

```bash
gradle build
```

The plugin jar will be at `build/libs/PearlMomentumRevert-1.0.0.jar`.

## Install

1. Stop the Paper server.
2. Remove/disable the existing Pearl Momentum Fix plugin so two fixes do not compete.
3. Put the built jar in `plugins/`.
4. Start the server and test pearl momentum in X, Y and Z.

## Important test note

This source uses the Paper API's documented `TeleportFlag.Relative.VELOCITY_X/Y/Z`. It has not been compiled or tested against a live Paper 26.3 server in this environment. Test on a copy of the server first. It intentionally does not use `VELOCITY_ROTATION`, so it only targets momentum and does not attempt to change camera rotation.
