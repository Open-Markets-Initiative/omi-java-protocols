# Miami International Holdings Top of Market Mach v2.0.a

Generated Java Flyweights parser for Miax Top of Market Mach v2.0.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Sapphire Options](..).

## Usage

Gradle project `:flyweights-miax-sapphireoptions-topofmarket-mach-v2-0-a` builds package `omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `EndOfRefreshNotificationMessage` | `messages.application` | `'E'` | 1 |
| `LastSaleMessage` | `messages.application` | `'T'` | 27 |
| `RefreshRequestMessage` | `messages.application` | `'R'` | 1 |
| `SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage` | `messages.application` | `'d'` | 22 |
| `SimpleDoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage` | `messages.application` | `'D'` | 34 |
| `SimpleTopOfMarketBestBidOrOfferCompactFormatBidMessage` | `messages.application` | `'B'` | 15 |
| `SimpleTopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage` | `messages.application` | `'h'` | 15 |
| `SimpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage` | `messages.application` | `'O'` | 15 |
| `SimpleTopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage` | `messages.application` | `'i'` | 15 |
| `SimpleTopOfMarketBestBidOrOfferWideFormatBidMessage` | `messages.application` | `'W'` | 21 |
| `SimpleTopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage` | `messages.application` | `'j'` | 21 |
| `SimpleTopOfMarketBestBidOrOfferWideFormatOfferMessage` | `messages.application` | `'A'` | 21 |
| `SimpleTopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage` | `messages.application` | `'k'` | 21 |
| `SystemStateMessage` | `messages.application` | `'S'` | 17 |
| `SystemTimeMessage` | `messages.application` | `'1'` | 4 |
| `TradeCancelMessage` | `messages.application` | `'X'` | 22 |
| `UnderlyingTradingStatusNotificationMessage` | `messages.application` | `'H'` | 25 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Refresh Response Message: its layout is not one the Classes target can lay out either
- Series Update Message: 'Expiration Date' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-sapphireoptions-topofmarket-mach-v2-0-a:build
```

