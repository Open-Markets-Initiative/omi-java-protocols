# Miami International Holdings Top Of Market Mach v2.3.a

Generated Java Flyweights parser for Miax Top Of Market Mach v2.3.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Options](..).

## Usage

Gradle project `:flyweights-miax-miaxoptions-topofmarket-mach-v2-3-a` builds package `omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LastSaleMessage` | `messages.application` | `'T'` | 27 |
| `SimpleDoubleSidedTopOfMarketCompactMessage` | `messages.application` | `'d'` | 22 |
| `SimpleDoubleSidedTopOfMarketWideMessage` | `messages.application` | `'D'` | 34 |
| `SimpleTopOfMarketBidCompactMessage` | `messages.application` | `'B'` | 15 |
| `SimpleTopOfMarketBidWideMessage` | `messages.application` | `'W'` | 21 |
| `SimpleTopOfMarketOfferCompactMessage` | `messages.application` | `'O'` | 15 |
| `SimpleTopOfMarketOfferWideMessage` | `messages.application` | `'A'` | 21 |
| `SystemStateMessage` | `messages.application` | `'S'` | 17 |
| `SystemTimeMessage` | `messages.application` | `'1'` | 4 |
| `TradeCancelMessage` | `messages.application` | `'X'` | 22 |
| `UnderlyingTradingStatusNotificationMessage` | `messages.application` | `'H'` | 25 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Simple Series Update Message: 'Expiration Date' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-miaxoptions-topofmarket-mach-v2-3-a:build
```

