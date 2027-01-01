# TMX Group Index Feed Qrtmd v1.19

Generated Java Flyweights parser for Tmx Index Feed Qrtmd v1.19.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Toronto Stock Exchange](..).

## Usage

Gradle project `:flyweights-tmx-tsx-indexfeed-qrtmd-v1-19` builds package `omi.flyweights.tmx.tsx.indexfeed.qrtmd.v1_19`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `SAndPTsxOfficialIndexLevelMessage` | `messages.application` |  | 122 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tmx-tsx-indexfeed-qrtmd-v1-19:build
```

