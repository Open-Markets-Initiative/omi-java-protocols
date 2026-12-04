# Athens Exchange Group Athens Exchange Derivatives Market Real Time Channel Ids v5.2

Generated Java parser for Athex Athens Exchange Derivatives Market Real Time Channel Ids v5.2.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Athens Exchange Derivatives Market](..).

## Usage

Gradle project `:athex-athexderivatives-realtime-ids-v5-2` builds package `omi.athex.athexderivatives.realtime.ids.v5_2`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.AdministrativeMessage;

AdministrativeMessage message = new AdministrativeMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AdministrativeMessage` | `messages.application` | `'F'` | 0 |
| `CancelledOrderMessage` | `messages.application` | `'R'` | 117 |
| `CancelledTradeMessage` | `messages.application` | `'I'` | 147 |
| `ClosingPriceMessage` | `messages.application` | `'L'` | 32 |
| `ControlMessage` | `messages.application` | `'K'` | 1 |
| `ExchangeNotificationsMessage` | `messages.application` | `'S'` | 154 |
| `HighLowLimitModificationMessage` | `messages.application` | `'N'` | 56 |
| `IndexMessage` | `messages.application` | `'C'` | 24 |
| `InstrumentStateMessage` | `messages.application` | `'O'` | 38 |
| `InstrumentSummaryMessage` | `messages.application` | `'G'` | 103 |
| `MarketStatusMessage` | `messages.application` | `'P'` | 2 |
| `OrderMessage` | `messages.application` | `'Q'` | 147 |
| `ProjectedAuctionAuctionOpenProjectedClosePriceMessage` | `messages.application` | `'M'` | 62 |
| `QuoteMessage` | `messages.application` | `'B'` | 18 |
| `TradeMessage` | `messages.application` | `'A'` | 147 |
| `StartOfDayControlMessage` | `messages.application` | `'A'` | 0 |
| `EndOfDayControlMessage` | `messages.application` | `'H'` | 0 |
| `LineVerificationControlMessage` | `messages.application` | `'T'` | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :athex-athexderivatives-realtime-ids-v5-2:build
```

Run the round trip alone:

```
gradle :athex-athexderivatives-realtime-ids-v5-2:roundTrip
```

