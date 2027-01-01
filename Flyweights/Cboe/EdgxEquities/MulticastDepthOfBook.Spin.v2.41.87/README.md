# Chicago Board Options Exchange Multicast Depth Of Book Spin v2.41.87

Generated Java Flyweights parser for Cboe Multicast Depth Of Book Spin v2.41.87.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Edgx Equities](..).

## Usage

Gradle project `:flyweights-cboe-edgxequities-multicastdepthofbook-spin-v2-41-87` builds package `omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_87`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderExpandedMessage` | `messages.application` |  | 39 |
| `AddOrderLongMessage` | `messages.application` |  | 32 |
| `AddOrderShortMessage` | `messages.application` |  | 24 |
| `AuctionSummaryMessage` | `messages.application` |  | 25 |
| `AuctionUpdateMessage` | `messages.application` |  | 45 |
| `DeleteOrderMessage` | `messages.application` |  | 12 |
| `EndOfSessionMessage` | `messages.application` |  | 4 |
| `InstrumentDefinitionRequestMessage` | `messages.application` |  | 4 |
| `InstrumentDefinitionResponseMessage` | `messages.application` |  | 9 |
| `LoginMessage` | `messages.application` |  | 20 |
| `LoginResponseMessage` | `messages.application` |  | 1 |
| `ModifyOrderLongMessage` | `messages.application` |  | 25 |
| `ModifyOrderShortMessage` | `messages.application` |  | 17 |
| `OrderExecutedAtPriceSizeMessage` | `messages.application` |  | 36 |
| `OrderExecutedMessage` | `messages.application` |  | 24 |
| `ReduceSizeLongMessage` | `messages.application` |  | 16 |
| `ReduceSizeShortMessage` | `messages.application` |  | 14 |
| `RetailPriceImprovementMessage` | `messages.application` |  | 13 |
| `SpinFinishedMessage` | `messages.application` |  | 4 |
| `SpinImageAvailableMessage` | `messages.application` |  | 4 |
| `SpinRequestMessage` | `messages.application` |  | 4 |
| `SpinResponseMessage` | `messages.application` |  | 9 |
| `TimeMessage` | `messages.application` |  | 8 |
| `TimeReferenceMessage` | `messages.application` |  | 16 |
| `TradeBreakMessage` | `messages.application` |  | 12 |
| `TradeExpandedMessage` | `messages.application` |  | 41 |
| `TradeLongMessage` | `messages.application` |  | 39 |
| `TradeShortMessage` | `messages.application` |  | 31 |
| `TradingStatusMessage` | `messages.application` |  | 16 |
| `UnitClearMessage` | `messages.application` |  | 4 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-edgxequities-multicastdepthofbook-spin-v2-41-87:build
```

