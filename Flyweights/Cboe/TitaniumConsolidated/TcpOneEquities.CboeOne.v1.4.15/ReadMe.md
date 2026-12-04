# Chicago Board Options Exchange Tcp One Equities CboeOne v1.4.15

Generated Java Flyweights parser for Cboe Tcp One Equities CboeOne v1.4.15.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Titanium Consolidated](..).

## Usage

Gradle project `:flyweights-cboe-titaniumconsolidated-tcponeequities-cboeone-v1-4-15` builds package `omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BestQuoteUpdateMessage` | `messages.application` |  | 33 |
| `CboeMarketStatusMessage` | `messages.application` |  | 11 |
| `CboeOneLoginMessage` | `messages.application` |  | 24 |
| `ClearQuoteMessage` | `messages.application` |  | 17 |
| `FractionalEndOfDaySummaryMessage` | `messages.application` |  | 57 |
| `FractionalSymbolSummaryMessage` | `messages.application` |  | 65 |
| `FractionalTradeBreakMessage` | `messages.application` |  | 42 |
| `FractionalTradeMessage` | `messages.application` |  | 58 |
| `LoginResponseMessage` | `messages.application` |  | 1 |
| `OpeningClosingPriceMessage` | `messages.application` |  | 26 |
| `ReplayCompleteMessage` | `messages.application` |  | 4 |
| `RpiMessage` | `messages.application` |  | 18 |
| `TradingStatusMessage` | `messages.application` |  | 19 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Adap Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-titaniumconsolidated-tcponeequities-cboeone-v1-4-15:build
```

