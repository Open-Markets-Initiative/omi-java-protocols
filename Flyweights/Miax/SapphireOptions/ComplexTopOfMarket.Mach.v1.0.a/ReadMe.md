# Miami International Holdings Complex Top of Market Mach v1.0.a

Generated Java Flyweights parser for Miax Complex Top of Market Mach v1.0.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Sapphire Options](..).

## Usage

Gradle project `:flyweights-miax-sapphireoptions-complextopofmarket-mach-v1-0-a` builds package `omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ComplexDoubleSidedTopOfMarketBestBidAndOfferCompactFormatMessage` | `messages.application` | `'m'` | 22 |
| `ComplexDoubleSidedTopOfMarketBestBidAndOfferWideFormatMessage` | `messages.application` | `'w'` | 42 |
| `ComplexStrategyDefinitionMessage` | `messages.application` | `'C'` | 33+ |
| `ComplexTopOfMarketBestBidOrOfferCompactFormatBidMessage` | `messages.application` | `'b'` | 15 |
| `ComplexTopOfMarketBestBidOrOfferCompactFormatOfferMessage` | `messages.application` | `'o'` | 15 |
| `ComplexTopOfMarketBestBidOrOfferWideFormatBidMessage` | `messages.application` | `'e'` | 25 |
| `ComplexTopOfMarketBestBidOrOfferWideFormatOfferMessage` | `messages.application` | `'f'` | 25 |
| `EndOfRefreshNotificationMessage` | `messages.application` | `'E'` | 1 |
| `RefreshRequestMessage` | `messages.application` | `'R'` | 1 |
| `StrategyLastSaleMessage` | `messages.application` | `'t'` | 41 |
| `SystemStateMessage` | `messages.application` | `'S'` | 17 |
| `SystemTimeMessage` | `messages.application` | `'1'` | 4 |
| `UnderlyingTradingStatusNotificationMessage` | `messages.application` | `'H'` | 25 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Refresh Response Message: its layout is not one the Classes target can lay out either
- Simple Series Update Message: 'Expiration Date' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-sapphireoptions-complextopofmarket-mach-v1-0-a:build
```

