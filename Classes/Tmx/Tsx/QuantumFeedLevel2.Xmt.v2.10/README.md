# TMX Group Quantum Feed Level 2 Xmt v2.10

Generated Java parser for Tmx Quantum Feed Level 2 Xmt v2.10.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Toronto Stock Exchange](..).

## Usage

Gradle project `:tmx-tsx-quantumfeedlevel2-xmt-v2-10` builds package `omi.tmx.tsx.quantumfeedlevel2.xmt.v2_10`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.tmx.tsx.quantumfeedlevel2.xmt.v2_10.messages.application.AssignCopNoOrdersMessage;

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
| `AssignCopNoOrdersMessage` | `messages.application` | `'B'` | 25 |
| `AssignCopOrdersMessage` | `messages.application` | `'A'` | 176 |
| `AssignLimitMessage` | `messages.application` | `'C'` | 296 |
| `HeartbeatBody` | `messages.session` | `'0'` | 6 |
| `MarketStateUpdateMessage` | `messages.application` | `'E'` | 10 |
| `MocImbalanceMessage` | `messages.application` | `'F'` | 30 |
| `OrderBookMessage` | `messages.application` | `'G'` | 40 |
| `OrderBookTermsMessage` | `messages.application` | `'j'` | 46 |
| `OrderBookedMessage` | `messages.application` | `'P'` | 48 |
| `OrderBookedTermsMessage` | `messages.application` | `'m'` | 54 |
| `OrderCancelledMessage` | `messages.application` | `'Q'` | 28 |
| `OrderCancelledTermsMessage` | `messages.application` | `'n'` | 28 |
| `OrderPriceTimeAssignedMessage` | `messages.application` | `'R'` | 48 |
| `OrderPriceTimeAssignedTermsMessage` | `messages.application` | `'o'` | 48 |
| `StockStatusMessage` | `messages.application` | `'I'` | 59 |
| `SymbolStatusMessage` | `messages.application` | `'J'` | 41 |
| `TradeCancelledMessage` | `messages.application` | `'T'` | 21 |
| `TradeCancelledTermsMessage` | `messages.application` | `'q'` | 21 |
| `TradeCorrectionMessage` | `messages.application` | `'U'` | 48 |
| `TradeCorrectionTermsMessage` | `messages.application` | `'r'` | 53 |
| `TradeReportMessage` | `messages.application` | `'S'` | 67 |
| `TradeReportTermsMessage` | `messages.application` | `'p'` | 72 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :tmx-tsx-quantumfeedlevel2-xmt-v2-10:build
```

Run the round trip alone:

```
gradle :tmx-tsx-quantumfeedlevel2-xmt-v2-10:roundTrip
```

