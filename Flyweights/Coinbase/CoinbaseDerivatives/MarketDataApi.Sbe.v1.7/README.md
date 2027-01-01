# Coinbase Market Data Api Sbe v1.7

Generated Java Flyweights parser for Coinbase Market Data Api Sbe v1.7.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Coinbase Derivatives](..).

## Usage

Gradle project `:flyweights-coinbase-coinbasederivatives-marketdataapi-sbe-v1-7` builds package `omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_7`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `EndOfCycleMessage` | `messages.application` |  | 4 |
| `EndOfSnapshotMessage` | `messages.application` |  | 160 |
| `ImpliedOrderUpdateMessage` | `messages.application` |  | 46 |
| `MarketStatMessage` | `messages.application` |  | 31 |
| `OpenInterestMessage` | `messages.application` |  | 26 |
| `OptionInstrumentDefinitionMessage` | `messages.application` |  | 167 |
| `OrderDeleteMessage` | `messages.application` |  | 30 |
| `OrderPutMessage` | `messages.application` |  | 42 |
| `OrderSnapshotMessage` | `messages.application` |  | 30 |
| `OutrightInstrumentDefinitionMessage` | `messages.application` |  | 174 |
| `RetransmitRejectMessage` | `messages.application` |  | 49 |
| `RetransmitRequestMessage` | `messages.application` |  | 9 |
| `SpreadInstrumentDefinitionMessage` | `messages.application` |  | 175 |
| `SpreadTradeAmendMessage` | `messages.application` |  | 94 |
| `StartOfOptionInstrumentSnapshotMessage` | `messages.application` |  | 141 |
| `StartOfOutrightInstrumentSnapshotMessage` | `messages.application` |  | 130 |
| `StartOfSpreadInstrumentSnapshotMessage` | `messages.application` |  | 131 |
| `TradeAmendMessage` | `messages.application` |  | 62 |
| `TradeBustMessage` | `messages.application` |  | 46 |
| `TradeMessage` | `messages.application` |  | 58 |
| `TradeSessionVolumeMessage` | `messages.application` |  | 34 |
| `TradeSummaryMessage` | `messages.application` |  | 58 |
| `TradingStatusUpdateMessage` | `messages.application` |  | 39 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-coinbase-coinbasederivatives-marketdataapi-sbe-v1-7:build
```

