# Euronext Stream Pro Regulatory Sbe v6.67

Generated Java Flyweights parser for Euronext Stream Pro Regulatory Sbe v6.67.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Euronext Optiq](..).

## Usage

Gradle project `:flyweights-euronext-optiq-streamproregulatory-sbe-v6-67` builds package `omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_67`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ChannelsConfigurationMessage` | `messages.application` |  | 793 |
| `Rts1PostTradeTransparencyMessage` | `messages.application` |  | 287 |
| `Rts1PreTradeTransparencyMessage` | `messages.application` |  | 172 |
| `Rts2PostTradeTransparencyMessage` | `messages.application` |  | 359 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-euronext-optiq-streamproregulatory-sbe-v6-67:build
```

