# National Association of Securities Dealers Automated Quotations (Nasdaq) Last Sale Trades FilterView AsciiItch v2.0.2013

Generated Java Flyweights parser for Nasdaq Last Sale Trades FilterView AsciiItch v2.0.2013.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-lastsaletradesfilterview-asciiitch-v2-0-2013` builds package `omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v2_0_2013`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AdjustedClosingPriceMessage` | `messages.application` | `'G'` | 19 |
| `IpoQuotingPeriodUpdateMessage` | `messages.application` | `'K'` | 25 |
| `MwcbDeclineLevelMessage` | `messages.application` | `'V'` | 36 |
| `MwcbStatusMessage` | `messages.application` | `'W'` | 1 |
| `RegShoShortSalePriceTestRestrictedIndicatorMessage` | `messages.application` | `'Y'` | 9 |
| `StockDirectoryMessage` | `messages.application` | `'R'` | 31 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 14 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |
| `TradeCancelErrorMessage` | `messages.application` | `'X'` | 43 |
| `TradeCorrectionMessage` | `messages.application` | `'C'` | 76 |
| `TradeReportMessage` | `messages.application` | `'T'` | 43 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-lastsaletradesfilterview-asciiitch-v2-0-2013:build
```

