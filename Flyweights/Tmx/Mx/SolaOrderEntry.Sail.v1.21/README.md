# TMX Group Sola Order Entry Sail v1.21

Generated Java Flyweights parser for Tmx Sola Order Entry Sail v1.21.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Montreal Exchange](..).

## Usage

Gradle project `:flyweights-tmx-mx-solaorderentry-sail-v1-21` builds package `omi.flyweights.tmx.mx.solaorderentry.sail.v1_21`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BulkCommandAcknowledgement` | `messages.application` |  | 26+ |
| `BulkQuote` | `messages.application` |  | 35+ |
| `BulkQuoteAcknowledgement` | `messages.application` |  | 35+ |
| `BulkQuoteData` | `messages.application` |  | 174 |
| `BulkQuoteDataAcknowledgement` | `messages.application` |  | 40 |
| `BulkQuoteParticipantBqpProtectionSubscription` | `messages.application` |  | 25 |
| `BulkQuotePrice10Quantity2` | `messages.application` |  | 35+ |
| `BulkQuotePrice10Quantity4` | `messages.application` |  | 35+ |
| `BulkQuotePrice10Quantity6` | `messages.application` |  | 35+ |
| `BulkQuotePrice4Quantity2` | `messages.application` |  | 35+ |
| `BulkQuotePrice4Quantity4` | `messages.application` |  | 35+ |
| `BulkQuotePrice4Quantity6` | `messages.application` |  | 35+ |
| `BulkQuotePrice4Quantity8` | `messages.application` |  | 35+ |
| `BulkQuotePrice6Quantity2` | `messages.application` |  | 35+ |
| `BulkQuotePrice6Quantity4` | `messages.application` |  | 35+ |
| `BulkQuotePrice6Quantity6` | `messages.application` |  | 35+ |
| `BulkQuotePrice6Quantity8` | `messages.application` |  | 35+ |
| `BulkQuotePrice8Quantity2` | `messages.application` |  | 35+ |
| `BulkQuotePrice8Quantity4` | `messages.application` |  | 35+ |
| `BulkQuotePrice8Quantity6` | `messages.application` |  | 35+ |
| `BulkQuotePrice8Quantity8` | `messages.application` |  | 35+ |
| `CancellationOfAllQuotesNotice` | `messages.application` |  | 37 |
| `ConnectionAcknowledgement` | `messages.application` |  | 12 |
| `CrossEntry` | `messages.application` |  | 207 |
| `DisconnectionAcknowledgement` | `messages.application` |  | 12 |
| `DisconnectionInstruction` | `messages.application` |  | 2+ |
| `DisconnectionInstructionAcknowledgement` | `messages.application` |  | 12 |
| `EndOfTransmission` | `messages.application` |  | 18 |
| `ErrorNotice` | `messages.application` |  | 126 |
| `ExcludedInstrumentNotice` | `messages.application` |  | 42+ |
| `ExecutionCancellationNotice` | `messages.application` |  | 218 |
| `ExecutionNotice` | `messages.application` |  | 218 |
| `GlobalCancellation` | `messages.application` |  | 25 |
| `GlobalCancellationConfirmation` | `messages.application` |  | 33 |
| `GroupStateChange` | `messages.application` |  | 25 |
| `HeartbeatQuestion` | `messages.application` |  | 20 |
| `HeartbeatResponse` | `messages.application` |  | 20 |
| `InstrumentStateChange` | `messages.application` |  | 29 |
| `LegExecutionCancellationNotice` | `messages.application` |  | 235 |
| `LegExecutionNotice` | `messages.application` |  | 235 |
| `NewStrategyInstrument` | `messages.application` |  | 24+ |
| `NewStrategyInstrumentAcknowledgement` | `messages.application` |  | 31+ |
| `OrderAcknowledgement` | `messages.application` |  | 148 |
| `OrderCancellation` | `messages.application` |  | 36 |
| `OrderCancellationAcknowledgement` | `messages.application` |  | 148 |
| `OrderCancellationNoticeByModOrSystem` | `messages.application` |  | 148 |
| `OrderEntry` | `messages.application` |  | 181 |
| `OrderModification` | `messages.application` |  | 190 |
| `OrderModificationAcknowledgement` | `messages.application` |  | 148 |
| `OrderReply` | `messages.application` |  | 134 |
| `OrderRequest` | `messages.application` |  | 22 |
| `OutOfSequence` | `messages.application` |  | 22 |
| `OversteppedOrderOrQuoteNotice` | `messages.application` |  | 112 |
| `RequestForQuote` | `messages.application` |  | 36 |
| `RequestForQuoteWithSideAcknowledgement` | `messages.application` |  | 37 |
| `RiskLimitsUsage` | `messages.application` |  | 26+ |
| `SailRequestForQuoteWithSide` | `messages.application` |  | 37 |
| `SetGlobalRiskLimits` | `messages.application` |  | 101 |
| `SetGroupRiskLimits` | `messages.application` |  | 26+ |
| `StandardAcknowledgement` | `messages.application` |  | 32 |
| `TechnicalErrorNotice` | `messages.application` |  | 218 |
| `UserConnection` | `messages.application` |  | 38+ |
| `UserDisconnection` | `messages.application` |  | 12 |
| `UserGlobalCancellation` | `messages.application` |  | 37 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Firm Risk Config: an entry of 'Firm Risk Config Trader Team' holds a member Flyweights does not read: 'Firm Risk Config Trader Team Trader' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tmx-mx-solaorderentry-sail-v1-21:build
```

