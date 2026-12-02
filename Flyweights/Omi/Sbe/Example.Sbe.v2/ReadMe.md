# Open Markets Initiative Example Sbe v2

Generated Java Flyweights parser for Omi Example Sbe v2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Sbe](..).

## Usage

Gradle project `:flyweights-omi-sbe-example-sbe-v2` builds package `omi.flyweights.omi.sbe.example.sbe.v2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BookOrderMessage` | `messages.application` |  | 76 |
| `EquityNbboQuoteMessage` | `messages.application` |  | 60 |
| `EquityTradeMessage` | `messages.application` |  | 152 |
| `MarketStateMessage` | `messages.application` |  | 13 |
| `OpraControlMessage` | `messages.application` |  | 9 |
| `OrderMessage` | `messages.application` |  | 75 |
| `SecurityGroupStatusMessage` | `messages.application` |  | 23 |
| `TradingDayMessage` | `messages.application` |  | 25 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Book Top Message: 'Option Key' is not a field of fixed width and position, which is all Flyweights reads yet
- Book Trade Message: 'Option Key' is not a field of fixed width and position, which is all Flyweights reads yet
- Index Value Message: 'Ticker Key' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Definition Message: 'Option Key' is not a field of fixed width and position, which is all Flyweights reads yet
- Opra Administrative Message: 'Var Ascii Encoding' is not a field of fixed width and position, which is all Flyweights reads yet
- Opra End Of Day Summary Message: 'Option Key' is not a field of fixed width and position, which is all Flyweights reads yet
- Opra Last Sale Message: 'Option Key' is not a field of fixed width and position, which is all Flyweights reads yet
- Opra Nbbo Quote Message: 'Option Key' is not a field of fixed width and position, which is all Flyweights reads yet
- Opra Open Interest Message: 'Option Key' is not a field of fixed width and position, which is all Flyweights reads yet
- Opra Underlying Value Message: 'Ticker Key' is not a field of fixed width and position, which is all Flyweights reads yet
- Symbol Universe Message: 'Ticker Key' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-omi-sbe-example-sbe-v2:build
```

