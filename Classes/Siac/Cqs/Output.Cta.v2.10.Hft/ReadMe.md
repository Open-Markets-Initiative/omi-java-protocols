# The Securities Industry Automation Corporation Cta v2.10.Hft

Generated Java parser for Siac Cta v2.10.Hft.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Consolidated Quotation System](..).

## Usage

Gradle project `:siac-cqs-output-cta-v2-10-hft` builds package `omi.siac.cqs.output.cta.v2_10_hft`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.siac.cqs.output.cta.v2_10_hft.messages.application.AuctionStatusMessage;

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
| `AuctionStatusMessage` | `messages.application` |  | 102 |
| `LongQuoteMessage` | `messages.application` |  | 61 |
| `MarketWideCircuitBreakerDeclineLevelStatusMessage` | `messages.application` |  | 25 |
| `MarketWideCircuitBreakerStatusMessage` | `messages.application` |  | 2 |
| `ShortQuoteMessage` | `messages.application` |  | 15 |
| `SpecialLongQuoteMessage` | `messages.application` |  | 94 |
| `SymbolReferenceDataMessage` | `messages.application` |  | 183 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :siac-cqs-output-cta-v2-10-hft:build
```

Run the round trip alone:

```
gradle :siac-cqs-output-cta-v2-10-hft:roundTrip
```

