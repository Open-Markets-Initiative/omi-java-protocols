# Eurex Exchange Enhanced Order Book Interface Fbe v13.0

Generated Java Flyweights parser for Eurex Enhanced Order Book Interface Fbe v13.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [T7](..).

## Usage

Gradle project `:flyweights-eurex-t7-eobi-fbe-v13-0` builds package `omi.flyweights.eurex.t7.eobi.fbe.v13_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddFlexibleInstrument` | `messages.application` |  | 88 |
| `AuctionBbo` | `messages.application` |  | 56 |
| `AuctionClearingPrice` | `messages.application` |  | 48 |
| `CrossRequest` | `messages.application` |  | 40 |
| `FullOrderExecution` | `messages.application` |  | 48 |
| `Heartbeat` | `messages.application` |  | 8 |
| `InstrumentStateChange` | `messages.application` |  | 48 |
| `OrderMassDelete` | `messages.application` |  | 16 |
| `PartialOrderExecution` | `messages.application` |  | 48 |
| `ProductStateChange` | `messages.application` |  | 16 |
| `ProductSummary` | `messages.application` |  | 16 |
| `QuoteRequest` | `messages.application` |  | 32 |
| `TesTradeReport` | `messages.application` |  | 72 |
| `TopOfBook` | `messages.application` |  | 56 |
| `TradeReport` | `messages.application` |  | 48 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Add Complex Instrument: 'Instrmt Leg Grp Comp' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Add Scaled Simple Instrument: 'Related Instrument Grp Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Summary: 'Remaining Order Details Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Summary: 'Md Instrument Entry Grp Comp' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Mass Instrument State Change: 'Sec Mass Stat Grp Comp' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Order Add: 'Order Details Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Delete: 'Order Details Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Modify: 'Order Details Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Modify Same Prio: 'Order Details Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Snapshot Order: 'Order Details Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Reversal: 'Md Trade Entry Grp Comp' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-eurex-t7-eobi-fbe-v13-0:build
```

