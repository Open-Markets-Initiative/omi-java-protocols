# New York Stock Exchange Depth Feed Request Pillar v1.1

Generated Java Flyweights parser for Nyse Depth Feed Request Pillar v1.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nyse National Equities](..).

## Usage

Gradle project `:flyweights-nyse-nationalequities-depthfeedrequest-pillar-v1-1` builds package `omi.flyweights.nyse.nationalequities.depthfeedrequest.pillar.v1_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `HeartbeatResponseMessage` | `messages.application` |  | 10 |
| `RefreshRequestMessage` | `messages.application` |  | 16 |
| `RequestResponseMessage` | `messages.application` |  | 25 |
| `RetransmissionRequestMessage` | `messages.application` |  | 20 |
| `SymbolIndexMappingRequestMessage` | `messages.application` |  | 17 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nyse-nationalequities-depthfeedrequest-pillar-v1-1:build
```

