# Hong Kong Exchanges and Clearing Orion Market Data Derivatives Combined Retransmission Omd v1.47

Generated Java Flyweights parser for Hkex Orion Market Data Derivatives Combined Retransmission Omd v1.47.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Hkex Derivatives Market](..).

## Usage

Gradle project `:flyweights-hkex-hkexderivatives-combinedretrans-omd-v1-47` builds package `omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` |  | 28 |
| `AggregateOrderBookUpdateMessage` | `messages.application` |  | 8+ |
| `CalculatedOpeningPriceMessage` | `messages.application` |  | 20 |
| `ClassDefinitionMessage` | `messages.application` |  | 114 |
| `CombinationDefinitionMessage` | `messages.application` |  | 16 |
| `CommodityDefinitionMessage` | `messages.application` |  | 90 |
| `CommodityStatusMessage` | `messages.application` |  | 4 |
| `DeleteOrderMessage` | `messages.application` |  | 14 |
| `DisasterRecoverySignalMessage` | `messages.application` |  | 4 |
| `ImpliedVolatilityMessage` | `messages.application` |  | 8 |
| `Logon` | `messages.application` |  | 12 |
| `LogonResponse` | `messages.application` |  | 4 |
| `MarketStatusMessage` | `messages.application` |  | 48 |
| `ModifyOrderMessage` | `messages.application` |  | 28 |
| `OpenInterestMessage` | `messages.application` |  | 36 |
| `OrderbookClearMessage` | `messages.application` |  | 4 |
| `QuoteRequest` | `messages.application` |  | 12 |
| `RefreshComplete` | `messages.application` |  | 4 |
| `RetransmissionRequest` | `messages.application` |  | 12 |
| `RetransmissionResponse` | `messages.application` |  | 12 |
| `SequenceReset` | `messages.application` |  | 4 |
| `SeriesDefinitionBaseMessage` | `messages.application` |  | 56 |
| `SeriesDefinitionExtendedMessage` | `messages.application` |  | 100 |
| `SeriesStatisticsMessage` | `messages.application` |  | 44 |
| `SeriesStatusMessage` | `messages.application` |  | 8 |
| `TradeAmendmentMessage` | `messages.application` |  | 36 |
| `TradeMessage` | `messages.application` |  | 52 |
| `TradeStatisticsMessage` | `messages.application` |  | 56 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Market Alert Message: 'Content' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-hkex-hkexderivatives-combinedretrans-omd-v1-47:build
```

