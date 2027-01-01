# Miami International Holdings Complex Top of Market Mach v1.0.b

Generated Java Flyweights parser for Miax Complex Top of Market Mach v1.0.b.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Sapphire Options](..).

## Usage

Gradle project `:flyweights-miax-sapphireoptions-complextopofmarket-mach-v1-0-b` builds package `omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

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
| `GoodbyePacket` | `messages.session` | `'G'` | 1+ |
| `LoginRequest` | `messages.session` | `'L'` | 35 |
| `LoginResponse` | `messages.session` | `'R'` | 10 |
| `LogoutRequest` | `messages.session` | `'X'` | 1+ |
| `RefreshRequestMessage` | `messages.application` |  | 1 |
| `RetransmissionRequest` | `messages.session` | `'A'` | 16 |
| `SimpleSeriesUpdateMessage` | `messages.application` | `'P'` | 72 |
| `StrategyLastSaleMessage` | `messages.application` | `'t'` | 41 |
| `SystemStateMessage` | `messages.application` | `'S'` | 17 |
| `SystemTimeMessage` | `messages.application` | `'1'` | 4 |
| `TestPacket` | `messages.session` | `'T'` | 0+ |
| `UnderlyingTradingStatusNotificationMessage` | `messages.application` | `'H'` | 25 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Refresh Response Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-sapphireoptions-complextopofmarket-mach-v1-0-b:build
```

