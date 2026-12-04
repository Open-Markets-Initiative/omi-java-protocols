# Miami International Holdings Administrative Information Subscriber Mach v2.6.b

Generated Java parser for Miax Administrative Information Subscriber Mach v2.6.b.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [MIAX Options](..).

## Usage

Gradle project `:miax-miaxoptions-ais-mach-v2-6-b` builds package `omi.miax.miaxoptions.ais.mach.v2_6_b`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.miax.miaxoptions.ais.mach.v2_6_b.messages.application.ComplexLiquiditySeekingEventNotificationMessage;

ComplexLiquiditySeekingEventNotificationMessage message = new ComplexLiquiditySeekingEventNotificationMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Decode one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers:

```java
import omi.miax.miaxoptions.ais.mach.v2_6_b.dispatch.PacketDecoder;
import omi.miax.miaxoptions.ais.mach.v2_6_b.types.Message;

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
| `ComplexLiquiditySeekingEventNotificationMessage` | `messages.application` | `'l'` | 42 |
| `ComplexStrategyDefinitionUpdateMessage` | `messages.application` | `'C'` | 33 |
| `EndOfRefreshNotificationMessage` | `messages.application` | `'E'` | 1 |
| `RefreshRequestMessage` | `messages.application` | `'R'` | 1 |
| `SimpleLiquiditySeekingEventNotificationMessage` | `messages.application` | `'L'` | 46 |
| `SimpleSeriesUpdateMessage` | `messages.application` | `'P'` | 72 |
| `SystemStateMessage` | `messages.application` | `'S'` | 17 |
| `SystemTimeMessage` | `messages.application` | `'1'` | 4 |
| `TheoreticalSettlementPriceNotificationMessage` | `messages.application` | `'N'` | 32 |
| `TheoreticalSettlementReferencePriceNotificationMessage` | `messages.application` | `'M'` | 110 |
| `UnderlyingTradingStatusNotificationMessage` | `messages.application` | `'H'` | 25 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

No public capture of this protocol is configured, so the build workflow does not run its capture test. Please post captures to [omi-data-packets](https://github.com/Open-Markets-Initiative/omi-data-packets) if you can.

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :miax-miaxoptions-ais-mach-v2-6-b:build
```

Run the round trip alone:

```
gradle :miax-miaxoptions-ais-mach-v2-6-b:roundTrip
```

Run the capture test on a capture or a directory of captures, its path relative to the directory gradle runs in:

```
gradle :miax-miaxoptions-ais-mach-v2-6-b:captureTest -Pcapture=/path/to/capture.pcap
```

