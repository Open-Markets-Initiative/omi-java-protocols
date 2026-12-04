# Open Markets Initiative Example Sbe v1

Generated Java parser for Omi Example Sbe v1.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Sbe](..).

## Usage

Gradle project `:omi-sbe-example-sbe-v1` builds package `omi.omi.sbe.example.sbe.v1`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.omi.sbe.example.sbe.v1.messages.application.BikeMessage;

BikeMessage message = new BikeMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BikeMessage` | `messages.application` |  | 5 |
| `BoatMessage` | `messages.application` |  | 12 |
| `DroneMessage` | `messages.application` |  | 16 |
| `OpraNbboQuoteMessage` | `messages.application` |  | 43 |
| `PlaneMessage` | `messages.application` |  | 5 |
| `Ship2Message` | `messages.application` |  | 12 |
| `ShipMessage` | `messages.application` |  | 12 |
| `Sleigh2Message` | `messages.application` |  | 10 |
| `SleighMessage` | `messages.application` |  | 8 |
| `Vehicle2Message` | `messages.application` |  | 17 |
| `VehicleMessage` | `messages.application` |  | 9 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :omi-sbe-example-sbe-v1:build
```

Run the round trip alone:

```
gradle :omi-sbe-example-sbe-v1:roundTrip
```

