# National Association of Securities Dealers Automated Quotations (Nasdaq) Xmp Tcp v1.0

Generated Java parser for Nasdaq Xmp Tcp v1.0.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Common](..).

## Usage

Gradle project `:nasdaq-common-xmp-tcp-v1-0` builds package `omi.nasdaq.common.xmp.tcp.v1_0`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nasdaq.common.xmp.tcp.v1_0.messages.session.TipDataPacket;

TipDataPacket message = new TipDataPacket();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `TipDataPacket` | `messages.session` | `'\u0005'` | 1 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nasdaq-common-xmp-tcp-v1-0:build
```

Run the round trip alone:

```
gradle :nasdaq-common-xmp-tcp-v1-0:roundTrip
```

