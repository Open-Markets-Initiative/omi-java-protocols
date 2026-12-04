# Moscow Exchange SIMBA Spectra Futures Instrument Replay Simba v1.0.4

Generated Java Flyweights parser for Moex SIMBA Spectra Futures Instrument Replay Simba v1.0.4.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MOEX Derivatives Market](..).

## Usage

Gradle project `:flyweights-moex-spectra-futinforeplay-simba-v1-0-4` builds package `omi.flyweights.moex.spectra.futinforeplay.simba.v1_0_4`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `SequenceResetMessage` | `messages.application` |  | 4 |
| `TradingSessionStatusMessage` | `messages.application` |  | 40 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Security Definition Message: 'Security Definition Message No Md Feed Types Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-moex-spectra-futinforeplay-simba-v1-0-4:build
```

