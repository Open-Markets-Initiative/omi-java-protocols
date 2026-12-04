# The Securities Industry Automation Corporation Cta v2.11.Hft

Generated Java Flyweights parser for Siac Cta v2.11.Hft.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Consolidated Tape System](..).

## Usage

Gradle project `:flyweights-siac-cts-output-cta-v2-11-hft` builds package `omi.flyweights.siac.cts.output.cta.v2_11_hft`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ApproximateAdjustedVolumeMarketCenterMessage` | `messages.application` |  | 1+ |
| `ApproximateTradesAndTotalDollarValueMessage` | `messages.application` |  | 12 |
| `AuctionStatusMessage` | `messages.application` |  | 102 |
| `BidAndOfferIndexMessage` | `messages.application` |  | 27 |
| `ConsolidatedEndOfDaySummaryMessage` | `messages.application` |  | 53 |
| `ConsolidatedStartOfDaySummaryMessage` | `messages.application` |  | 29 |
| `CrossingSessionSummaryMessage` | `messages.application` |  | 24 |
| `FractionalApproximateAdjustedVolumeMarketCenterMessage` | `messages.application` |  | 1+ |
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
| `PriorDayTradeMessage` | `messages.application` |  | 41 |
| `ShortTradeMessage` | `messages.application` |  | 14 |
| `SymbolReferenceDataMessage` | `messages.application` |  | 183 |
| `TradeCancelErrorMessage` | `messages.application` |  | 127 |
| `TradeCorrectionMessage` | `messages.application` |  | 146 |
| `TradingStatusMessage` | `messages.application` |  | 50 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Prior Day Trade Correction Message: two of its fields would both be read as 'seconds()' once its nested records are read in place

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-siac-cts-output-cta-v2-11-hft:build
```

