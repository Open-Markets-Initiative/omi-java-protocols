# OKX Market Data Sbe v1.0

Generated Java parser for Okx Market Data Sbe v1.0.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [OKX Digital](..).

## Usage

Gradle project `:okx-okxdigital-marketdata-sbe-v1-0` builds package `omi.okx.okxdigital.marketdata.sbe.v1_0`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.okx.okxdigital.marketdata.sbe.v1_0.messages.application.BboTbtChannelEventMessage;

BboTbtChannelEventMessage message = new BboTbtChannelEventMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BboTbtChannelEventMessage` | `messages.application` |  | 74 |
| `BooksL2TbtChannelEventMessage` | `messages.application` |  | 50 |
| `BooksL2TbtElpChannelEventMessage` | `messages.application` |  | 50 |
| `BooksL2TbtElpExponentUpdateEventMessage` | `messages.application` |  | 42 |
| `BooksL2TbtExponentUpdateEventMessage` | `messages.application` |  | 42 |
| `SnapshotDepthResponseEventMessage` | `messages.application` |  | 34 |
| `TradesChannelEventMessage` | `messages.application` |  | 62 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :okx-okxdigital-marketdata-sbe-v1-0:build
```

Run the round trip alone:

```
gradle :okx-okxdigital-marketdata-sbe-v1-0:roundTrip
```

