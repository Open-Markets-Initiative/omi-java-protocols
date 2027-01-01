# TMX Group Sola Tcp Retransmission Hsvf v1.12.2

Generated Java Flyweights parser for Tmx Sola Tcp Retransmission Hsvf v1.12.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Montreal Exchange](..).

## Usage

Gradle project `:flyweights-tmx-mx-solatcpretransmission-hsvf-v1-12-2` builds package `omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BeginningOfFutureOptionsSummaryMessage` | `messages.application` |  | 13 |
| `BeginningOfFuturesSummaryMessage` | `messages.application` |  | 13 |
| `BeginningOfOptionsSummaryMessage` | `messages.application` |  | 13 |
| `BeginningOfStrategySummaryMessage` | `messages.application` |  | 13 |
| `CircuitAssuranceMessage` | `messages.application` |  | 18 |
| `EndOfSalesMessage` | `messages.application` |  | 19 |
| `EndOfTransmissionMessage` | `messages.application` |  | 19 |
| `ErrorMessage` | `messages.application` |  | 84 |
| `FuturesRequestForQuoteRfqMessage` | `messages.application` |  | 33 |
| `GroupStatusMessage` | `messages.application` |  | 20 |
| `GroupStatusStrategiesMessage` | `messages.application` |  | 16 |
| `InstrumentScheduleNoticeFutureMessage` | `messages.application` |  | 31 |
| `InstrumentScheduleNoticeStrategyMessage` | `messages.application` |  | 50 |
| `LoginMessage` | `messages.application` |  | 40 |
| `RetransmissionRequestMessage` | `messages.application` |  | 20 |
| `StrategyRequestForQuoteRfqMessage` | `messages.application` |  | 52 |
| `UnderlyingInstrumentKeysMessage` | `messages.application` |  | 49 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Bulletins Message: 'Bulletin' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Instrument Keys Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Market Depth Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Quote Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Request For Quote Rfq Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Summary Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Trade Cancellation Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Trade Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Instrument Keys Message: 'Maximum Threshold Price Futures Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Market Depth Message: an entry of 'Futures Market Depth Level' holds a member Flyweights does not read: 'Bid Price Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Quote Message: 'Bid Price Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Summary Message: 'Bid Price Summary Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Trade Cancellation Message: 'Trade Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Trade Correction Message: 'Trade Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Trade Message: 'Trade Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Schedule Notice Futures Option Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Schedule Notice Option Message: 'Option Symbol Schedule Notice' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Instrument Keys Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Market Depth Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Quote Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Request For Quote Rfq Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Summary Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Trade Cancellation Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Trade Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Instrument Keys Message: 'Maximum Threshold Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Market Depth Message: an entry of 'Strategy Market Depth Level' holds a member Flyweights does not read: 'Bid Price Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Quote Message: 'Bid Price Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Summary Message: 'Bid Price Summary Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Trade Cancellation Message: 'Trade Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Trade Message: 'Trade Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Tick Table Message: an entry of 'Tick Entry' holds a member Flyweights does not read: 'Min Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tmx-mx-solatcpretransmission-hsvf-v1-12-2:build
```

