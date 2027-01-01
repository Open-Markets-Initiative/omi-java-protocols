# National Association of Securities Dealers Automated Quotations (Nasdaq) Match View AsciiItch v1.1

Generated Java Flyweights parser for Nasdaq Match View AsciiItch v1.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-matchview-asciiitch-v1-1` builds package `omi.flyweights.nasdaq.nsmequities.matchview.asciiitch.v1_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BestBidAndOfferMessage` | `messages.application` | `'U'` | 28 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-matchview-asciiitch-v1-1:build
```

