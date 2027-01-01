# Chicago Board Options Exchange Last Sale AsciiPitch v1.9

Generated Java Flyweights parser for Cboe Last Sale AsciiPitch v1.9.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe CXE](..).

## Usage

Gradle project `:flyweights-cboe-cxeequities-lastsale-asciipitch-v1-9` builds package `omi.flyweights.cboe.cxeequities.lastsale.asciipitch.v1_9`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LastSaleEuropeMessage` | `messages.application` | `'u'` | 157 |
| `LastSaleEuropeMessageNew` | `messages.application` | `'7'` | 239 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-cxeequities-lastsale-asciipitch-v1-9:build
```

