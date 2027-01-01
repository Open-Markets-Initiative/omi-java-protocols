# Chicago Board Options Exchange Multicast Depth Of Book Spin v2.41.66

Generated Java Flyweights parser for Cboe Multicast Depth Of Book Spin v2.41.66.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Edgx Options](..).

## Usage

Gradle project `:flyweights-cboe-edgxoptions-multicastdepthofbook-spin-v2-41-66` builds package `omi.flyweights.cboe.edgxoptions.multicastdepthofbook.spin.v2_41_66`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderExpandedMessage` | `messages.application` |  | 48 |
| `AddOrderLongMessage` | `messages.application` |  | 32 |
| `AddOrderShortMessage` | `messages.application` |  | 24 |
| `AuctionCancelMessage` | `messages.application` |  | 12 |
| `AuctionNotificationMessage` | `messages.application` |  | 45 |
| `AuctionSummaryMessage` | `messages.application` |  | 25 |
| `AuctionTradeMessage` | `messages.application` |  | 32 |
| `ConstituentSymbolMappingMessage` | `messages.application` |  | 56 |
| `DeleteOrderMessage` | `messages.application` |  | 12 |
| `EndOfSessionMessage` | `messages.application` |  | 4 |
| `InstrumentDefinitionRequestMessage` | `messages.application` |  | 4 |
| `InstrumentDefinitionResponseMessage` | `messages.application` |  | 9 |
| `LoginMessage` | `messages.application` |  | 20 |
| `LoginResponseMessage` | `messages.application` |  | 1 |
| `ModifyOrderLongMessage` | `messages.application` |  | 25 |
| `ModifyOrderShortMessage` | `messages.application` |  | 17 |
| `OptionsAuctionUpdateMessage` | `messages.application` |  | 62 |
| `OrderExecutedAtPriceSizeMessage` | `messages.application` |  | 37 |
| `OrderExecutedMessage` | `messages.application` |  | 25 |
| `ReduceSizeLongMessage` | `messages.application` |  | 16 |
| `ReduceSizeShortMessage` | `messages.application` |  | 14 |
| `SoqStrikeRangeUpdateMessage` | `messages.application` |  | 40 |
| `SpinFinishedMessage` | `messages.application` |  | 4 |
| `SpinImageAvailableMessage` | `messages.application` |  | 4 |
| `SpinRequestMessage` | `messages.application` |  | 4 |
| `SpinResponseMessage` | `messages.application` |  | 9 |
| `SymbolMappingMessage` | `messages.application` |  | 36 |
| `TimeMessage` | `messages.application` |  | 4 |
| `TradeBreakMessage` | `messages.application` |  | 12 |
| `TradeExpandedMessage` | `messages.application` |  | 42 |
| `TradeLongMessage` | `messages.application` |  | 40 |
| `TradeShortMessage` | `messages.application` |  | 32 |
| `TradingStatusMessage` | `messages.application` |  | 16 |
| `TransactionBeginMessage` | `messages.application` |  | 4 |
| `TransactionEndMessage` | `messages.application` |  | 4 |
| `UnitClearMessage` | `messages.application` |  | 4 |
| `WidthUpdateMessage` | `messages.application` |  | 17 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-edgxoptions-multicastdepthofbook-spin-v2-41-66:build
```

