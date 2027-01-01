# Financial Industry Regulatory Authority Bond Trade Dissemination Service for 144A Transactions Dfi v3.1

Generated Java Flyweights parser for Finra Bond Trade Dissemination Service for 144A Transactions Dfi v3.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Finra TRACE](..).

## Usage

Gradle project `:flyweights-finra-trace-btds144a-dfi-v3-1` builds package `omi.flyweights.finra.trace.btds144a.dfi.v3_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `DailyTradeSummaryMessage` | `messages.application` | `'E'` | 138 |
| `EndOfDayMessage` | `messages.application` | `'J'` | 22 |
| `EndOfTradeReportingMessage` | `messages.application` | `'X'` | 22 |
| `EndOfTransmissionsMessage` | `messages.application` | `'Z'` | 22 |
| `GeneralAdministrativeMessage` | `messages.application` | `'A'` | 22+ |
| `MarketBreadthMessage` | `messages.application` | `'1'` | 218 |
| `MarketSentimentAllSecuritiesMessage` | `messages.application` | `'2'` | 172 |
| `MarketSentimentChurchBondsMessage` | `messages.application` | `'6'` | 172 |
| `MarketSentimentConvertibleBondsMessage` | `messages.application` | `'5'` | 172 |
| `MarketSentimentEquityLinkedNotesMessage` | `messages.application` | `'7'` | 172 |
| `MarketSentimentHighYieldMessage` | `messages.application` | `'4'` | 172 |
| `MarketSentimentInvestmentGradeMessage` | `messages.application` | `'3'` | 172 |
| `MarketSessionCloseMessage` | `messages.application` | `'C'` | 22 |
| `MarketSessionOpenMessage` | `messages.application` | `'O'` | 22 |
| `StartOfDayMessage` | `messages.application` | `'I'` | 22 |
| `TradeCancelMessage` | `messages.application` | `'N'` | 233 |
| `TradeReportMessage` | `messages.application` | `'M'` | 150 |
| `TradingHaltMessage` | `messages.application` | `'H'` | 111 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Trade Correction Message: two of its fields would both be read as 'executionDatetimeYear()' once its nested records are read in place

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-finra-trace-btds144a-dfi-v3-1:build
```

