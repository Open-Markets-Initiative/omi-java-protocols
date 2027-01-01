# Chicago Board Options Exchange Auction Feed AsciiPitch v1.4

Generated Java Flyweights parser for Cboe Auction Feed AsciiPitch v1.4.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe CXE](..).

## Usage

Gradle project `:flyweights-cboe-cxeequities-auctionfeed-asciipitch-v1-4` builds package `omi.flyweights.cboe.cxeequities.auctionfeed.asciipitch.v1_4`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionSummaryMessage` | `messages.application` | `'j'` | 38 |
| `AuctionUpdateMessage` | `messages.application` | `'l'` | 59 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-cxeequities-auctionfeed-asciipitch-v1-4:build
```

