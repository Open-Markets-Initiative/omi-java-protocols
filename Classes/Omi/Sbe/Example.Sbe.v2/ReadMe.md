# Open Markets Initiative Example Sbe v2

Generated Java parser for Omi Example Sbe v2.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Sbe](..).

## Usage

Gradle project `:omi-sbe-example-sbe-v2` builds package `omi.omi.sbe.example.sbe.v2`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.omi.sbe.example.sbe.v2.messages.application.BookOrderMessage;

BookOrderMessage message = new BookOrderMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Decode one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers:

```java
import omi.omi.sbe.example.sbe.v2.dispatch.PacketDecoder;
import omi.omi.sbe.example.sbe.v2.types.Message;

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
| `BookOrderMessage` | `messages.application` |  | 76 |
| `BookTopMessage` | `messages.application` |  | 170 |
| `BookTradeMessage` | `messages.application` |  | 158 |
| `EquityNbboQuoteMessage` | `messages.application` |  | 60 |
| `EquityTradeMessage` | `messages.application` |  | 152 |
| `IndexValueMessage` | `messages.application` |  | 73 |
| `InstrumentDefinitionMessage` | `messages.application` |  | 198 |
| `MarketStateMessage` | `messages.application` |  | 13 |
| `OpraAdministrativeMessage` | `messages.application` |  | 14 |
| `OpraControlMessage` | `messages.application` |  | 9 |
| `OpraEndOfDaySummaryMessage` | `messages.application` |  | 134 |
| `OpraLastSaleMessage` | `messages.application` |  | 111 |
| `OpraNbboQuoteMessage` | `messages.application` |  | 134 |
| `OpraOpenInterestMessage` | `messages.application` |  | 66 |
| `OpraUnderlyingValueMessage` | `messages.application` |  | 57 |
| `OrderMessage` | `messages.application` |  | 75 |
| `SecurityGroupStatusMessage` | `messages.application` |  | 23 |
| `SymbolUniverseMessage` | `messages.application` |  | 49 |
| `TradingDayMessage` | `messages.application` |  | 25 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

No public capture of this protocol is configured, so the build workflow does not run its capture test. Please post captures to [omi-data-packets](https://github.com/Open-Markets-Initiative/omi-data-packets) if you can.

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :omi-sbe-example-sbe-v2:build
```

Run the round trip alone:

```
gradle :omi-sbe-example-sbe-v2:roundTrip
```

Run the capture test on a capture or a directory of captures, its path relative to the directory gradle runs in:

```
gradle :omi-sbe-example-sbe-v2:captureTest -Pcapture=/path/to/capture.pcap
```

