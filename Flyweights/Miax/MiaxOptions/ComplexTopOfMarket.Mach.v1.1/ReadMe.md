# Miami International Holdings Complex Top Of Market Mach v1.1

Generated Java Flyweights parser for Miax Complex Top Of Market Mach v1.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Options](..).

## Usage

Gradle project `:flyweights-miax-miaxoptions-complextopofmarket-mach-v1-1` builds package `omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CompactComplexTopOfMarketBidMessage` | `messages.application` | `'b'` | 15 |
| `CompactComplexTopOfMarketOfferMessage` | `messages.application` | `'o'` | 15 |
| `ComplexStrategyDefinitionMessage` | `messages.application` | `'C'` | 33+ |
| `StrategyTradeMessage` | `messages.application` | `'t'` | 41 |
| `SystemStateMessage` | `messages.application` | `'S'` | 17 |
| `SystemTimeMessage` | `messages.application` | `'1'` | 4 |
| `UnderlyingTradingStatusMessage` | `messages.application` | `'H'` | 25 |
| `WideComplexTopOfMarketBidMessage` | `messages.application` | `'e'` | 25 |
| `WideComplexTopOfMarketOfferMessage` | `messages.application` | `'f'` | 25 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Compact Complex Double Sided Top Of Market Message: 'Compact Bid' is not a field of fixed width and position, which is all Flyweights reads yet
- Series Update: 'Expiration Date' is a TextClock field, which Flyweights does not read yet
- Wide Complex Double Sided Top Of Market Message: 'Wide Bid' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-miaxoptions-complextopofmarket-mach-v1-1:build
```

