# Tradelogiq Markets Inc. Omega Multicast Level 1 Itch v1.01

Generated Java Flyweights parser for Tradelogiq Omega Multicast Level 1 Itch v1.01.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Omega ATS](..).

## Usage

Gradle project `:flyweights-tradelogiq-omegaats-multicastlevel1-itch-v1-01` builds package `omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `QuoteMessage` | `messages.application` | `'W'` | 43 |
| `RequestPacket` | `messages.session` |  | 20 |
| `StockDirectoryMessage` | `messages.application` | `'R'` | 39 |
| `StockStatusMessage` | `messages.application` | `'H'` | 23 |
| `SystemEventMessage` | `messages.application` | `'S'` | 11 |
| `TradeBustMessage` | `messages.application` | `'N'` | 23 |
| `TradeCorrectionMessage` | `messages.application` | `'M'` | 47 |
| `TradeReportMessage` | `messages.application` | `'T'` | 43 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Extended Stock Directory Message: 'Expiry Date' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tradelogiq-omegaats-multicastlevel1-itch-v1-01:build
```

