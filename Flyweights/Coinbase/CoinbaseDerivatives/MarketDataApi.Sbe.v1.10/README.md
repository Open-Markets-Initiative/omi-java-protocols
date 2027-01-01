# Coinbase Market Data Api Sbe v1.10

Generated Java Flyweights parser for Coinbase Market Data Api Sbe v1.10.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Coinbase Derivatives](..).

## Usage

Gradle project `:flyweights-coinbase-coinbasederivatives-marketdataapi-sbe-v1-10` builds package `omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `EndOfCycleMessage` | `messages.application` |  | 4 |
| `EndOfSnapshotMessage` | `messages.application` |  | 216 |
| `FundingRateMessage` | `messages.application` |  | 71 |
| `ImpliedOrderUpdateMessage` | `messages.application` |  | 46 |
| `MarketStatMessage` | `messages.application` |  | 31 |
| `OpenInterestMessage` | `messages.application` |  | 26 |
| `OptionInstrumentDefinitionMessage` | `messages.application` |  | 167 |
| `OrderDeleteMessage` | `messages.application` |  | 30 |
| `OrderPutMessage` | `messages.application` |  | 42 |
| `OrderSnapshotMessage` | `messages.application` |  | 30 |
| `OutrightInstrumentDefinitionMessage` | `messages.application` |  | 182 |
| `RetransmitRejectMessage` | `messages.application` |  | 49 |
| `RetransmitRequestMessage` | `messages.application` |  | 9 |
| `SpreadInstrumentDefinitionMessage` | `messages.application` |  | 175 |
| `SpreadTradeAmendMessage` | `messages.application` |  | 94 |
| `StartOfOptionInstrumentSnapshotMessage` | `messages.application` |  | 142 |
| `StartOfOutrightInstrumentSnapshotMessage` | `messages.application` |  | 139 |
| `StartOfSpreadInstrumentSnapshotMessage` | `messages.application` |  | 132 |
| `TradeAmendMessage` | `messages.application` |  | 62 |
| `TradeBustMessage` | `messages.application` |  | 46 |
| `TradeMessage` | `messages.application` |  | 58 |
| `TradeSessionVolumeMessage` | `messages.application` |  | 34 |
| `TradeSummaryMessage` | `messages.application` |  | 58 |
| `TradingStatusUpdateMessage` | `messages.application` |  | 40 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-coinbase-coinbasederivatives-marketdataapi-sbe-v1-10:build
```

