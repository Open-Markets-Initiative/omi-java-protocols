# TMX Group Quantum Feed Level 1 Recovery Xmt v2.8

Generated Java parser for Tmx Quantum Feed Level 1 Recovery Xmt v2.8.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Toronto Stock Exchange](..).

## Usage

Gradle project `:tmx-tsx-quantumfeedlevel1recovery-xmt-v2-8` builds package `omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.messages.session.HeartbeatBody;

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
| `MocImbalanceMessage` | `messages.application` | `'u'` | 62 |
| `QuoteMessage` | `messages.application` | `'w'` | 44 |
| `Reject` | `messages.session` | `'9'` | 36 |
| `ReplayRequest` | `messages.session` | `'5'` | 8 |
| `SequenceJump` | `messages.session` | `'6'` | 5 |
| `StockStatusMessage` | `messages.application` | `'v'` | 84 |
| `SymbolStatusMessage` | `messages.application` | `'J'` | 66 |
| `TradeCancelledMessage` | `messages.application` | `'t'` | 58 |
| `TradeReportMessage` | `messages.application` | `'s'` | 65 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :tmx-tsx-quantumfeedlevel1recovery-xmt-v2-8:build
```

Run the round trip alone:

```
gradle :tmx-tsx-quantumfeedlevel1recovery-xmt-v2-8:roundTrip
```

