# Moscow Exchange SIMBA Spectra Futures Instrument Incremental Simba v9.12.0

Generated Java Flyweights parser for Moex SIMBA Spectra Futures Instrument Incremental Simba v9.12.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MOEX Derivatives Market](..).

## Usage

Gradle project `:flyweights-moex-spectra-futinfoincremental-simba-v9-12-0` builds package `omi.flyweights.moex.spectra.futinfoincremental.simba.v9_12_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `SecurityGroupStatusMessage` | `messages.application` |  | 38 |
| `SecurityMassStatusMessage` | `messages.application` |  | 4+ |
| `SecurityStatusMessage` | `messages.application` |  | 86 |
| `SequenceResetMessage` | `messages.application` |  | 4 |
| `TradingSessionStatusMessage` | `messages.application` |  | 48 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Discrete Auction Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-moex-spectra-futinfoincremental-simba-v9-12-0:build
```

