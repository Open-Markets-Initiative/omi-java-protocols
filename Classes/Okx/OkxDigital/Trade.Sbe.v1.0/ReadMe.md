# OKX Trade Sbe v1.0

Generated Java parser for Okx Trade Sbe v1.0.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [OKX Digital](..).

## Usage

Gradle project `:okx-okxdigital-trade-sbe-v1-0` builds package `omi.okx.okxdigital.trade.sbe.v1_0`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.okx.okxdigital.trade.sbe.v1_0.messages.application.AmendOrderMessage;

AmendOrderMessage message = new AmendOrderMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AmendOrderMessage` | `messages.application` |  | 67 |
| `AmendOrderResponseMessage` | `messages.application` |  | 64 |
| `AmendOrdersMessage` | `messages.application` |  | 20 |
| `AmendOrdersResponseMessage` | `messages.application` |  | 16 |
| `CancelOrderMessage` | `messages.application` |  | 32 |
| `CancelOrderResponseMessage` | `messages.application` |  | 52 |
| `CancelOrdersMessage` | `messages.application` |  | 12 |
| `CancelOrdersResponseMessage` | `messages.application` |  | 16 |
| `PlaceOrderMessage` | `messages.application` |  | 62 |
| `PlaceOrderResponseMessage` | `messages.application` |  | 72 |
| `PlaceOrdersMessage` | `messages.application` |  | 20 |
| `PlaceOrdersResponseMessage` | `messages.application` |  | 16 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :okx-okxdigital-trade-sbe-v1-0:build
```

Run the round trip alone:

```
gradle :okx-okxdigital-trade-sbe-v1-0:roundTrip
```

