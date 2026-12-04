# The Securities Industry Automation Corporation Cta v2.1.Hft

Generated Java parser for Siac Cta v2.1.Hft.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Consolidated Quotation System](..).

## Usage

Gradle project `:siac-cqs-snapshot-cta-v2-1-hft` builds package `omi.siac.cqs.snapshot.cta.v2_1_hft`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.siac.cqs.snapshot.cta.v2_1_hft.messages.application.ConsolidatedSnapshotMessage;

ConsolidatedSnapshotMessage message = new ConsolidatedSnapshotMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ConsolidatedSnapshotMessage` | `messages.application` |  | 95 |
| `FinraSnapshotMessage` | `messages.application` |  | 63 |
| `MarketWideCircuitBreakerDeclineLevelStatusSnapshotMessage` | `messages.application` |  | 25 |
| `ParticipantSnapshotMessage` | `messages.application` |  | 57 |
| `SymbolReferenceDataMessage` | `messages.application` |  | 56 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :siac-cqs-snapshot-cta-v2-1-hft:build
```

Run the round trip alone:

```
gradle :siac-cqs-snapshot-cta-v2-1-hft:roundTrip
```

