# TMX Group Quantum Feed Level 2 Recovery Xmt v3.6

Generated Java parser for Tmx Quantum Feed Level 2 Recovery Xmt v3.6.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Toronto Stock Exchange](..).

## Usage

Gradle project `:tmx-tsx-quantumfeedlevel2recovery-xmt-v3-6` builds package `omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.AssignCopNoOrdersMessage;

AssignCopNoOrdersMessage message = new AssignCopNoOrdersMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AssignCopNoOrdersMessage` | `messages.application` | `'B'` | 28 |
| `AssignCopOrdersMessage` | `messages.application` | `'A'` | 179 |
| `AssignLimitMessage` | `messages.application` | `'C'` | 299 |
| `HeartbeatBody` | `messages.session` | `'0'` | 6 |
| `LoginRequest` | `messages.session` | `'1'` | 12 |
| `LoginResponse` | `messages.session` | `'2'` | 13 |
| `Logout` | `messages.session` | `'3'` | 4 |
| `MarketStateUpdateMessage` | `messages.application` | `'E'` | 10 |
| `MocImbalanceMessage` | `messages.application` | `'F'` | 62 |
| `OrderBookMessage` | `messages.application` | `'G'` | 43 |
| `OrderBookTermsMessage` | `messages.application` | `'j'` | 49 |
| `OrderBookedMessage` | `messages.application` | `'P'` | 51 |
| `OrderBookedTermsMessage` | `messages.application` | `'m'` | 57 |
| `OrderCancelledMessage` | `messages.application` | `'Q'` | 31 |
| `OrderCancelledTermsMessage` | `messages.application` | `'n'` | 31 |
| `OrderPriceTimeAssignedMessage` | `messages.application` | `'R'` | 51 |
| `OrderPriceTimeAssignedTermsMessage` | `messages.application` | `'o'` | 51 |
| `Reject` | `messages.session` | `'9'` | 36 |
| `ReplayRequest` | `messages.session` | `'5'` | 8 |
| `SequenceJump` | `messages.session` | `'6'` | 5 |
| `StockStatusMessage` | `messages.application` | `'I'` | 64 |
| `SymbolStatusMessage` | `messages.application` | `'J'` | 66 |
| `TradeCancelledMessage` | `messages.application` | `'T'` | 30 |
| `TradeCancelledTermsMessage` | `messages.application` | `'q'` | 24 |
| `TradeCorrectionMessage` | `messages.application` | `'U'` | 60 |
| `TradeCorrectionTermsMessage` | `messages.application` | `'r'` | 56 |
| `TradeReportMessage` | `messages.application` | `'S'` | 79 |
| `TradeReportTermsMessage` | `messages.application` | `'p'` | 75 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :tmx-tsx-quantumfeedlevel2recovery-xmt-v3-6:build
```

Run the round trip alone:

```
gradle :tmx-tsx-quantumfeedlevel2recovery-xmt-v3-6:roundTrip
```

