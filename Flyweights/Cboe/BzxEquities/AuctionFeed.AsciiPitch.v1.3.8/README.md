# Chicago Board Options Exchange Auction Feed AsciiPitch v1.3.8

Generated Java Flyweights parser for Cboe Auction Feed AsciiPitch v1.3.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Bzx Equities](..).

## Usage

Gradle project `:flyweights-cboe-bzxequities-auctionfeed-asciipitch-v1-3-8` builds package `omi.flyweights.cboe.bzxequities.auctionfeed.asciipitch.v1_3_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionSummaryMessage` | `messages.application` | `'J'` | 29 |
| `AuctionUpdateMessage` | `messages.application` | `'I'` | 59 |
| `ExtendedAuctionSummaryMessage` | `messages.application` | `'4'` | 33 |
| `ExtendedAuctionUpdateMessage` | `messages.application` | `'3'` | 71 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-bzxequities-auctionfeed-asciipitch-v1-3-8:build
```

