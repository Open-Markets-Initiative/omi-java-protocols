# The Securities Industry Automation Corporation Cta v2.7.f

Generated Java Flyweights parser for Siac Cta v2.7.f.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Consolidated Tape System](..).

## Usage

Gradle project `:flyweights-siac-cts-input-cta-v2-7-f` builds package `omi.flyweights.siac.cts.input.cta.v2_7_f`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ApproximateTradesAndTotalDollarValueMessage` | `messages.application` |  | 12 |
| `AuctionStatusMessage` | `messages.application` |  | 99 |
| `BidAndOfferIndexMessage` | `messages.application` |  | 27 |
| `CrossingSessionMessage` | `messages.application` |  | 24 |
| `FractionalLongTradeMessage` | `messages.application` |  | 44 |
| `FractionalPriorDayTradeCancelErrorMessage` | `messages.application` |  | 46 |
| `FractionalPriorDayTradeMessage` | `messages.application` |  | 45 |
| `FractionalShortTradeMessage` | `messages.application` |  | 16 |
| `FractionalTradeCorrectionMessage` | `messages.application` |  | 53 |
| `IndexMessage` | `messages.application` |  | 19 |
| `LongTradeMessage` | `messages.application` |  | 40 |
| `PriorDayTradeCancelErrorMessage` | `messages.application` |  | 42 |
| `PriorDayTradeMessage` | `messages.application` |  | 41 |
| `RejectionMessage` | `messages.application` |  | 14 |
| `SequenceInformationAndMessageCountResponseMessage` | `messages.application` |  | 20 |
| `ShortTradeMessage` | `messages.application` |  | 14 |
| `TestMessage` | `messages.application` |  | 256 |
| `TradeCancelErrorMessage` | `messages.application` |  | 31 |
| `TradeCorrectionMessage` | `messages.application` |  | 49 |
| `TradingStatusMessage` | `messages.application` |  | 51 |
| `WarningMessage` | `messages.application` |  | 12 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Fractional Prior Day Trade Correction Message: two of its fields would both be read as 'seconds()' once its nested records are read in place
- Prior Day Trade Correction Message: two of its fields would both be read as 'seconds()' once its nested records are read in place

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-siac-cts-input-cta-v2-7-f:build
```

