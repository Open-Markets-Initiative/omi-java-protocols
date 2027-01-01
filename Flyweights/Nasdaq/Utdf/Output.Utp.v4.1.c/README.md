# National Association of Securities Dealers Automated Quotations (Nasdaq) Output Utp v4.1.c

Generated Java Flyweights parser for Nasdaq Output Utp v4.1.c.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq UTP Trade Data Feed](..).

## Usage

Gradle project `:flyweights-nasdaq-utdf-output-utp-v4-1-c` builds package `omi.flyweights.nasdaq.utdf.output.utp.v4_1_c`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionCollarMessage` | `messages.application` | `'E'` | 66 |
| `ClosingTradeSummaryReportMessage` | `messages.application` | `'U'` | 73+ |
| `CrossSroTradingActionMessage` | `messages.application` | `'H'` | 56 |
| `CurrentSymbolDirectoryMessage` | `messages.application` | `'B'` | 87 |
| `EndOfConsolidatedLastSaleEligibilityMessage` | `messages.application` | `'S'` | 26 |
| `EndOfDayMessage` | `messages.application` | `'J'` | 26 |
| `EndOfTradeReportingMessage` | `messages.application` | `'X'` | 26 |
| `EndOfTransmissionsMessage` | `messages.application` | `'Z'` | 26 |
| `EnhancedSymbolDirectoryMessage` | `messages.application` | `'F'` | 114 |
| `GeneralAdministrativeMessage` | `messages.application` | `'A'` | 28+ |
| `LimitUpLimitDownPriceBandMessage` | `messages.application` | `'P'` | 62 |
| `MarketCenterTradingActionMessage` | `messages.application` | `'K'` | 47 |
| `MarketSessionCloseMessage` | `messages.application` | `'C'` | 26 |
| `MarketSessionOpenMessage` | `messages.application` | `'O'` | 26 |
| `MarketWideCircuitBreakerDeclineLevelMessage` | `messages.application` | `'C'` | 50 |
| `MarketWideCircuitBreakerStatusMessage` | `messages.application` | `'D'` | 27 |
| `PriorDayAsOfTradeMessage` | `messages.application` | `'Q'` | 85 |
| `RegShoShortSalePriceTestRestrictedIndicatorMessage` | `messages.application` | `'V'` | 38 |
| `StartOfDayMessage` | `messages.application` | `'I'` | 26 |
| `TotalConsolidatedAndMarketCenterVolumeMessage` | `messages.application` | `'V'` | 36+ |
| `TradeCancelErrorMessage` | `messages.application` | `'O'` | 143 |
| `TradeCorrectionMessage` | `messages.application` | `'P'` | 173 |
| `TradeReportMessageLongFormMessage` | `messages.application` | `'N'` | 78 |
| `TradeReportMessageShortFormMessage` | `messages.application` | `'M'` | 64 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-utdf-output-utp-v4-1-c:build
```

