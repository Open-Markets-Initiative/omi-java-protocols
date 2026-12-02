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
| `GroupStatusMessage` | `messages.application` |  | 8 |
| `GroupStatusStrategiesMessage` | `messages.application` |  | 4 |
| `StrategyRfqMessage` | `messages.application` |  | 40 |
| `SwapFutureBeginningOfSummaryMessage` | `messages.application` |  | 1 |
| `UnderlyingInstrumentKeysMessage` | `messages.application` |  | 37 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Bulletins Message: 'Bulletin' is not a field of fixed width and position, which is all Flyweights reads yet
- Circuit Assurance Message: 'Time' is a TextClock field, which Flyweights does not read yet
- End Of Sales Message: 'Time' is a TextClock field, which Flyweights does not read yet
- End Of Transmission Message: 'Time' is a TextClock field, which Flyweights does not read yet
- Error Message: 'Error Code' is a TextInteger field, which Flyweights does not read yet
- Future Options Instrument Keys Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Future Options Market Depth Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Future Options Quote Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Future Options Rfq Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Future Options Summary Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Future Options Trade Cancellation Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Future Options Trade Correction Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Future Options Trade Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Futures Instrument Keys Message: 'Delivery Year Futures' is a TextInteger field, which Flyweights does not read yet
- Futures Market Depth Message: 'Delivery Year Futures' is a TextInteger field, which Flyweights does not read yet
- Futures Quote Message: 'Delivery Year Futures' is a TextInteger field, which Flyweights does not read yet
- Futures Rfq Message: 'Delivery Year Futures' is a TextInteger field, which Flyweights does not read yet
- Futures Summary Message: 'Delivery Year Futures' is a TextInteger field, which Flyweights does not read yet
- Futures Trade Cancellation Message: 'Delivery Year Futures' is a TextInteger field, which Flyweights does not read yet
- Futures Trade Correction Message: 'Delivery Year Futures' is a TextInteger field, which Flyweights does not read yet
- Futures Trade Message: 'Delivery Year Futures' is a TextInteger field, which Flyweights does not read yet
- Instrument Schedule Notice Future Message: 'Delivery Year Futures' is a TextInteger field, which Flyweights does not read yet
- Instrument Schedule Notice Futures Option Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Instrument Schedule Notice Option Message: 'Strike Price Schedule Notice Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Schedule Notice Strategy Message: 'Scheduled Status Change Time' is a TextClock field, which Flyweights does not read yet
- Instrument Schedule Notice Swap Future Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Login Message: 'Login Timestamp' is a TextInteger field, which Flyweights does not read yet
- Option Instrument Keys Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Market Depth Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Quote Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Rfq Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Summary Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Trade Cancellation Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Trade Correction Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Trade Message: 'Strike Price Instrument Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Retransmission Request Message: 'Start' is a TextInteger field, which Flyweights does not read yet
- Strategy Instrument Keys Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Strategy Market Depth Message: 'Number Of Level' is a TextInteger field, which Flyweights does not read yet
- Strategy Quote Message: 'Bid Price Quote Strategy Quote Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Summary Message: 'Bid Price Summary Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Trade Cancellation Message: 'Volume' is a TextInteger field, which Flyweights does not read yet
- Strategy Trade Correction Message: 'Volume' is a TextInteger field, which Flyweights does not read yet
- Strategy Trade Message: 'Volume' is a TextInteger field, which Flyweights does not read yet
- Swap Future Instrument Keys Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Swap Future Market Depth Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Swap Future Quote Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Swap Future Rfq Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Swap Future Summary Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Swap Future Trade Cancellation Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Swap Future Trade Correction Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Swap Future Trade Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Tick Table Message: 'Number Of Entries' is a TextInteger field, which Flyweights does not read yet
- Timebeat Message: 'Time With Milliseconds' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tmx-mx-solatcpretransmission-hsvf-v1-11:build
```

