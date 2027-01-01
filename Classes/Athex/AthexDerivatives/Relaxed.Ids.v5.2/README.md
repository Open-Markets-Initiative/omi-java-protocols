# Athens Exchange Group Athens Exchange Derivatives Market Relaxed Channel Ids v5.2

Generated Java parser for Athex Athens Exchange Derivatives Market Relaxed Channel Ids v5.2.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Athens Exchange Derivatives Market](..).

## Usage

Gradle project `:athex-athexderivatives-relaxed-ids-v5-2` builds package `omi.athex.athexderivatives.relaxed.ids.v5_2`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.athex.athexderivatives.relaxed.ids.v5_2.messages.application.ApaPostTradeMessage;

ApaPostTradeMessage message = new ApaPostTradeMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ApaPostTradeMessage` | `messages.application` | `'U'` | 699 |
| `ApaPreTradeMessage` | `messages.application` | `'V'` | 699 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :athex-athexderivatives-relaxed-ids-v5-2:build
```

Run the round trip alone:

```
gradle :athex-athexderivatives-relaxed-ids-v5-2:roundTrip
```

