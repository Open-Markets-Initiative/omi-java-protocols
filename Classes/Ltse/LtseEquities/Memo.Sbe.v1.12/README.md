# Long-Term Stock Exchange Members Orders Sbe v1.12

Generated Java parser for Ltse Members Orders Sbe v1.12.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Ltse Equities](..).

## Usage

Gradle project `:ltse-ltseequities-memo-sbe-v1-12` builds package `omi.ltse.ltseequities.memo.sbe.v1_12`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.ltse.ltseequities.memo.sbe.v1_12.messages.application.ExecutionReportCanceledMessage;

ExecutionReportCanceledMessage message = new ExecutionReportCanceledMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ExecutionReportCanceledMessage` | `messages.application` | `'\u000B'` | 78 |
| `ExecutionReportNewMessage` | `messages.application` | `'\u0006'` | 141 |
| `ExecutionReportPendingCancelMessage` | `messages.application` | `'\t'` | 81 |
| `ExecutionReportPendingNewMessage` | `messages.application` | `'\u0005'` | 133 |
| `ExecutionReportPendingReplaceMessage` | `messages.application` | `'\r'` | 104 |
| `ExecutionReportRejectedMessage` | `messages.application` | `'\u0007'` | 58 |
| `ExecutionReportReplacedMessage` | `messages.application` | `'\u000E'` | 112 |
| `ExecutionReportRestatementMessage` | `messages.application` | `'\u0011'` | 75 |
| `ExecutionReportTradeBreakMessage` | `messages.application` | `'\u0010'` | 70 |
| `ExecutionReportTradeCorrectionMessage` | `messages.application` | `'\u000F'` | 82 |
| `ExecutionReportTradeMessage` | `messages.application` | `'\b'` | 84 |
| `MassCancelDoneMessage` | `messages.application` | `'\f'` | 24 |
| `MassCancelRejectMessage` | `messages.application` | `'\u0014'` | 56 |
| `MassCancelRequestMessage` | `messages.application` | `'\u0004'` | 47 |
| `NewOrderSingleMessage` | `messages.application` | `'\u0001'` | 100 |
| `OrderCancelRejectMessage` | `messages.application` | `'\u0012'` | 30 |
| `OrderCancelReplaceRequestMessage` | `messages.application` | `'\u0002'` | 71 |
| `OrderCancelRequestMessage` | `messages.application` | `'\u0003'` | 52 |
| `PendingMassCancelMessage` | `messages.application` | `'\n'` | 55 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :ltse-ltseequities-memo-sbe-v1-12:build
```

Run the round trip alone:

```
gradle :ltse-ltseequities-memo-sbe-v1-12:roundTrip
```

