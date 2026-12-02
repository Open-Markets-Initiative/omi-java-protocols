# Miami International Holdings Top Of Market Mach v1.0.b

Generated Java Flyweights parser for Miax Top Of Market Mach v1.0.b.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Pearl Options](..).

## Usage

Gradle project `:flyweights-miax-pearloptions-topofmarket-mach-v1-0-b` builds package `omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CompactDoubleSidedTopOfMarketMessage` | `messages.application` | `'d'` | 22 |
| `CompactTopOfMarketBestOfferMessage` | `messages.application` | `'O'` | 15 |
| `CompactTopOfMarketBidMessage` | `messages.application` | `'B'` | 15 |
| `LastSaleMessage` | `messages.application` | `'T'` | 27 |
| `SystemStateMessage` | `messages.application` | `'S'` | 17 |
| `SystemTimeMessage` | `messages.application` | `'1'` | 4 |
| `TradeCancelMessage` | `messages.application` | `'X'` | 22 |
| `UnderlyingTradingStatusNotification` | `messages.application` | `'H'` | 25 |
| `WideDoubleSidedTopOfMarketMessage` | `messages.application` | `'D'` | 34 |
| `WideTopOfMarketBestBidMessage` | `messages.application` | `'W'` | 21 |
| `WideTopOfMarketBestOfferMessage` | `messages.application` | `'A'` | 21 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Series Update Message: 'Expiration Date' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-pearloptions-topofmarket-mach-v1-0-b:build
```

