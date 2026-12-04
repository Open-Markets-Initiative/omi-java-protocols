# Databento Normalized Dbn v2

Generated Java Flyweights parser for Databento Normalized Dbn v2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Databento Market Data](..).

## Usage

Gradle project `:flyweights-databento-marketdata-normalized-dbn-v2` builds package `omi.flyweights.databento.marketdata.normalized.dbn.v2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BboMsg` | `messages.application` | `'\u00C3'` | 64 |
| `CbboMsg` | `messages.application` | `'\u00C0'` | 64 |
| `Cmbp1Msg` | `messages.application` | `'\u00B1'` | 64 |
| `ErrorMsg` | `messages.application` | `'\u0015'` | 304 |
| `ImbalanceMsg` | `messages.application` | `'\u0014'` | 96 |
| `InstrumentDefMsg` | `messages.application` | `'\u0013'` | 384 |
| `MboMsg` | `messages.application` | `'\u00A0'` | 40 |
| `Mbp1Msg` | `messages.application` | `'\u0001'` | 64 |
| `OhlcvMsg` | `messages.application` | `'\u0011'` | 40 |
| `StatMsg` | `messages.application` | `'\u0018'` | 48 |
| `StatusMsg` | `messages.application` | `'\u0012'` | 24 |
| `SymbolMappingMsg` | `messages.application` | `'\u0016'` | 160 |
| `SystemMsg` | `messages.application` | `'\u0017'` | 304 |
| `TradeMsg` | `messages.application` | `'\u0000'` | 32 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Mbp 10 Msg: 'Bid Ask Pair' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-databento-marketdata-normalized-dbn-v2:build
```

