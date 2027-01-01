# London Stock Exchange Market Data Sbe v1.12

Generated Java Flyweights parser for Lseg Market Data Sbe v1.12.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [LSEG FX Matching](..).

## Usage

Gradle project `:flyweights-lseg-fxmatching-marketdata-sbe-v1-12` builds package `omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `MdFullRefresh` | `messages.application` |  | 37+ |
| `MdIncrementalRefresh` | `messages.application` |  | 28+ |
| `MdIncrementalRefreshTrades` | `messages.application` |  | 16+ |
| `MdStatistic` | `messages.application` |  | 40+ |
| `SecurityDefinition` | `messages.application` |  | 74 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-lseg-fxmatching-marketdata-sbe-v1-12:build
```

