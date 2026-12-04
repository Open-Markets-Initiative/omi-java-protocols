# Australian Securities Exchange Asx Trade Itch v3.4

Generated Java parser for Asx Asx Trade Itch v3.4.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Asx Securities](..).

## Usage

Gradle project `:asx-asxsecurities-trade-itch-v3-4` builds package `omi.asx.asxsecurities.trade.itch.v3_4`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.asx.asxsecurities.trade.itch.v3_4.messages.application.AddOrderNoParticipantIdMessage;

AddOrderNoParticipantIdMessage message = new AddOrderNoParticipantIdMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Decode one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers:

```java
import omi.asx.asxsecurities.trade.itch.v3_4.dispatch.PacketDecoder;
import omi.asx.asxsecurities.trade.itch.v3_4.types.Message;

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
| `AddOrderNoParticipantIdMessage` | `messages.application` | `'A'` | 36 |
| `AddOrderParticipantIdMessage` | `messages.application` | `'F'` | 43 |
| `CombinationOrderBookDirectoryMessage` | `messages.application` | `'M'` | 260 |
| `EndOfSnapshotMessage` | `messages.application` | `'G'` | 20 |
| `EquilibriumPriceUpdateMessage` | `messages.application` | `'Z'` | 52 |
| `OrderBookDirectoryMessage` | `messages.application` | `'R'` | 112 |
| `OrderBookStateMessage` | `messages.application` | `'O'` | 28 |
| `OrderDeleteMessage` | `messages.application` | `'D'` | 17 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 51 |
| `OrderExecutedWithPriceMessage` | `messages.application` | `'C'` | 57 |
| `OrderReplaceMessage` | `messages.application` | `'U'` | 35 |
| `SecondsMessage` | `messages.application` | `'T'` | 4 |
| `SystemEventMessage` | `messages.application` | `'S'` | 5 |
| `TickSizeTableEntryMessage` | `messages.application` | `'L'` | 24 |
| `TradeMessage` | `messages.application` | `'P'` | 49 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

No public capture of this protocol is configured, so the build workflow does not run its capture test. Please post captures to [omi-data-packets](https://github.com/Open-Markets-Initiative/omi-data-packets) if you can.

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :asx-asxsecurities-trade-itch-v3-4:build
```

Run the round trip alone:

```
gradle :asx-asxsecurities-trade-itch-v3-4:roundTrip
```

Run the capture test on a capture or a directory of captures, its path relative to the directory gradle runs in:

```
gradle :asx-asxsecurities-trade-itch-v3-4:captureTest -Pcapture=/path/to/capture.pcap
```

