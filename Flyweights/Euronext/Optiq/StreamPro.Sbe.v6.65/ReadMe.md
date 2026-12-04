# Euronext Stream Pro Sbe v6.65

Generated Java Flyweights parser for Euronext Stream Pro Sbe v6.65.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Euronext Optiq](..).

## Usage

Gradle project `:flyweights-euronext-optiq-streampro-sbe-v6-65` builds package `omi.flyweights.euronext.optiq.streampro.sbe.v6_65`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ChannelsConfigurationMessage` | `messages.application` |  | 793 |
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

- Contract Standing Data Message: 'Contract Standing Data Message Contract Em M Properties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Full Trade Information Message: 'Full Trade Information Message Commercial Full Trade Info Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Lis Package Structure Message: 'Li S Package Structure Message Package Components Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Status Change Message: 'Market Status Change Message Market States Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Update Message: 'Market Update Message Updates Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Outright Standing Data Message: 'Outright Standing Data Message Outright Rep Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Price Update Message: 'Price Update Message Prices Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Standing Data Message: 'Standing Data Message Em M Pattern Rep Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Statistics Message: 'Statistics Message New Stats Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Standing Data Message: 'Strategy Standing Data Message Strategy Standing Datarep 1 Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Timetable Message: 'Timetable Message Timetables Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-euronext-optiq-streampro-sbe-v6-65:build
```

