# AsiaNext Market Data Replay Amd v1.3

Generated Java Flyweights parser for AsiaNext Market Data Replay Amd v1.3.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [AsiaNext Derivatives](..).

## Usage

Gradle project `:flyweights-asianext-asianextderivatives-replay-amd-v1-3` builds package `omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LoginMessage` | `messages.application` | `'\r'` | 20 |
| `ReplayRequestMessage` | `messages.application` | `'\u000E'` | 8 |
| `ReplayResponseMessage` | `messages.application` | `'\u000F'` | 1 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-asianext-asianextderivatives-replay-amd-v1-3:build
```

