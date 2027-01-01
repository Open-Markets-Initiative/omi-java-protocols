# The Securities Industry Automation Corporation Output Cta v2.10

Generated Java Flyweights parser for Siac Output Cta v2.10.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Consolidated Tape System](..).

## Usage

Gradle project `:flyweights-siac-cts-output-cta-v2-10` builds package `omi.flyweights.siac.cts.output.cta.v2_10`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ApproximateAdjustedVolumeMarketCenterMessage` | `messages.application` | `'N'` | 23+ |
| `ApproximateTradesAndTotalDollarValueMessage` | `messages.application` | `'O'` | 34 |
| `AuctionStatusMessage` | `messages.application` | `'A'` | 124 |
| `BidAndOfferIndexMessage` | `messages.application` | `'Q'` | 49 |
| `ConsolidatedEndOfDaySummaryMessage` | `messages.application` | `'C'` | 75 |
| `ConsolidatedStartOfDaySummaryMessage` | `messages.application` | `'A'` | 51 |
| `CrossingSessionSummaryMessage` | `messages.application` | `'P'` | 46 |
| `DisasterRecoveryDataCenterActivationMessage` | `messages.application` | `'P'` | 22 |
| `EndOfDayMessage` | `messages.application` | `'Z'` | 22 |
| `EndOfEndOfDaySummaryMessage` | `messages.application` | `'B'` | 22 |
| `EndOfStartOfDaySummaryMessage` | `messages.application` | `'D'` | 22 |
| `FractionalApproximateAdjustedVolumeMarketCenterMessage` | `messages.application` | `'V'` | 23+ |
| `FractionalConsolidatedEndOfDaySummaryMessage` | `messages.application` | `'T'` | 75 |
| `FractionalLongTradeMessage` | `messages.application` | `'R'` | 72 |
| `FractionalParticipantEndOfDaySummaryMessage` | `messages.application` | `'P'` | 80 |
| `FractionalPriorDayTradeCancelErrorMessage` | `messages.application` | `'E'` | 68 |
| `FractionalPriorDayTradeMessage` | `messages.application` | `'R'` | 67 |
| `FractionalShortTradeMessage` | `messages.application` | `'H'` | 38 |
| `FractionalTradeCancelErrorMessage` | `messages.application` | `'E'` | 161 |
| `IndexMessage` | `messages.application` | `'I'` | 41 |
| `LineIntegrityMessage` | `messages.application` | `'T'` | 22 |
| `LongTradeMessage` | `messages.application` | `'L'` | 68 |
| `MarketWideCircuitBreakerDeclineLevelStatusMessage` | `messages.application` | `'K'` | 47 |
| `MarketWideCircuitBreakerStatusMessage` | `messages.application` | `'L'` | 24 |
| `ParticipantEndOfDaySummaryMessage` | `messages.application` | `'D'` | 80 |
| `ParticipantStartOfDaySummaryMessage` | `messages.application` | `'B'` | 47 |
| `PriorDayTradeCancelErrorMessage` | `messages.application` | `'X'` | 64 |
| `PriorDayTradeMessage` | `messages.application` | `'T'` | 63 |
| `ResetBlockSequenceNumberMessage` | `messages.application` | `'L'` | 22 |
| `ShortTradeMessage` | `messages.application` | `'T'` | 36 |
| `StartOfDayMessage` | `messages.application` | `'A'` | 22 |
| `StartOfEndOfDaySummaryMessage` | `messages.application` | `'A'` | 22 |
| `StartOfStartOfDaySummaryMessage` | `messages.application` | `'C'` | 22 |
| `TradeCancelErrorMessage` | `messages.application` | `'X'` | 149 |
| `TradingStatusMessage` | `messages.application` | `'S'` | 72 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Fractional Prior Day Trade Correction Message: two of its fields would both be read as 'saleConditionsSettlementType()' once its nested records are read in place
- Fractional Trade Correction Message: two of its fields would both be read as 'saleConditionsSettlementType()' once its nested records are read in place
- Prior Day Trade Correction Message: two of its fields would both be read as 'saleConditionsSettlementType()' once its nested records are read in place
- Trade Correction Message: two of its fields would both be read as 'saleConditionsSettlementType()' once its nested records are read in place

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-siac-cts-output-cta-v2-10:build
```

