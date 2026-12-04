# Moscow Exchange SIMBA Spectra Options Instrument Incremental Simba v2.2.0

Generated Java Flyweights parser for Moex SIMBA Spectra Options Instrument Incremental Simba v2.2.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MOEX Derivatives Market](..).

## Usage

Gradle project `:flyweights-moex-spectra-optinfoincremental-simba-v2-2-0` builds package `omi.flyweights.moex.spectra.optinfoincremental.simba.v2_2_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `SecurityDefinitionUpdateReportMessage` | `messages.application` |  | 28 |
| `SecurityStatusMessage` | `messages.application` |  | 70 |
| `SequenceResetMessage` | `messages.application` |  | 4 |
| `TradingSessionStatusMessage` | `messages.application` |  | 40 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-moex-spectra-optinfoincremental-simba-v2-2-0:build
```

