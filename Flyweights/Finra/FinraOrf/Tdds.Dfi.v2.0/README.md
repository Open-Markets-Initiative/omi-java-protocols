# Financial Industry Regulatory Authority Trade Data Dissemination Service Dfi v2.0

Generated Java Flyweights parser for Finra Trade Data Dissemination Service Dfi v2.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Finra ORF](..).

## Usage

Gradle project `:flyweights-finra-finraorf-tdds-dfi-v2-0` builds package `omi.flyweights.finra.finraorf.tdds.dfi.v2_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ClosingTradeSummaryReportMessage` | `messages.application` | `'2'` | 113 |
| `EndOfDayMessage` | `messages.application` | `'J'` | 30 |
| `EndOfRetransmissionRequestsMessage` | `messages.application` | `'K'` | 30 |
| `EndOfTradeReportingMessage` | `messages.application` | `'X'` | 30 |
| `EndOfTransmissionsMessage` | `messages.application` | `'Z'` | 30 |
| `LineIntegrityMessage` | `messages.application` | `'T'` | 30 |
| `MarketSessionCloseMessage` | `messages.application` | `'C'` | 30 |
| `MarketSessionOpenMessage` | `messages.application` | `'O'` | 30 |
| `MarketWideCircuitBreakerEventMessage` | `messages.application` | `'M'` | 54 |
| `SequenceNumberResetMessage` | `messages.application` | `'L'` | 30 |
| `StartOfDayMessage` | `messages.application` | `'I'` | 30 |
| `TradeCancelErrorMessage` | `messages.application` | `'7'` | 161 |
| `TradeReportLongFormMessage` | `messages.application` | `'6'` | 101 |
| `TradeReportShortFormMessage` | `messages.application` | `'5'` | 50 |
| `TradingActionMessage` | `messages.application` | `'H'` | 68 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- General Administrative Message: 'Text' ends at a byte it is searched for, which Flyweights does not search for yet
- Trade Correction Message: two of its fields would both be read as 'executionDatetimeYear()' once its nested records are read in place

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-finra-finraorf-tdds-dfi-v2-0:build
```

