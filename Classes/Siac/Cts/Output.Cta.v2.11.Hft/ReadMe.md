# The Securities Industry Automation Corporation Cta v2.11.Hft

Generated Java parser for Siac Cta v2.11.Hft.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Consolidated Tape System](..).

## Usage

Gradle project `:siac-cts-output-cta-v2-11-hft` builds package `omi.siac.cts.output.cta.v2_11_hft`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.siac.cts.output.cta.v2_11_hft.messages.application.ApproximateAdjustedVolumeMarketCenterMessage;

ApproximateAdjustedVolumeMarketCenterMessage message = new ApproximateAdjustedVolumeMarketCenterMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ApproximateAdjustedVolumeMarketCenterMessage` | `messages.application` |  | 1 |
| `ApproximateTradesAndTotalDollarValueMessage` | `messages.application` |  | 12 |
| `AuctionStatusMessage` | `messages.application` |  | 102 |
| `BidAndOfferIndexMessage` | `messages.application` |  | 27 |
| `ConsolidatedEndOfDaySummaryMessage` | `messages.application` |  | 53 |
| `ConsolidatedStartOfDaySummaryMessage` | `messages.application` |  | 29 |
| `CrossingSessionSummaryMessage` | `messages.application` |  | 24 |
| `FractionalApproximateAdjustedVolumeMarketCenterMessage` | `messages.application` |  | 1 |
| `FractionalConsolidatedEndOfDaySummaryMessage` | `messages.application` |  | 53 |
| `FractionalLongTradeMessage` | `messages.application` |  | 50 |
| `FractionalParticipantEndOfDaySummaryMessage` | `messages.application` |  | 58 |
| `FractionalPriorDayTradeCancelErrorMessage` | `messages.application` |  | 46 |
| `FractionalPriorDayTradeCorrectionMessage` | `messages.application` |  | 45 |
| `FractionalPriorDayTradeMessage` | `messages.application` |  | 45 |
| `FractionalShortTradeMessage` | `messages.application` |  | 16 |
| `FractionalTradeCancelErrorMessage` | `messages.application` |  | 139 |
| `FractionalTradeCorrectionMessage` | `messages.application` |  | 162 |
| `IndexMessage` | `messages.application` |  | 19 |
| `LongTradeMessage` | `messages.application` |  | 46 |
| `MarketWideCircuitBreakerDeclineLevelStatusMessage` | `messages.application` |  | 25 |
| `MarketWideCircuitBreakerStatusMessage` | `messages.application` |  | 2 |
| `ParticipantEndOfDaySummaryMessage` | `messages.application` |  | 58 |
| `ParticipantStartOfDaySummaryMessage` | `messages.application` |  | 25 |
| `PriorDayTradeCancelErrorMessage` | `messages.application` |  | 42 |
| `PriorDayTradeCorrectionMessage` | `messages.application` |  | 69 |
| `PriorDayTradeMessage` | `messages.application` |  | 41 |
| `ShortTradeMessage` | `messages.application` |  | 14 |
| `SymbolReferenceDataMessage` | `messages.application` |  | 183 |
| `TradeCancelErrorMessage` | `messages.application` |  | 127 |
| `TradeCorrectionMessage` | `messages.application` |  | 146 |
| `TradingStatusMessage` | `messages.application` |  | 50 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :siac-cts-output-cta-v2-11-hft:build
```

Run the round trip alone:

```
gradle :siac-cts-output-cta-v2-11-hft:roundTrip
```

