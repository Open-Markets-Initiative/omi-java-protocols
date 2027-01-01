# Moscow Exchange SIMBA ASTS Instrument Status Simba v1.13

Generated Java Flyweights parser for Moex SIMBA ASTS Instrument Status Simba v1.13.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [ASTS](..).

## Usage

Gradle project `:flyweights-moex-asts-instrumentstatus-simba-v1-13` builds package `omi.flyweights.moex.asts.instrumentstatus.simba.v1_13`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `SecurityStatusMessage` | `messages.application` |  | 35 |
| `TradingSessionStatusMessage` | `messages.application` |  | 2 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-moex-asts-instrumentstatus-simba-v1-13:build
```

