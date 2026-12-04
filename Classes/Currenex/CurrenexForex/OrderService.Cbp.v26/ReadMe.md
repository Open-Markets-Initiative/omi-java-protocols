# Currenex Order Service Cbp v26

Generated Java parser for Currenex Order Service Cbp v26.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Currenex Forex](..).

## Usage

Gradle project `:currenex-currenexforex-orderservice-cbp-v26` builds package `omi.currenex.currenexforex.orderservice.cbp.v26`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.GapFill;

GapFill message = new GapFill();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `GapFill` | `messages.application` | `'4'` | 5 |
| `Heartbeat` | `messages.application` | `'C'` | 4 |
| `InstrumentInfo` | `messages.application` | `'D'` | 35 |
| `InstrumentInfoRequest` | `messages.application` | `'E'` | 4 |
| `Logon` | `messages.application` | `'A'` | 44 |
| `Logout` | `messages.application` | `'B'` | 27 |
| `NewOrderAck` | `messages.application` | `'M'` | 15 |
| `NewOrderRequest` | `messages.application` | `'L'` | 37 |
| `OrderCancelReject` | `messages.application` | `'O'` | 10 |
| `OrderCancelRequest` | `messages.application` | `'N'` | 10 |
| `OrderCanceledOrExpired` | `messages.application` | `'R'` | 15 |
| `OrderReplaceOrCancelAck` | `messages.application` | `'Q'` | 11 |
| `OrderReplaceOrCancelRequest` | `messages.application` | `'P'` | 22 |
| `PendingFill` | `messages.application` | `'U'` | 33 |
| `PendingFillCancel` | `messages.application` | `'V'` | 16 |
| `ResendRequest` | `messages.application` | `'2'` | 4 |
| `Trade` | `messages.application` | `'T'` | 85 |
| `TradePending` | `messages.application` | `'t'` | 34 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :currenex-currenexforex-orderservice-cbp-v26:build
```

Run the round trip alone:

```
gradle :currenex-currenexforex-orderservice-cbp-v26:roundTrip
```

