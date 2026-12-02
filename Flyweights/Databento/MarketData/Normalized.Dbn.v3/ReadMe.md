# Databento Normalized Dbn v3

Generated Java Flyweights parser for Databento Normalized Dbn v3.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Databento Market Data](..).

## Usage

Gradle project `:flyweights-databento-marketdata-normalized-dbn-v3` builds package `omi.flyweights.databento.marketdata.normalized.dbn.v3`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ErrorMsg` | `messages.application` | `'\u0015'` | 304 |
| `ImbalanceMsg` | `messages.application` | `'\u0014'` | 96 |
| `InstrumentDefMsg` | `messages.application` | `'\u0013'` | 504 |
| `MboMsg` | `messages.application` | `'\u00A0'` | 40 |
| `OhlcvMsg` | `messages.application` | `'\u0011'` | 40 |
| `StatMsg` | `messages.application` | `'\u0018'` | 64 |
| `StatusMsg` | `messages.application` | `'\u0012'` | 24 |
| `SymbolMappingMsg` | `messages.application` | `'\u0016'` | 160 |
| `SystemMsg` | `messages.application` | `'\u0017'` | 304 |
| `TradeMsg` | `messages.application` | `'\u0000'` | 32 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Bbo Msg: 'Bid Ask Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Cbbo Msg: 'Consolidated Bid Ask Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Cmbp 1 Msg: 'Consolidated Bid Ask Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Mbp 1 Msg: 'Bid Ask Pair' is not a field of fixed width and position, which is all Flyweights reads yet
- Mbp 10 Msg: 'Bid Ask Pair' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-databento-marketdata-normalized-dbn-v3:build
```

