# TMX Group Quantum Feed Level 1 Recovery Xmt v2.2

Generated Java parser for Tmx Quantum Feed Level 1 Recovery Xmt v2.2.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [TSX Alpha Exchange](..).

## Usage

Gradle project `:tmx-tsxalpha-quantumfeedlevel1recovery-xmt-v2-2` builds package `omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.messages.application.EquityQuoteMessage;

EquityQuoteMessage message = new EquityQuoteMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `EquityQuoteMessage` | `messages.application` | `'w'` | 44 |
| `HeartbeatBody` | `messages.session` | `'0'` | 6 |
| `LoginRequest` | `messages.session` | `'1'` | 12 |
| `LoginResponse` | `messages.session` | `'2'` | 13 |
| `Logout` | `messages.session` | `'3'` | 4 |
| `Reject` | `messages.session` | `'9'` | 36 |
| `ReplayRequest` | `messages.session` | `'5'` | 8 |
| `SequenceJump` | `messages.session` | `'6'` | 5 |
| `StockStatusMessage` | `messages.application` | `'v'` | 66 |
| `SymbolStatusMessage` | `messages.application` | `'J'` | 53 |
| `TradeCancelledMessage` | `messages.application` | `'t'` | 52 |
| `TradeMessage` | `messages.application` | `'s'` | 57 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :tmx-tsxalpha-quantumfeedlevel1recovery-xmt-v2-2:build
```

Run the round trip alone:

```
gradle :tmx-tsxalpha-quantumfeedlevel1recovery-xmt-v2-2:roundTrip
```

