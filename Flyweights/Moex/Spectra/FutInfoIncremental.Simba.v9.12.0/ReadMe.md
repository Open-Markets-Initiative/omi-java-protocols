# Moscow Exchange SIMBA Spectra Futures Instrument Incremental Simba v9.12.0

Generated Java Flyweights parser for Moex SIMBA Spectra Futures Instrument Incremental Simba v9.12.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MOEX Derivatives Market](..).

## Usage

Gradle project `:flyweights-moex-spectra-futinfoincremental-simba-v9-12-0` builds package `omi.flyweights.moex.spectra.futinfoincremental.simba.v9_12_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `SecurityGroupStatusMessage` | `messages.application` |  | 38 |
| `SecurityStatusMessage` | `messages.application` |  | 86 |
| `SequenceResetMessage` | `messages.application` |  | 4 |
| `TradingSessionStatusMessage` | `messages.application` |  | 48 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Discrete Auction Message: its layout is not one the Classes target can lay out either
- Security Mass Status Message: 'Security Mass Status Message No Related Sym Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-moex-spectra-futinfoincremental-simba-v9-12-0:build
```

