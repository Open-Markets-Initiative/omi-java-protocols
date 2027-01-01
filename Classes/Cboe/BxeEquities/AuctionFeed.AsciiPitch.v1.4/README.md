# Chicago Board Options Exchange Auction Feed AsciiPitch v1.4

Generated Java parser for Cboe Auction Feed AsciiPitch v1.4.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Cboe BXE](..).

## Usage

Gradle project `:cboe-bxeequities-auctionfeed-asciipitch-v1-4` builds package `omi.cboe.bxeequities.auctionfeed.asciipitch.v1_4`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.cboe.bxeequities.auctionfeed.asciipitch.v1_4.messages.application.AuctionSummaryMessage;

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
| `AuctionSummaryMessage` | `messages.application` | `'j'` | 38 |
| `AuctionUpdateMessage` | `messages.application` | `'l'` | 59 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :cboe-bxeequities-auctionfeed-asciipitch-v1-4:build
```

Run the round trip alone:

```
gradle :cboe-bxeequities-auctionfeed-asciipitch-v1-4:roundTrip
```

