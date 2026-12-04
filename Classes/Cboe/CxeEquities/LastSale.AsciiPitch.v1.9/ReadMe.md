# Chicago Board Options Exchange Last Sale AsciiPitch v1.9

Generated Java parser for Cboe Last Sale AsciiPitch v1.9.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Cboe CXE](..).

## Usage

Gradle project `:cboe-cxeequities-lastsale-asciipitch-v1-9` builds package `omi.cboe.cxeequities.lastsale.asciipitch.v1_9`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.messages.application.LastSaleEuropeMessage;

LastSaleEuropeMessage message = new LastSaleEuropeMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LastSaleEuropeMessage` | `messages.application` | `'u'` | 157 |
| `LastSaleEuropeMessageNew` | `messages.application` | `'7'` | 239 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :cboe-cxeequities-lastsale-asciipitch-v1-9:build
```

Run the round trip alone:

```
gradle :cboe-cxeequities-lastsale-asciipitch-v1-9:roundTrip
```

