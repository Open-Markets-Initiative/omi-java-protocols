# The Securities Industry Automation Corporation Cta v2.9.b

Generated Java parser for Siac Cta v2.9.b.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Consolidated Quotation System](..).

## Usage

Gradle project `:siac-cqs-input-cta-v2-9-b` builds package `omi.siac.cqs.input.cta.v2_9_b`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.siac.cqs.input.cta.v2_9_b.messages.application.AuctionStatusMessage;

AuctionStatusMessage message = new AuctionStatusMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionStatusMessage` | `messages.application` |  | 99 |
| `LongQuoteMessage` | `messages.application` |  | 55 |
| `OddLotFinraAdfQuoteMessage` | `messages.application` |  | 14 |
| `OddLotLongQuoteMessage` | `messages.application` |  | 14 |
| `OddLotRefreshRequestMessage` | `messages.application` |  | 30 |
| `OddLotShortQuoteMessage` | `messages.application` |  | 8 |
| `RejectionMessage` | `messages.application` |  | 14 |
| `RoundLotFinraAdfQuoteMessage` | `messages.application` |  | 88 |
| `RoundLotLongQuoteMessage` | `messages.application` |  | 55 |
| `RoundLotShortQuoteMessage` | `messages.application` |  | 16 |
| `SequenceInformationAndMessageCountResponseMessage` | `messages.application` |  | 20 |
| `ShortQuoteMessage` | `messages.application` |  | 15 |
| `SpecialLongQuoteMessage` | `messages.application` |  | 88 |
| `TestMessage` | `messages.application` |  | 256 |
| `TradingStatusMessage` | `messages.application` |  | 51 |
| `WarningMessage` | `messages.application` |  | 12 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :siac-cqs-input-cta-v2-9-b:build
```

Run the round trip alone:

```
gradle :siac-cqs-input-cta-v2-9-b:roundTrip
```

