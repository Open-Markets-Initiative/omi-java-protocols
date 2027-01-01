# Coinbase Market Data Api Sbe v1.0

Generated Java Flyweights parser for Coinbase Market Data Api Sbe v1.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Deribit](..).

## Usage

Gradle project `:flyweights-coinbase-deribit-marketdataapi-sbe-v1-0` builds package `omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AskDeleteMessage` | `messages.application` |  | 16 |
| `AskPutMessage` | `messages.application` |  | 40 |
| `AskQtyReducedMessage` | `messages.application` |  | 24 |
| `BidDeleteMessage` | `messages.application` |  | 16 |
| `BidPutMessage` | `messages.application` |  | 40 |
| `BidQtyReducedMessage` | `messages.application` |  | 24 |
| `EndOfCycleMessage` | `messages.application` |  | 4 |
| `IndexDefinitionMessage` | `messages.application` |  | 136 |
| `IndexInfoMessage` | `messages.application` |  | 16 |
| `InstrumentDefinitionMessage` | `messages.application` |  | 268+ |
| `InstrumentInfoMessage` | `messages.application` |  | 32 |
| `InstrumentRefMessage` | `messages.application` |  | 56 |
| `InstrumentStatusUpdateMessage` | `messages.application` |  | 9 |
| `RetransmitRejectMessage` | `messages.application` |  | 49 |
| `RetransmitRequestMessage` | `messages.application` |  | 9 |
| `SnapshotHeaderMessage` | `messages.application` |  | 24 |
| `SnapshotTrailerMessage` | `messages.application` |  | 24 |
| `TradeMessage` | `messages.application` |  | 44 |
| `TradeSummaryMessage` | `messages.application` |  | 56 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Block Trade Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-coinbase-deribit-marketdataapi-sbe-v1-0:build
```

