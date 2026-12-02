# Coinbase Market Data Api Sbe v0.1

Generated Java Flyweights parser for Coinbase Market Data Api Sbe v0.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Deribit](..).

## Usage

Gradle project `:flyweights-coinbase-deribit-marketdataapi-sbe-v0-1` builds package `omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AskDeleteMessage` | `messages.application` |  | 16 |
| `AskPutMessage` | `messages.application` |  | 32 |
| `AskQtyReducedMessage` | `messages.application` |  | 24 |
| `BidDeleteMessage` | `messages.application` |  | 16 |
| `BidPutMessage` | `messages.application` |  | 32 |
| `BidQtyReducedMessage` | `messages.application` |  | 24 |
| `EndOfCycleMessage` | `messages.application` |  | 4 |
| `InstrumentInfoMessage` | `messages.application` |  | 40 |
| `RetransmitRejectMessage` | `messages.application` |  | 49 |
| `RetransmitRequestMessage` | `messages.application` |  | 9 |
| `SnapshotHeaderMessage` | `messages.application` |  | 24 |
| `SnapshotTrailerMessage` | `messages.application` |  | 24 |
| `TradeMessage` | `messages.application` |  | 44 |
| `TradingStatusUpdateMessage` | `messages.application` |  | 9 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Block Trade Message: 'Implied Volatility' is a Float field, which Flyweights does not read yet
- Instrument Message: 'Logical Expiry' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Ref Message: 'Current Funding' is a Float field, which Flyweights does not read yet
- Trade Summary Message: 'Implied Volatility' is a Float field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-coinbase-deribit-marketdataapi-sbe-v0-1:build
```

