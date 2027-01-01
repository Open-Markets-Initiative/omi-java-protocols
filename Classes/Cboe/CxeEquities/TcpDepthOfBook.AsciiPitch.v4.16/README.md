# Chicago Board Options Exchange Tcp Depth Of Book AsciiPitch v4.16

Generated Java parser for Cboe Tcp Depth Of Book AsciiPitch v4.16.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Cboe CXE](..).

## Usage

Gradle project `:cboe-cxeequities-tcpdepthofbook-asciipitch-v4-16` builds package `omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.AddOrderExpanded;

AddOrderExpanded message = new AddOrderExpanded();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderExpanded` | `messages.application` | `'t'` | 55 |
| `AddOrderMessage` | `messages.application` | `'A'` | 36 |
| `AddOrderMessageLongForm` | `messages.application` | `'c'` | 51 |
| `AuctionSummaryMessage` | `messages.application` | `'j'` | 38 |
| `AuctionUpdateMessage` | `messages.application` | `'l'` | 59 |
| `OrderCancelMessage` | `messages.application` | `'X'` | 18 |
| `OrderCancelMessageLongForm` | `messages.application` | `'x'` | 22 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 34 |
| `OrderExecutedMessageLongForm` | `messages.application` | `'e'` | 38 |
| `StatisticsMessage` | `messages.application` | `'Z'` | 29 |
| `SymbolClearMessage` | `messages.application` | `'s'` | 8 |
| `TradeMessage` | `messages.application` | `'P'` | 52 |
| `TradeMessageExtendedForm` | `messages.application` | `'O'` | 89 |
| `TradeMessageLongForm` | `messages.application` | `'q'` | 67 |
| `TradeMessageUnknownSymbol` | `messages.application` | `'k'` | 93 |
| `TradingStatusMessage` | `messages.application` | `'H'` | 12 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :cboe-cxeequities-tcpdepthofbook-asciipitch-v4-16:build
```

Run the round trip alone:

```
gradle :cboe-cxeequities-tcpdepthofbook-asciipitch-v4-16:roundTrip
```

