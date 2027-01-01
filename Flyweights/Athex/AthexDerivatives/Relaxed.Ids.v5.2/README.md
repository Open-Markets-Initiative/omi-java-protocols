# Athens Exchange Group Athens Exchange Derivatives Market Relaxed Channel Ids v5.2

Generated Java Flyweights parser for Athex Athens Exchange Derivatives Market Relaxed Channel Ids v5.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Athens Exchange Derivatives Market](..).

## Usage

Gradle project `:flyweights-athex-athexderivatives-relaxed-ids-v5-2` builds package `omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ApaPostTradeMessage` | `messages.application` | `'U'` | 699 |
| `ApaPreTradeMessage` | `messages.application` | `'V'` | 699 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-athex-athexderivatives-relaxed-ids-v5-2:build
```

