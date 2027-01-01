# Euronext Market Data Gateway Sbe v5.24

Generated Java Flyweights parser for Euronext Market Data Gateway Sbe v5.24.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Euronext Optiq](..).

## Usage

Gradle project `:flyweights-euronext-optiq-marketdatagateway-sbe-v5-24` builds package `omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_24`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ApaFullTradeInformationMessage` | `messages.application` |  | 405 |
| `ApaQuotesMessage` | `messages.application` |  | 105 |
| `ApaStandingDataMessage` | `messages.application` |  | 217 |
| `BfInstrumentReferenceMessage` | `messages.application` |  | 658+ |
| `BfInstrumentSuspensionMessage` | `messages.application` |  | 22 |
| `BfTradeMessage` | `messages.application` |  | 148 |
| `BfnavMessage` | `messages.application` |  | 109 |
| `ContractStandingDataMessage` | `messages.application` |  | 185+ |
| `EndOfDayMessage` | `messages.application` |  | 10 |
| `EndOfSnapshotMessage` | `messages.application` |  | 16 |
| `HealthStatusMessage` | `messages.application` |  | 16 |
| `IndexSummaryMessage` | `messages.application` |  | 126 |
| `LisPackageStructureMessage` | `messages.application` |  | 77+ |
| `LongOrderUpdateMessage` | `messages.application` |  | 20+ |
| `MarketStatusChangeMessage` | `messages.application` |  | 12+ |
| `MarketUpdateMessage` | `messages.application` |  | 20+ |
| `OrderUpdateMessage` | `messages.application` |  | 20+ |
| `OutrightStandingDataMessage` | `messages.application` |  | 117+ |
| `PriceUpdateMessage` | `messages.application` |  | 20+ |
| `RealTimeIndexMessage` | `messages.application` |  | 50 |
| `StandingDataMessage` | `messages.application` |  | 453+ |
| `StartOfDayMessage` | `messages.application` |  | 10 |
| `StartOfSnapshotMessage` | `messages.application` |  | 16 |
| `StatisticsMessage` | `messages.application` |  | 15+ |
| `StrategyStandingDataMessage` | `messages.application` |  | 54+ |
| `TechnicalNotificationMessage` | `messages.application` |  | 30 |
| `TimetableMessage` | `messages.application` |  | 18+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Full Trade Information Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-euronext-optiq-marketdatagateway-sbe-v5-24:build
```

