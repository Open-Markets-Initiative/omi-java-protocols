# TMX Group Sola Tcp Retransmission Hsvf v1.11

Generated Java Flyweights parser for Tmx Sola Tcp Retransmission Hsvf v1.11.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Montreal Exchange](..).

## Usage

Gradle project `:flyweights-tmx-mx-solatcpretransmission-hsvf-v1-11` builds package `omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BeginningOfFutureOptionsSummaryMessage` | `messages.application` |  | 1 |
| `BeginningOfFuturesSummaryMessage` | `messages.application` |  | 1 |
| `BeginningOfOptionsSummaryMessage` | `messages.application` |  | 1 |
| `BeginningOfStrategySummaryMessage` | `messages.application` |  | 1 |
| `CircuitAssuranceMessage` | `messages.application` |  | 6 |
| `EndOfSalesMessage` | `messages.application` |  | 7 |
| `EndOfTransmissionMessage` | `messages.application` |  | 7 |
| `ErrorMessage` | `messages.application` |  | 84 |
| `FuturesRfqMessage` | `messages.application` |  | 21 |
| `GroupStatusMessage` | `messages.application` |  | 8 |
| `GroupStatusStrategiesMessage` | `messages.application` |  | 4 |
| `InstrumentScheduleNoticeFutureMessage` | `messages.application` |  | 19 |
| `InstrumentScheduleNoticeStrategyMessage` | `messages.application` |  | 38 |
| `LoginMessage` | `messages.application` |  | 40 |
| `RetransmissionRequestMessage` | `messages.application` |  | 20 |
| `StrategyRfqMessage` | `messages.application` |  | 40 |
| `SwapFutureBeginningOfSummaryMessage` | `messages.application` |  | 1 |
| `TimebeatMessage` | `messages.application` |  | 9 |
| `UnderlyingInstrumentKeysMessage` | `messages.application` |  | 37 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Bulletins Message: 'Bulletin' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Instrument Keys Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Market Depth Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Quote Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Rfq Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Summary Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Trade Cancellation Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Trade Correction Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Trade Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Instrument Keys Message: 'Maximum Threshold Price Futures Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Market Depth Message: an entry of 'Futures Market Depth Trading Instrument' holds a member Flyweights does not read: 'Bid Price Quote Futures Market Depth Trading Instrument' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Quote Message: 'Bid Price Quote Futures Quote Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Summary Message: 'Bid Price Summary Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Trade Cancellation Message: 'Trade Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Trade Correction Message: 'Trade Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Trade Message: 'Trade Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Schedule Notice Futures Option Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Schedule Notice Option Message: 'Strike Price Schedule Notice Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Schedule Notice Swap Future Message: 'Fixed Rate Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Instrument Keys Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Market Depth Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Quote Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Rfq Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Summary Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Trade Cancellation Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Trade Correction Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Trade Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Instrument Keys Message: 'Maximum Threshold Price Options Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Market Depth Message: an entry of 'Strategy Market Depth Trading Instrument' holds a member Flyweights does not read: 'Bid Price Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Quote Message: 'Bid Price Quote Strategy Quote Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Summary Message: 'Bid Price Summary Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Trade Cancellation Message: 'Trade Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Trade Correction Message: 'Trade Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Trade Message: 'Trade Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Swap Future Instrument Keys Message: 'Fixed Rate Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Swap Future Market Depth Message: 'Fixed Rate Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Swap Future Quote Message: 'Fixed Rate Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Swap Future Rfq Message: 'Fixed Rate Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Swap Future Summary Message: 'Fixed Rate Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Swap Future Trade Cancellation Message: 'Fixed Rate Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Swap Future Trade Correction Message: 'Fixed Rate Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Swap Future Trade Message: 'Fixed Rate Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Tick Table Message: an entry of 'Tick Entry Group' holds a member Flyweights does not read: 'Min Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tmx-mx-solatcpretransmission-hsvf-v1-11:build
```

