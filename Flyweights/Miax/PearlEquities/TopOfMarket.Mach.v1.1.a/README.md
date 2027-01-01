# Miami International Holdings Top Of Market Mach v1.1.a

Generated Java Flyweights parser for Miax Top Of Market Mach v1.1.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Pearl Equities](..).

## Usage

Gradle project `:flyweights-miax-pearlequities-topofmarket-mach-v1-1-a` builds package `omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CompactTopOfMarketBestBidAndOfferMessage` | `messages.application` | `'\u0002'` | 16 |
| `LastSaleMessage` | `messages.application` | `'\n'` | 30 |
| `SecurityTradingStatusNotificationMessage` | `messages.application` | `'\u0004'` | 11 |
| `SymbolUpdateMessage` | `messages.application` | `'\u0001'` | 41 |
| `SystemStateMessage` | `messages.application` | `'S'` | 14 |
| `SystemTimeMessage` | `messages.application` | `'1'` | 4 |
| `TradeCancelMessage` | `messages.application` | `'\u000B'` | 29 |
| `WideTopOfMarketBestBidAndOfferMessage` | `messages.application` | `'\u0003'` | 16 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-pearlequities-topofmarket-mach-v1-1-a:build
```

