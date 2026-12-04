# Open Markets Initiative Demo Sbe v2

Generated Java Flyweights parser for Omi Demo Sbe v2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Sbe](..).

## Usage

Gradle project `:flyweights-omi-sbe-demo-sbe-v2` builds package `omi.flyweights.omi.sbe.demo.sbe.v2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BoatMessage` | `messages.application` |  | 12 |
| `DroneMessage` | `messages.application` |  | 16 |
| `Sleigh2Message` | `messages.application` |  | 10 |
| `SleighMessage` | `messages.application` |  | 8 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Bike Message: 'Bike Message Speed Group Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Car 2 Message: its layout is not one the Classes target can lay out either
- Car Message: its layout is not one the Classes target can lay out either
- Car With Key Message: its layout is not one the Classes target can lay out either
- Floaty Boat Message: 'Floatfield float' is a Float field, which Flyweights does not read yet
- Plane Message: 'Manufacturer 2' is not a field of fixed width and position, which is all Flyweights reads yet
- Ship 2 Message: 'Ship 2 Message Ship Speed Group 2 Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Ship Message: 'Ship Message Ship Speed Group Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Submarine Message: its layout is not one the Classes target can lay out either
- Tricycle Message: its layout is not one the Classes target can lay out either
- Unicycle Message: its layout is not one the Classes target can lay out either
- Vehicle 2 Message: 'Vehicle 2 Message G 22 Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Vehicle Message: 'Vehicle Message G 1 Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-omi-sbe-demo-sbe-v2:build
```

