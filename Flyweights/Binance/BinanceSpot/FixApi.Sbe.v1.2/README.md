# Binance Fix Api Sbe v1.2

Generated Java Flyweights parser for Binance Fix Api Sbe v1.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Binance Spot](..).

## Usage

Gradle project `:flyweights-binance-binancespot-fixapi-sbe-v1-2` builds package `omi.flyweights.binance.binancespot.fixapi.sbe.v1_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ExecutionReportAckMessage` | `messages.application` |  | 35+ |
| `HeartbeatMessage` | `messages.application` |  | 1+ |
| `InstrumentListRequestMessage` | `messages.application` |  | 3+ |
| `LimitQueryMessage` | `messages.application` |  | 1+ |
| `LimitResponseMessage` | `messages.application` |  | 3+ |
| `LogonAckMessage` | `messages.application` |  | 7+ |
| `LogonMessage` | `messages.application` |  | 20+ |
| `LogoutMessage` | `messages.application` |  | 2+ |
| `MarketDataIncrementalBookTickerMessage` | `messages.application` |  | 15+ |
| `MarketDataIncrementalDepthMessage` | `messages.application` |  | 25+ |
| `MarketDataRequestRejectMessage` | `messages.application` |  | 8+ |
| `MarketDataSnapshotMessage` | `messages.application` |  | 17+ |
| `NewOrderSingleMessage` | `messages.application` |  | 86+ |
| `NewsMessage` | `messages.application` |  | 2+ |
| `OrderAmendKeepPriorityRequestMessage` | `messages.application` |  | 20+ |
| `OrderAmendRejectMessage` | `messages.application` |  | 26+ |
| `OrderCancelRejectMessage` | `messages.application` |  | 28+ |
| `OrderCancelRequestAndNewOrderSingleMessage` | `messages.application` |  | 98+ |
| `OrderCancelRequestMessage` | `messages.application` |  | 21+ |
| `OrderMassCancelReportMessage` | `messages.application` |  | 19+ |
| `OrderMassCancelRequestMessage` | `messages.application` |  | 3+ |
| `RejectMessage` | `messages.application` |  | 16+ |
| `TestRequestMessage` | `messages.application` |  | 1+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Execution Report Message: its layout is not one the Classes target can lay out either
- Instrument List Message: its layout is not one the Classes target can lay out either
- List Status Message: its layout is not one the Classes target can lay out either
- Market Data Incremental Trade Message: 'Trade Md Entries Group' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Market Data Request Message: its layout is not one the Classes target can lay out either
- New Order List Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-binance-binancespot-fixapi-sbe-v1-2:build
```

