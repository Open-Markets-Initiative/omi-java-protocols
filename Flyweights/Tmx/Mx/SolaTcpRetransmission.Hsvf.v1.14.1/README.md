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
| `CircuitAssuranceMessage` | `messages.application` |  | 6 |
| `EndOfSalesMessage` | `messages.application` |  | 7 |
| `EndOfTransmissionMessage` | `messages.application` |  | 7 |
| `ErrorMessage` | `messages.application` |  | 84 |
| `FutureRequestForQuoteMessage` | `messages.application` |  | 21 |
| `GroupStatusMessage` | `messages.application` |  | 8 |
| `GroupStatusStrategiesMessage` | `messages.application` |  | 4 |
| `InstrumentScheduleNoticeFutureMessage` | `messages.application` |  | 19 |
| `InstrumentScheduleNoticeStrategyMessage` | `messages.application` |  | 38 |
| `LoginMessage` | `messages.application` |  | 40 |
| `RetransmissionRequestMessage` | `messages.application` |  | 22 |
| `StartOfDayMessage` | `messages.application` |  | 9 |
| `StrategyAuctionEndingMessage` | `messages.application` |  | 37 |
| `StrategyRequestForQuoteMessage` | `messages.application` |  | 40 |
| `UnderlyingInstrumentKeysMessage` | `messages.application` |  | 39 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Bulletins Message: 'Bulletin' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Deliverables Message: an entry of 'Bond Definition' holds a member Flyweights does not read: 'Coupon Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Instrument Keys Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Market Depth Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Quote Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Request For Quote Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Summary Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Trade Cancellation Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Options Trade Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Future Trade Cancellation Message: 'Trade Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Instrument Keys Message: 'Maximum Threshold Price Futures Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Market Depth Message: an entry of 'Futures Market Depth Level' holds a member Flyweights does not read: 'Bid Price Quote Market Depth Level HF' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Quote Message: 'Bid Price Quote Futures Quote Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Summary Message: 'Bid Price Summary Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Trade Correction Message: 'Trade Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Futures Trade Message: 'Trade Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Schedule Notice Futures Option Message: 'Future Option Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Schedule Notice Option Message: 'Option Symbol Schedule Notice' is not a field of fixed width and position, which is all Flyweights reads yet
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
- Strategy Auction Beginning Message: 'Initial Order Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Initial And Improvement Order Message: 'Order Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Instrument Keys Message: 'Maximum Threshold Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Market Depth Message: an entry of 'Strategy Market Depth Level' holds a member Flyweights does not read: 'Bid Price Quote Strategy Market Depth Level' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Quote Message: 'Bid Price Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Summary Message: 'Bid Price Summary Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Trade Cancellation Message: 'Trade Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Trade Message: 'Trade Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Tick Table Message: an entry of 'Tick Entry' holds a member Flyweights does not read: 'Min Price Fraction Pair' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tmx-mx-solatcpretransmission-hsvf-v1-14-1:build
```

