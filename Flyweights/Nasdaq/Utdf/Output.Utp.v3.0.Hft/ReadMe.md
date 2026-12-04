# National Association of Securities Dealers Automated Quotations (Nasdaq) Output Utp v3.0.Hft

Generated Java Flyweights parser for Nasdaq Output Utp v3.0.Hft.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq UTP Trade Data Feed](..).

## Usage

Gradle project `:flyweights-nasdaq-utdf-output-utp-v3-0-hft` builds package `omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionCollarMessage` | `messages.application` |  | 40 |
| `ClosingTradeSummaryReportMessage` | `messages.application` |  | 47+ |
| `CrossSroTradingActionMessage` | `messages.application` |  | 30 |
| `FractionalAsOfTradeMessage` | `messages.application` |  | 59 |
| `FractionalTradeCancelErrorMessage` | `messages.application` |  | 117 |
| `FractionalTradeCorrectionMessage` | `messages.application` |  | 147 |
| `FractionalTradeReportMessageLongFormMessage` | `messages.application` |  | 52 |
| `FractionalTradeReportMessageShortFormMessage` | `messages.application` |  | 38 |
| `IssueSymbolDirectoryMessage` | `messages.application` |  | 61 |
| `LimitUpLimitDownPriceBandMessage` | `messages.application` |  | 36 |
| `MarketCenterTradingActionMessage` | `messages.application` |  | 21 |
| `MarketWideCircuitBreakerDeclineLevelMessage` | `messages.application` |  | 24 |
| `MarketWideCircuitBreakerStatusMessage` | `messages.application` |  | 1 |
| `PriorDayAsOfTradeMessage` | `messages.application` |  | 55 |
| `RegShoShortSalePriceTestRestrictedIndicatorMessage` | `messages.application` |  | 12 |
| `TotalConsolidatedAndMarketCenterVolumeMessage` | `messages.application` |  | 10+ |
| `TradeCancelErrorMessage` | `messages.application` |  | 113 |
| `TradeCorrectionMessage` | `messages.application` |  | 139 |
| `TradeReportMessageLongFormMessage` | `messages.application` |  | 48 |
| `TradeReportMessageShortFormMessage` | `messages.application` |  | 32 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- General Administrative Message: 'Text' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-utdf-output-utp-v3-0-hft:build
```

