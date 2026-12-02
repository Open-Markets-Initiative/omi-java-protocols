# Chicago Board Options Exchange Gap Request Proxy Pitch v1.0.13

Generated Java Flyweights parser for Cboe Gap Request Proxy Pitch v1.0.13.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Canada NEO](..).

## Usage

Gradle project `:flyweights-cboe-neoequities-gaprequestproxy-pitch-v1-0-13` builds package `omi.flyweights.cboe.neoequities.gaprequestproxy.pitch.v1_0_13`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `GapRequestMessage` | `messages.application` |  | 7 |
| `GapResponseMessage` | `messages.application` |  | 8 |
| `LoginMessage` | `messages.application` |  | 20 |
| `LoginResponseMessage` | `messages.application` |  | 1 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-neoequities-gaprequestproxy-pitch-v1-0-13:build
```

