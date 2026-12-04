# Tradelogiq Markets Inc. Omega Multicast Level 2 Itch v2.01

Generated Java parser for Tradelogiq Omega Multicast Level 2 Itch v2.01.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Omega ATS](..).

## Usage

Gradle project `:tradelogiq-omegaats-multicastlevel2-itch-v2-01` builds package `omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.AddOrderMessage;

AddOrderMessage message = new AddOrderMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'A'` | 27 |
| `CrossTradeMessage` | `messages.application` | `'Q'` | 31 |
| `ExtendedStockDirectoryMessage` | `messages.application` | `'r'` | 71 |
| `OrderCancelMessage` | `messages.application` | `'X'` | 19 |
| `OrderDeleteMessage` | `messages.application` | `'D'` | 15 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 27 |
| `OrderExecutedWithPriceMessage` | `messages.application` | `'C'` | 31 |
| `OrderReplaceMessage` | `messages.application` | `'U'` | 27 |
| `RequestPacket` | `messages.session` |  | 20 |
| `StockDirectoryMessage` | `messages.application` | `'R'` | 39 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 15 |
| `SystemEventMessage` | `messages.application` | `'S'` | 11 |
| `TradeAmendMessage` | `messages.application` | `'M'` | 39 |
| `TradeBustMessage` | `messages.application` | `'B'` | 15 |
| `TradeMessage` | `messages.application` | `'P'` | 31 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :tradelogiq-omegaats-multicastlevel2-itch-v2-01:build
```

Run the round trip alone:

```
gradle :tradelogiq-omegaats-multicastlevel2-itch-v2-01:roundTrip
```

