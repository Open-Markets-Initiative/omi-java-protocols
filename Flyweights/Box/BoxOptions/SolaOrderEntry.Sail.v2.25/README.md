# Box Options Market Sola Order Entry Sail v2.25

Generated Java Flyweights parser for Box Sola Order Entry Sail v2.25.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BOX Options Exchange](..).

## Usage

Gradle project `:flyweights-box-boxoptions-solaorderentry-sail-v2-25` builds package `omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionEntry` | `messages.application` |  | 364 |
| `AuctionOrImprovementCancellationAcknowledgement` | `messages.application` |  | 147 |
| `BulkQuote` | `messages.application` |  | 21+ |
| `BulkQuoteAcknowledgement` | `messages.application` |  | 13+ |
| `BulkQuoteData` | `messages.application` |  | 203 |
| `BulkQuoteDataAcknowledgement` | `messages.application` |  | 18 |
| `CancellationOfAllQuotesNotices` | `messages.application` |  | 15 |
| `ComplexOrderAuctionAcknowledgement` | `messages.application` |  | 167 |
| `ComplexOrderAuctionEntry` | `messages.application` |  | 366+ |
| `ConnectionAcknowledgement` | `messages.application` |  | 12 |
| `DirectedOrderAcceptation` | `messages.application` |  | 200 |
| `DirectedOrderCancellationNotice` | `messages.application` |  | 41 |
| `DirectedOrderNotice` | `messages.application` |  | 41 |
| `DirectedRoutedOrderRejectionAndQuote` | `messages.application` |  | 44 |
| `DisconnectionAcknowledgement` | `messages.application` |  | 12 |
| `DisconnectionInstruction` | `messages.application` |  | 2+ |
| `DisconnectionInstructionAcknowledgement` | `messages.application` |  | 12 |
| `EndOfTransmission` | `messages.application` |  | 18 |
| `ErrorNotice` | `messages.application` |  | 358 |
| `ExcludedInstrumentNotice` | `messages.application` |  | 22 |
| `ExecutionCancellationNotice` | `messages.application` |  | 240 |
| `ExecutionNotice` | `messages.application` |  | 240 |
| `GlobalCancellation` | `messages.application` |  | 11 |
| `GlobalCancellationConfirmation` | `messages.application` |  | 11 |
| `GroupStateChange` | `messages.application` |  | 3 |
| `HeartbeatQuestion` | `messages.application` |  | 20 |
| `HeartbeatResponse` | `messages.application` |  | 20 |
| `ImprovementOrderAcknowlegment` | `messages.application` |  | 167 |
| `ImprovementOrderCancellation` | `messages.application` |  | 14 |
| `ImprovementOrderEntry` | `messages.application` |  | 210 |
| `LegExecutionCancellationNotice` | `messages.application` |  | 257 |
| `LegExecutionNotice` | `messages.application` |  | 257 |
| `MarketMakerProtectionSubscription` | `messages.application` |  | 3 |
| `NewComplexOrderInstrument` | `messages.application` |  | 3+ |
| `NewComplexOrderInstrumentAcknowledgement` | `messages.application` |  | 9+ |
| `OrderAcknowledgement` | `messages.application` |  | 167 |
| `OrderCancellation` | `messages.application` |  | 14 |
| `OrderCancellationAcknowledgement` | `messages.application` |  | 167 |
| `OrderCancellationNoticeBySystem` | `messages.application` |  | 167 |
| `OrderEntry` | `messages.application` |  | 221 |
| `OrderModification` | `messages.application` |  | 230 |
| `OrderModificationAcknowledgement` | `messages.application` |  | 167 |
| `OutOfSequence` | `messages.application` |  | 22 |
| `QualityMarketMakerNotification` | `messages.application` |  | 65 |
| `QuoteNotice` | `messages.application` |  | 75 |
| `RequestForQuote` | `messages.application` |  | 14 |
| `StandardAcknowledgement` | `messages.application` |  | 10 |
| `TechnicalErrorNotice` | `messages.application` |  | 218 |
| `TraderStatus` | `messages.application` |  | 10 |
| `UserConnection` | `messages.application` |  | 38+ |
| `UserDisconnection` | `messages.application` |  | 12 |
| `UserGlobalCancellation` | `messages.application` |  | 23 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-box-boxoptions-solaorderentry-sail-v2-25:build
```

