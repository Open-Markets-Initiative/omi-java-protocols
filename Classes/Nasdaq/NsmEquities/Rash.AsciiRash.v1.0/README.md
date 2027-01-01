# National Association of Securities Dealers Automated Quotations (Nasdaq) Rash AsciiRash v1.0

Generated Java parser for Nasdaq Rash AsciiRash v1.0.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:nasdaq-nsmequities-rash-asciirash-v1-0` builds package `omi.nasdaq.nsmequities.rash.asciirash.v1_0`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nasdaq.nsmequities.rash.asciirash.v1_0.messages.application.AcceptedOrderMessage;

AcceptedOrderMessage message = new AcceptedOrderMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AcceptedOrderMessage` | `messages.application` | `'A'` | 146 |
| `AcceptedOrderMessageWithCrossFunctionality` | `messages.application` | `'R'` | 148 |
| `BrokenTradeMessage` | `messages.application` | `'B'` | 24 |
| `CancelOrderMessage` | `messages.application` | `'X'` | 20 |
| `CanceledOrderMessage` | `messages.application` | `'C'` | 21 |
| `EnterOrderMessage` | `messages.application` | `'O'` | 137 |
| `EnterOrderMessageWithCrossFunctionality` | `messages.application` | `'Q'` | 140 |
| `ExecutedOrderMessage` | `messages.application` | `'E'` | 40 |
| `ExecutedWithReferencePriceMessage` | `messages.application` | `'G'` | 51 |
| `RejectedOrderMessage` | `messages.application` | `'J'` | 15 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |
| `TradeCorrectionMessage` | `messages.application` | `'F'` | 41 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nasdaq-nsmequities-rash-asciirash-v1-0:build
```

Run the round trip alone:

```
gradle :nasdaq-nsmequities-rash-asciirash-v1-0:roundTrip
```

