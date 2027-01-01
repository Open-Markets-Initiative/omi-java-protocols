# Financial Industry Regulatory Authority Trade Data Dissemination Service Dfi v2.1

Generated Java Flyweights parser for Finra Trade Data Dissemination Service Dfi v2.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Finra ORF](..).

## Usage

Gradle project `:flyweights-finra-finraorf-tdds-dfi-v2-1` builds package `omi.flyweights.finra.finraorf.tdds.dfi.v2_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ClosingTradeSummaryReportMessage` | `messages.application` | `'2'` | 114 |
| `EndOfDayMessage` | `messages.application` | `'J'` | 33 |
| `EndOfRetransmissionRequestsMessage` | `messages.application` | `'K'` | 33 |
| `EndOfTradeReportingMessage` | `messages.application` | `'X'` | 33 |
| `EndOfTransmissionsMessage` | `messages.application` | `'Z'` | 33 |
| `GeneralAdministrativeMessage` | `messages.application` | `'A'` | 33+ |
| `LineIntegrityMessage` | `messages.application` | `'T'` | 33 |
| `MarketSessionCloseMessage` | `messages.application` | `'C'` | 33 |
| `MarketSessionOpenMessage` | `messages.application` | `'O'` | 33 |
| `MarketWideCircuitBreakerEventMessage` | `messages.application` | `'M'` | 63 |
| `SequenceNumberResetMessage` | `messages.application` | `'L'` | 33 |
| `StartOfDayMessage` | `messages.application` | `'I'` | 33 |
| `TradeCancelErrorMessage` | `messages.application` | `'7'` | 162 |
| `TradeReportLongFormMessage` | `messages.application` | `'6'` | 110 |
| `TradeReportShortFormMessage` | `messages.application` | `'5'` | 53 |
| `TradingActionMessage` | `messages.application` | `'H'` | 77 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Trade Correction Message: two of its fields would both be read as 'executionDatetimeYear()' once its nested records are read in place

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-finra-finraorf-tdds-dfi-v2-1:build
```

