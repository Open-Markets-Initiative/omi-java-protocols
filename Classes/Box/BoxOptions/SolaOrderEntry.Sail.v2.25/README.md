# Box Options Market Sola Order Entry Sail v2.25

Generated Java parser for Box Sola Order Entry Sail v2.25.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [BOX Options Exchange](..).

## Usage

Gradle project `:box-boxoptions-solaorderentry-sail-v2-25` builds package `omi.box.boxoptions.solaorderentry.sail.v2_25`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.AuctionEntry;

AuctionEntry message = new AuctionEntry();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionEntry` | `messages.application` |  | 364 |
| `AuctionOrImprovementCancellationAcknowledgement` | `messages.application` |  | 147 |
| `BulkQuote` | `messages.application` |  | 21 |
| `BulkQuoteAcknowledgement` | `messages.application` |  | 13 |
| `BulkQuoteData` | `messages.application` |  | 203 |
| `BulkQuoteDataAcknowledgement` | `messages.application` |  | 18 |
| `CancellationOfAllQuotesNotices` | `messages.application` |  | 15 |
| `ComplexOrderAuctionAcknowledgement` | `messages.application` |  | 167 |
| `ComplexOrderAuctionEntry` | `messages.application` |  | 366 |
| `ConnectionAcknowledgement` | `messages.application` |  | 12 |
| `DirectedOrderAcceptation` | `messages.application` |  | 200 |
| `DirectedOrderCancellationNotice` | `messages.application` |  | 41 |
| `DirectedOrderNotice` | `messages.application` |  | 41 |
| `DirectedRoutedOrderRejectionAndQuote` | `messages.application` |  | 44 |
| `DisconnectionAcknowledgement` | `messages.application` |  | 12 |
| `DisconnectionInstruction` | `messages.application` |  | 2 |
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
| `NewComplexOrderInstrument` | `messages.application` |  | 3 |
| `NewComplexOrderInstrumentAcknowledgement` | `messages.application` |  | 9 |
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
| `UserConnection` | `messages.application` |  | 38 |
| `UserDisconnection` | `messages.application` |  | 12 |
| `UserGlobalCancellation` | `messages.application` |  | 23 |
| `ExecutingParticipantConnection` | `messages.application` |  | 0 |
| `ExecutingParticipantDisconnection` | `messages.application` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :box-boxoptions-solaorderentry-sail-v2-25:build
```

Run the round trip alone:

```
gradle :box-boxoptions-solaorderentry-sail-v2-25:roundTrip
```

