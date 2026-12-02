# TMX Group Sola Tcp Retransmission Hsvf v1.14.1

Generated Java Flyweights parser for Tmx Sola Tcp Retransmission Hsvf v1.14.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Montreal Exchange](..).

## Usage

Gradle project `:flyweights-tmx-mx-solatcpretransmission-hsvf-v1-14-1` builds package `omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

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
| `StrategyAuctionEndingMessage` | `messages.application` |  | 37 |
| `StrategyRequestForQuoteMessage` | `messages.application` |  | 40 |
| `UnderlyingInstrumentKeysMessage` | `messages.application` |  | 39 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Bulletins Message: 'Bulletin' is not a field of fixed width and position, which is all Flyweights reads yet
- Circuit Assurance Message: 'Time' is a TextClock field, which Flyweights does not read yet
- End Of Sales Message: 'Time' is a TextClock field, which Flyweights does not read yet
- End Of Transmission Message: 'Time' is a TextClock field, which Flyweights does not read yet
- Error Message: 'Error Code' is a TextInteger field, which Flyweights does not read yet
- Future Deliverables Message: 'Future Product' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Instrument Keys Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Market Depth Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Quote Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Request For Quote Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Summary Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Trade Cancellation Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Trade Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Request For Quote Message: 'Future Product' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Trade Cancellation Message: 'Future Product' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Instrument Keys Message: 'Future Product' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Market Depth Message: 'Future Product' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Quote Message: 'Future Product' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Summary Message: 'Future Product' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Trade Correction Message: 'Future Product' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Trade Message: 'Future Product' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Schedule Notice Future Message: 'Future Product' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Schedule Notice Futures Option Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Schedule Notice Option Message: 'Option Symbol Schedule Notice' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Schedule Notice Strategy Message: 'Scheduled Status Change Time' is a TextClock field, which Flyweights does not read yet
- Login Message: 'Login Timestamp' is a TextInteger field, which Flyweights does not read yet
- Option Auction Beginning Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Auction Ending Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Initial And Improvement Order Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Instrument Keys Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Market Depth Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Quote Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Request For Quote Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Summary Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Trade Cancellation Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Trade Message: 'Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Retransmission Request Message: 'Start' is a TextInteger field, which Flyweights does not read yet
- Start Of Day Message: 'Business Date' is a TextClock field, which Flyweights does not read yet
- Strategy Auction Beginning Message: 'Initial Order Quantity' is a TextInteger field, which Flyweights does not read yet
- Strategy Initial And Improvement Order Message: 'Order Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Instrument Keys Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Strategy Market Depth Message: 'Number Of Levels' is a TextInteger field, which Flyweights does not read yet
- Strategy Quote Message: 'Bid Price Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Summary Message: 'Bid Price Summary Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Trade Cancellation Message: 'Volume' is a TextInteger field, which Flyweights does not read yet
- Strategy Trade Message: 'Volume' is a TextInteger field, which Flyweights does not read yet
- Tick Table Message: 'Number Of Entries' is a TextInteger field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tmx-mx-solatcpretransmission-hsvf-v1-14-1:build
```

