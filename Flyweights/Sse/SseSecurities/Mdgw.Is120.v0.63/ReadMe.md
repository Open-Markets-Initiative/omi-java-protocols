# Shanghai Stock Exchange Market Data Gateway Is120 v0.63

Generated Java Flyweights parser for Sse Market Data Gateway Is120 v0.63.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Shanghai Stock Exchange Securities Market](..).

## Usage

Gradle project `:flyweights-sse-ssesecurities-mdgw-is120-v0-63` builds package `omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ChannelHeartbeat` | `messages.public_` |  | 12 |
| `LogonMessage` | `messages.session` |  | 74 |
| `LogoutMessage` | `messages.session` |  | 260 |
| `MarketStatusMessage` | `messages.application` |  | 14 |
| `RetransmissionMessage` | `messages.public_` |  | 52 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Market Data Snapshot Message: its layout is not one the Classes target can lay out either
- Tick-by-Tick Market Data Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-sse-ssesecurities-mdgw-is120-v0-63:build
```

