# TMX Group Quantum Feed Level 2 Recovery Xmt v2.2

Generated Java parser for Tmx Quantum Feed Level 2 Recovery Xmt v2.2.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [TSX Alpha Exchange](..).

## Usage

Gradle project `:tmx-tsxalpha-quantumfeedlevel2recovery-xmt-v2-2` builds package `omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.messages.session.HeartbeatBody;

HeartbeatBody message = new HeartbeatBody();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `HeartbeatBody` | `messages.session` | `'0'` | 6 |
| `LoginRequest` | `messages.session` | `'1'` | 12 |
| `LoginResponse` | `messages.session` | `'2'` | 13 |
| `Logout` | `messages.session` | `'3'` | 4 |
| `MarketStateUpdateMessage` | `messages.application` | `'E'` | 10 |
| `OrderBookMessage` | `messages.application` | `'G'` | 43 |
| `OrderBookedMessage` | `messages.application` | `'P'` | 51 |
| `OrderCancelledMessage` | `messages.application` | `'Q'` | 31 |
| `OrderPriceTimeAssignedMessage` | `messages.application` | `'R'` | 51 |
| `Reject` | `messages.session` | `'9'` | 36 |
| `ReplayRequest` | `messages.session` | `'5'` | 8 |
| `SequenceJump` | `messages.session` | `'6'` | 5 |
| `StockStatusMessage` | `messages.application` | `'I'` | 62 |
| `SymbolStatusMessage` | `messages.application` | `'J'` | 53 |
| `TradeCancelledMessage` | `messages.application` | `'T'` | 24 |
| `TradeCancelledTermsMessage` | `messages.application` | `'q'` | 24 |
| `TradeCorrectionMessage` | `messages.application` | `'U'` | 52 |
| `TradeCorrectionTermsMessage` | `messages.application` | `'r'` | 55 |
| `TradeReportMessage` | `messages.application` | `'S'` | 71 |
| `TradeReportTermsMessage` | `messages.application` | `'p'` | 74 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :tmx-tsxalpha-quantumfeedlevel2recovery-xmt-v2-2:build
```

Run the round trip alone:

```
gradle :tmx-tsxalpha-quantumfeedlevel2recovery-xmt-v2-2:roundTrip
```

