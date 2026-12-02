# Box Options Market Sola Unicast Hsvf v4.5.1

Generated Java Flyweights parser for Box Sola Unicast Hsvf v4.5.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BOX Options Exchange](..).

## Usage

Gradle project `:flyweights-box-boxoptions-solaunicast-hsvf-v4-5-1` builds package `omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BeginningOfComplexOrderSummaryMessage` | `messages.application` |  | 1 |
| `BeginningOfOptionsSummaryMessage` | `messages.application` |  | 1 |
| `BulletinsMessage` | `messages.application` |  | 82 |
| `ComplexOrderGroupStatusMessage` | `messages.application` |  | 4 |
| `GroupStatusMessage` | `messages.application` |  | 8 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Circuit Assurance Message: 'Time' is a TextClock field, which Flyweights does not read yet
- Complex Order Improvement Process Beginning Message Message: 'Improvement Phase Sequential Number' is a TextInteger field, which Flyweights does not read yet
- Complex Order Initial And Improvement Order Message: 'Order Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Complex Order Instrument Keys Message: 'Expiry Year' is a TextInteger field, which Flyweights does not read yet
- Complex Order Instrument Trade Message: 'Volume' is a TextInteger field, which Flyweights does not read yet
- Complex Order Market Depth Message: 'Number Of Levels' is a TextInteger field, which Flyweights does not read yet
- Complex Order Market Sheet Initial And Improvement Order Message: 'Limit Entered For An Order' is a TextInteger field, which Flyweights does not read yet
- Complex Order Quote Message: 'Bid Price Quote Numeric' is a TextInteger field, which Flyweights does not read yet
- Complex Order Summary Message: 'Bid Price' is a TextInteger field, which Flyweights does not read yet
- Complex Order Trade Cancellation Message: 'Volume' is a TextInteger field, which Flyweights does not read yet
- Connection Message: 'Reset Sequence' is a TextInteger field, which Flyweights does not read yet
- End Of Sales Message: 'Time' is a TextClock field, which Flyweights does not read yet
- End Of Transmission Message: 'Time' is a TextClock field, which Flyweights does not read yet
- Gap Sequence Message: 'Sequence Numbers Skipped' is a TextInteger field, which Flyweights does not read yet
- Group Opening Time Message: 'Scheduled Time' is a TextClock field, which Flyweights does not read yet
- Initial And Improvement Order Message: 'Instrument Description' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Sheet Initial And Improvement Order Message: 'Instrument Description' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Improvement Process Beginning Message: 'Instrument Description' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Instrument Keys Message: 'Instrument Description' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Market Depth Message: 'Instrument Description' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Quote Message: 'Instrument Description' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Request For Quote Message: 'Instrument Description' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Summary Message: 'Instrument Description' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Trade Cancellation Message: 'Instrument Description' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Trade Message: 'Instrument Description' is not a field of fixed width and position, which is all Flyweights reads yet
- System Timestamp Message: 'Trading Engine Timestamp' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-box-boxoptions-solaunicast-hsvf-v4-5-1:build
```

