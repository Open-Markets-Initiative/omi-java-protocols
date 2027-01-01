# Brasil, Bolsa, Balcão Binary Unified Market Data Feed Sbe v1.8

Generated Java Flyweights parser for B3 Binary Unified Market Data Feed Sbe v1.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [B3 Derivatives](..).

## Usage

Gradle project `:flyweights-b3-b3derivatives-binaryumdf-sbe-v1-8` builds package `omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionImbalanceMessage` | `messages.application` |  | 32 |
| `ChannelResetMessage` | `messages.application` |  | 12 |
| `ClosingPriceMessage` | `messages.application` |  | 36 |
| `DeleteOrderMboMessage` | `messages.application` |  | 44 |
| `DeprecatedPriceBandMessage` | `messages.application` |  | 48 |
| `DeprecatedSecurityDefinitionMessage` | `messages.application` |  | 240+ |
| `EmptyBookMessage` | `messages.application` |  | 20 |
| `ExecutionStatisticsMessage` | `messages.application` |  | 52 |
| `ExecutionSummaryMessage` | `messages.application` |  | 64 |
| `ForwardTradeMessage` | `messages.application` |  | 68 |
| `HighPriceMessage` | `messages.application` |  | 32 |
| `LastTradePriceMessage` | `messages.application` |  | 68 |
| `LowPriceMessage` | `messages.application` |  | 32 |
| `MassDeleteOrdersMboMessage` | `messages.application` |  | 28 |
| `NewsMessage` | `messages.application` |  | 42+ |
| `OpenInterestMessage` | `messages.application` |  | 32 |
| `OpeningPriceMessage` | `messages.application` |  | 44 |
| `OrderMboMessage` | `messages.application` |  | 64 |
| `PriceBandMessage` | `messages.application` |  | 48 |
| `QuantityBandMessage` | `messages.application` |  | 40 |
| `SecurityDefinitionMessage` | `messages.application` |  | 240+ |
| `SecurityGroupPhaseMessage` | `messages.application` |  | 32 |
| `SecurityStatusMessage` | `messages.application` |  | 36 |
| `SequenceMessage` | `messages.application` |  | 4 |
| `SettlementPriceMessage` | `messages.application` |  | 36 |
| `SnapshotFullRefreshHeaderMessage` | `messages.application` |  | 32 |
| `SnapshotFullRefreshOrdersMboMessage` | `messages.application` |  | 11+ |
| `TheoreticalOpeningPriceMessage` | `messages.application` |  | 40 |
| `TradeBustMessage` | `messages.application` |  | 48 |
| `TradeMessage` | `messages.application` |  | 56 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-b3-b3derivatives-binaryumdf-sbe-v1-8:build
```

