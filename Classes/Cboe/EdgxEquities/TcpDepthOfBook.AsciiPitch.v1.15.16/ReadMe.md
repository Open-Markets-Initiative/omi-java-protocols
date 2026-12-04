# Chicago Board Options Exchange Tcp Depth Of Book AsciiPitch v1.15.16

Generated Java parser for Cboe Tcp Depth Of Book AsciiPitch v1.15.16.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Cboe Edgx Equities](..).

## Usage

Gradle project `:cboe-edgxequities-tcpdepthofbook-asciipitch-v1-15-16` builds package `omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.AddOrderExtendedMessage;

AddOrderExtendedMessage message = new AddOrderExtendedMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderExtendedMessage` | `messages.application` | `'1'` | 47 |
| `AddOrderLongMessage` | `messages.application` | `'d'` | 43 |
| `AddOrderShortMessage` | `messages.application` | `'A'` | 36 |
| `AuctionSummaryMessage` | `messages.application` | `'J'` | 29 |
| `AuctionUpdateMessage` | `messages.application` | `'I'` | 59 |
| `ExtendedAuctionSummaryMessage` | `messages.application` | `'4'` | 33 |
| `ExtendedAuctionUpdateMessage` | `messages.application` | `'3'` | 71 |
| `OrderCancelMessage` | `messages.application` | `'X'` | 18 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 30 |
| `RetailPriceImprovementMessage` | `messages.application` | `'R'` | 9 |
| `SymbolClearMessage` | `messages.application` | `'s'` | 8 |
| `TimeReferenceMessage` | `messages.application` | `'T'` | 28 |
| `TradeBreakMessage` | `messages.application` | `'B'` | 12 |
| `TradeExtendedMessage` | `messages.application` | `'2'` | 53 |
| `TradeLongMessage` | `messages.application` | `'r'` | 49 |
| `TradeShortMessage` | `messages.application` | `'P'` | 47 |
| `TradingStatusMessage` | `messages.application` | `'H'` | 12 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :cboe-edgxequities-tcpdepthofbook-asciipitch-v1-15-16:build
```

Run the round trip alone:

```
gradle :cboe-edgxequities-tcpdepthofbook-asciipitch-v1-15-16:roundTrip
```

