# Chicago Board Options Exchange Auction Feed AsciiPitch v1.3.9

Generated Java parser for Cboe Auction Feed AsciiPitch v1.3.9.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Cboe Bzx Equities](..).

## Usage

Gradle project `:cboe-bzxequities-auctionfeed-asciipitch-v1-3-9` builds package `omi.cboe.bzxequities.auctionfeed.asciipitch.v1_3_9`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.cboe.bzxequities.auctionfeed.asciipitch.v1_3_9.messages.application.AuctionSummaryMessage;

AuctionSummaryMessage message = new AuctionSummaryMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionSummaryMessage` | `messages.application` | `'J'` | 29 |
| `AuctionUpdateMessage` | `messages.application` | `'I'` | 59 |
| `ExtendedAuctionSummaryMessage` | `messages.application` | `'4'` | 33 |
| `ExtendedAuctionUpdateMessage` | `messages.application` | `'3'` | 71 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :cboe-bzxequities-auctionfeed-asciipitch-v1-3-9:build
```

Run the round trip alone:

```
gradle :cboe-bzxequities-auctionfeed-asciipitch-v1-3-9:roundTrip
```

