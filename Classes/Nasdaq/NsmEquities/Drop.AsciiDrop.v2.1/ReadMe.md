# National Association of Securities Dealers Automated Quotations (Nasdaq) Drop AsciiDrop v2.1

Generated Java parser for Nasdaq Drop AsciiDrop v2.1.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:nasdaq-nsmequities-drop-asciidrop-v2-1` builds package `omi.nasdaq.nsmequities.drop.asciidrop.v2_1`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nasdaq.nsmequities.drop.asciidrop.v2_1.messages.application.ExistingOrderCanceledMessage;

ExistingOrderCanceledMessage message = new ExistingOrderCanceledMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ExistingOrderCanceledMessage` | `messages.application` | `'X'` | 99 |
| `ExistingOrderCancelledAiqMessage` | `messages.application` | `'Y'` | 99 |
| `ExistingOrderExecutedMessage` | `messages.application` | `'E'` | 99 |
| `ExistingOrderReplacedMessage` | `messages.application` | `'U'` | 99 |
| `NewOrderAcceptedMessage` | `messages.application` | `'A'` | 99 |
| `PreviousExecutionBrokenMessage` | `messages.application` | `'B'` | 99 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nasdaq-nsmequities-drop-asciidrop-v2-1:build
```

Run the round trip alone:

```
gradle :nasdaq-nsmequities-drop-asciidrop-v2-1:roundTrip
```

