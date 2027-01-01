# European Energy Exchange Enhanced Order Book Interface Fbe v14.1

Generated Java Flyweights parser for Eex Enhanced Order Book Interface Fbe v14.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [EEX Derivatives](..).

## Usage

Gradle project `:flyweights-eex-eexderivatives-eobi-fbe-v14-1` builds package `omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddFlexibleInstrument` | `messages.application` |  | 88 |
| `AddScaledSimpleInstrument` | `messages.application` |  | 72 |
| `AuctionBbo` | `messages.application` |  | 56 |
| `AuctionClearingPrice` | `messages.application` |  | 48 |
| `CrossRequest` | `messages.application` |  | 40 |
| `ExecutionSummary` | `messages.application` |  | 96 |
| `FullOrderExecution` | `messages.application` |  | 48 |
| `Heartbeat` | `messages.application` |  | 8 |
| `InstrumentStateChange` | `messages.application` |  | 48 |
| `OrderAdd` | `messages.application` |  | 48 |
| `OrderDelete` | `messages.application` |  | 56 |
| `OrderMassDelete` | `messages.application` |  | 16 |
| `OrderModify` | `messages.application` |  | 80 |
| `OrderModifySamePrio` | `messages.application` |  | 64 |
| `PartialOrderExecution` | `messages.application` |  | 48 |
| `ProductStateChange` | `messages.application` |  | 16 |
| `ProductSummary` | `messages.application` |  | 16 |
| `QuoteRequest` | `messages.application` |  | 32 |
| `SnapshotOrder` | `messages.application` |  | 32 |
| `TesTradeReport` | `messages.application` |  | 72 |
| `TopOfBook` | `messages.application` |  | 56 |
| `TradeReport` | `messages.application` |  | 48 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Add Complex Instrument: 'Instrmt Leg Grp Comp' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Instrument Summary: 'Md Instrument Entry Grp Comp' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Mass Instrument State Change: 'Sec Mass Stat Grp Comp' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Trade Reversal: 'Md Trade Entry Grp Comp' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-eex-eexderivatives-eobi-fbe-v14-1:build
```

