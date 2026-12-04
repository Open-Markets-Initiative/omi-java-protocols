# Euronext Market Data Gateway Sbe v5.33

Generated Java Flyweights parser for Euronext Market Data Gateway Sbe v5.33.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Euronext Optiq](..).

## Usage

Gradle project `:flyweights-euronext-optiq-marketdatagateway-sbe-v5-33` builds package `omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_33`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ApaFullTradeInformationMessage` | `messages.application` |  | 405 |
| `ApaQuotesMessage` | `messages.application` |  | 105 |
| `BfInstrumentSuspensionMessage` | `messages.application` |  | 22 |
| `BfTradeMessage` | `messages.application` |  | 148 |
| `BfnavMessage` | `messages.application` |  | 109 |
| `EndOfDayMessage` | `messages.application` |  | 10 |
| `EndOfSnapshotMessage` | `messages.application` |  | 16 |
| `HealthStatusMessage` | `messages.application` |  | 16 |
| `IndexSummaryMessage` | `messages.application` |  | 126 |
| `RealTimeIndexMessage` | `messages.application` |  | 50 |
| `StartOfDayMessage` | `messages.application` |  | 10 |
| `StartOfSnapshotMessage` | `messages.application` |  | 16 |
| `TechnicalNotificationMessage` | `messages.application` |  | 30 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Apa Standing Data Message: 'Maturity Date Optional' is a TextClock field, which Flyweights does not read yet
- Bf Instrument Reference Message: 'Maturity Date Optional' is a TextClock field, which Flyweights does not read yet
- Contract Standing Data Message: 'Contract Emm Properties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Full Trade Information Message: its layout is not one the Classes target can lay out either
- Lis Package Structure Message: 'Package Components Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Long Order Update Message: 'Long Order Updates Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Status Change Message: 'Market States Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Update Message: 'Market Updates Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Update Message: 'Order Updates Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Outright Standing Data Message: 'Maturity Date' is a TextClock field, which Flyweights does not read yet
- Price Update Message: 'Price Updates Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Standing Data Message: 'Maturity Date Optional' is a TextClock field, which Flyweights does not read yet
- Statistics Message: 'New Stats Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Standing Data Message: 'Maturity Date' is a TextClock field, which Flyweights does not read yet
- Timetable Message: 'Timetables Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-euronext-optiq-marketdatagateway-sbe-v5-33:build
```

