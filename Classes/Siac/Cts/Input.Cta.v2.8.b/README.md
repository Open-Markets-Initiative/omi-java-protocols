# The Securities Industry Automation Corporation Cta v2.8.b

Generated Java parser for Siac Cta v2.8.b.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Consolidated Tape System](..).

## Usage

Gradle project `:siac-cts-input-cta-v2-8-b` builds package `omi.siac.cts.input.cta.v2_8_b`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.siac.cts.input.cta.v2_8_b.messages.application.ApproximateTradesAndTotalDollarValueMessage;

ApproximateTradesAndTotalDollarValueMessage message = new ApproximateTradesAndTotalDollarValueMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ApproximateTradesAndTotalDollarValueMessage` | `messages.application` |  | 12 |
| `AuctionStatusMessage` | `messages.application` |  | 99 |
| `BidAndOfferIndexMessage` | `messages.application` |  | 27 |
| `CrossingSessionMessage` | `messages.application` |  | 24 |
| `FractionalLongTradeMessage` | `messages.application` |  | 44 |
| `FractionalPriorDayTradeCancelErrorMessage` | `messages.application` |  | 46 |
| `FractionalPriorDayTradeCorrectionMessage` | `messages.application` |  | 77 |
| `FractionalPriorDayTradeMessage` | `messages.application` |  | 45 |
| `FractionalShortTradeMessage` | `messages.application` |  | 16 |
| `FractionalTradeCorrectionMessage` | `messages.application` |  | 53 |
| `IndexMessage` | `messages.application` |  | 19 |
| `LongTradeMessage` | `messages.application` |  | 40 |
| `PriorDayTradeCancelErrorMessage` | `messages.application` |  | 42 |
| `PriorDayTradeCorrectionMessage` | `messages.application` |  | 69 |
| `PriorDayTradeMessage` | `messages.application` |  | 41 |
| `RejectionMessage` | `messages.application` |  | 14 |
| `SequenceInformationAndMessageCountResponseMessage` | `messages.application` |  | 20 |
| `ShortTradeMessage` | `messages.application` |  | 14 |
| `TestMessage` | `messages.application` |  | 256 |
| `TradeCancelErrorMessage` | `messages.application` |  | 31 |
| `TradeCorrectionMessage` | `messages.application` |  | 49 |
| `TradingStatusMessage` | `messages.application` |  | 51 |
| `WarningMessage` | `messages.application` |  | 12 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :siac-cts-input-cta-v2-8-b:build
```

Run the round trip alone:

```
gradle :siac-cts-input-cta-v2-8-b:roundTrip
```

