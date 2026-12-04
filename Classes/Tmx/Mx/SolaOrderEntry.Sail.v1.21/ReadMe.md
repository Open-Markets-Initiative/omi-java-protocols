# TMX Group Sola Order Entry Sail v1.21

Generated Java parser for Tmx Sola Order Entry Sail v1.21.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Montreal Exchange](..).

## Usage

Gradle project `:tmx-mx-solaorderentry-sail-v1-21` builds package `omi.tmx.mx.solaorderentry.sail.v1_21`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkCommandAcknowledgement;

BulkCommandAcknowledgement message = new BulkCommandAcknowledgement();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BulkCommandAcknowledgement` | `messages.application` |  | 26 |
| `BulkQuote` | `messages.application` |  | 35 |
| `BulkQuoteAcknowledgement` | `messages.application` |  | 35 |
| `BulkQuoteData` | `messages.application` |  | 174 |
| `BulkQuoteDataAcknowledgement` | `messages.application` |  | 40 |
| `BulkQuoteParticipantBqpProtectionSubscription` | `messages.application` |  | 25 |
| `BulkQuotePrice10Quantity2` | `messages.application` |  | 35 |
| `BulkQuotePrice10Quantity4` | `messages.application` |  | 35 |
| `BulkQuotePrice10Quantity6` | `messages.application` |  | 35 |
| `BulkQuotePrice4Quantity2` | `messages.application` |  | 35 |
| `BulkQuotePrice4Quantity4` | `messages.application` |  | 35 |
| `BulkQuotePrice4Quantity6` | `messages.application` |  | 35 |
| `BulkQuotePrice4Quantity8` | `messages.application` |  | 35 |
| `BulkQuotePrice6Quantity2` | `messages.application` |  | 35 |
| `BulkQuotePrice6Quantity4` | `messages.application` |  | 35 |
| `BulkQuotePrice6Quantity6` | `messages.application` |  | 35 |
| `BulkQuotePrice6Quantity8` | `messages.application` |  | 35 |
| `BulkQuotePrice8Quantity2` | `messages.application` |  | 35 |
| `BulkQuotePrice8Quantity4` | `messages.application` |  | 35 |
| `BulkQuotePrice8Quantity6` | `messages.application` |  | 35 |
| `BulkQuotePrice8Quantity8` | `messages.application` |  | 35 |
| `CancellationOfAllQuotesNotice` | `messages.application` |  | 37 |
| `ConnectionAcknowledgement` | `messages.application` |  | 12 |
| `CrossEntry` | `messages.application` |  | 207 |
| `DisconnectionAcknowledgement` | `messages.application` |  | 12 |
| `DisconnectionInstruction` | `messages.application` |  | 2 |
| `DisconnectionInstructionAcknowledgement` | `messages.application` |  | 12 |
| `EndOfTransmission` | `messages.application` |  | 18 |
| `ErrorNotice` | `messages.application` |  | 126 |
| `ExcludedInstrumentNotice` | `messages.application` |  | 42 |
| `ExecutionCancellationNotice` | `messages.application` |  | 218 |
| `ExecutionNotice` | `messages.application` |  | 218 |
| `FirmRiskConfig` | `messages.application` |  | 26 |
| `GlobalCancellation` | `messages.application` |  | 25 |
| `GlobalCancellationConfirmation` | `messages.application` |  | 33 |
| `GroupStateChange` | `messages.application` |  | 25 |
| `HeartbeatQuestion` | `messages.application` |  | 20 |
| `HeartbeatResponse` | `messages.application` |  | 20 |
| `InstrumentStateChange` | `messages.application` |  | 29 |
| `LegExecutionCancellationNotice` | `messages.application` |  | 235 |
| `LegExecutionNotice` | `messages.application` |  | 235 |
| `NewStrategyInstrument` | `messages.application` |  | 24 |
| `NewStrategyInstrumentAcknowledgement` | `messages.application` |  | 31 |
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
| `RiskLimitsUsage` | `messages.application` |  | 26 |
| `SailRequestForQuoteWithSide` | `messages.application` |  | 37 |
| `SetGlobalRiskLimits` | `messages.application` |  | 101 |
| `SetGroupRiskLimits` | `messages.application` |  | 26 |
| `StandardAcknowledgement` | `messages.application` |  | 32 |
| `TechnicalErrorNotice` | `messages.application` |  | 218 |
| `UserConnection` | `messages.application` |  | 38 |
| `UserDisconnection` | `messages.application` |  | 12 |
| `UserGlobalCancellation` | `messages.application` |  | 37 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :tmx-mx-solaorderentry-sail-v1-21:build
```

Run the round trip alone:

```
gradle :tmx-mx-solaorderentry-sail-v1-21:roundTrip
```

