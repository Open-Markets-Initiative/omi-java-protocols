# Open Markets Initiative Demo Sbe v2

Generated Java parser for Omi Demo Sbe v2.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Sbe](..).

## Usage

Gradle project `:omi-sbe-demo-sbe-v2` builds package `omi.omi.sbe.demo.sbe.v2`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.omi.sbe.demo.sbe.v2.messages.application.BikeMessage;

BikeMessage message = new BikeMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Decode one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers:

```java
import omi.omi.sbe.demo.sbe.v2.dispatch.PacketDecoder;
import omi.omi.sbe.demo.sbe.v2.types.Message;

PacketDecoder.Decoded decoded = PacketDecoder.decode(payload, 0, payload.length);
for (Message message : decoded.messages()) {
    System.out.println(message);
}
```

`decoded.complete()` says whether every counted message lay inside the packet, and `decoded.undecoded()` counts the messages of a type this package does not decode.

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BikeMessage` | `messages.application` |  | 5 |
| `BoatMessage` | `messages.application` |  | 12 |
| `DroneMessage` | `messages.application` |  | 16 |
| `FloatyBoatMessage` | `messages.application` |  | 24 |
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
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

No public capture of this protocol is configured, so the build workflow does not run its capture test. Please post captures to [omi-data-packets](https://github.com/Open-Markets-Initiative/omi-data-packets) if you can.

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :omi-sbe-demo-sbe-v2:build
```

Run the round trip alone:

```
gradle :omi-sbe-demo-sbe-v2:roundTrip
```

Run the capture test on a capture or a directory of captures, its path relative to the directory gradle runs in:

```
gradle :omi-sbe-demo-sbe-v2:captureTest -Pcapture=/path/to/capture.pcap
```

