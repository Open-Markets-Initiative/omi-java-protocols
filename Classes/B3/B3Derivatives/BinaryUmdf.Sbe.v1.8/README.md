# Brasil, Bolsa, Balcão Binary Unified Market Data Feed Sbe v1.8

Generated Java parser for B3 Binary Unified Market Data Feed Sbe v1.8.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [B3 Derivatives](..).

## Usage

Gradle project `:b3-b3derivatives-binaryumdf-sbe-v1-8` builds package `omi.b3.b3derivatives.binaryumdf.sbe.v1_8`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.AuctionImbalanceMessage;

AuctionImbalanceMessage message = new AuctionImbalanceMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Decode one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers:

```java
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.dispatch.PacketDecoder;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Message;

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
| `AuctionImbalanceMessage` | `messages.application` |  | 32 |
| `ChannelResetMessage` | `messages.application` |  | 12 |
| `ClosingPriceMessage` | `messages.application` |  | 36 |
| `DeleteOrderMboMessage` | `messages.application` |  | 44 |
| `DeprecatedPriceBandMessage` | `messages.application` |  | 48 |
| `DeprecatedSecurityDefinitionMessage` | `messages.application` |  | 240 |
| `EmptyBookMessage` | `messages.application` |  | 20 |
| `ExecutionStatisticsMessage` | `messages.application` |  | 52 |
| `ExecutionSummaryMessage` | `messages.application` |  | 64 |
| `ForwardTradeMessage` | `messages.application` |  | 68 |
| `HighPriceMessage` | `messages.application` |  | 32 |
| `LastTradePriceMessage` | `messages.application` |  | 68 |
| `LowPriceMessage` | `messages.application` |  | 32 |
| `MassDeleteOrdersMboMessage` | `messages.application` |  | 28 |
| `NewsMessage` | `messages.application` |  | 42 |
| `OpenInterestMessage` | `messages.application` |  | 32 |
| `OpeningPriceMessage` | `messages.application` |  | 44 |
| `OrderMboMessage` | `messages.application` |  | 64 |
| `PriceBandMessage` | `messages.application` |  | 48 |
| `QuantityBandMessage` | `messages.application` |  | 40 |
| `SecurityDefinitionMessage` | `messages.application` |  | 240 |
| `SecurityGroupPhaseMessage` | `messages.application` |  | 32 |
| `SecurityStatusMessage` | `messages.application` |  | 36 |
| `SequenceMessage` | `messages.application` |  | 4 |
| `SettlementPriceMessage` | `messages.application` |  | 36 |
| `SnapshotFullRefreshHeaderMessage` | `messages.application` |  | 32 |
| `SnapshotFullRefreshOrdersMboMessage` | `messages.application` |  | 11 |
| `TheoreticalOpeningPriceMessage` | `messages.application` |  | 40 |
| `TradeBustMessage` | `messages.application` |  | 48 |
| `TradeMessage` | `messages.application` |  | 56 |
| `SequenceResetMessage` | `messages.application` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

The build workflow runs the capture test, strict, on the captures in `B3/B3Derivatives.BinaryUmdf.Sbe.v1.8` from [omi-data-packets](https://github.com/Open-Markets-Initiative/omi-data-packets).

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :b3-b3derivatives-binaryumdf-sbe-v1-8:build
```

Run the round trip alone:

```
gradle :b3-b3derivatives-binaryumdf-sbe-v1-8:roundTrip
```

Run the capture test on a capture or a directory of captures, its path relative to the directory gradle runs in:

```
gradle :b3-b3derivatives-binaryumdf-sbe-v1-8:captureTest -Pcapture=/path/to/capture.pcap
```

