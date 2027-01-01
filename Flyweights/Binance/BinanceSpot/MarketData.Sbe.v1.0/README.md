# Binance Market Data Sbe v1.0

Generated Java Flyweights parser for Binance Market Data Sbe v1.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Binance Spot](..).

## Usage

Gradle project `:flyweights-binance-binancespot-marketdata-sbe-v1-0` builds package `omi.flyweights.binance.binancespot.marketdata.sbe.v1_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BestBidAskStreamEventMessage` | `messages.application` |  | 51+ |
| `DepthDiffStreamEventMessage` | `messages.application` |  | 35+ |
| `DepthSnapshotStreamEventMessage` | `messages.application` |  | 27+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Trades Stream Event Message: 'Trades Group' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-binance-binancespot-marketdata-sbe-v1-0:build
```

