# Miami International Holdings Administrative Information Subscriber Mach v2.6.b

Generated Java Flyweights parser for Miax Administrative Information Subscriber Mach v2.6.b.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Options](..).

## Usage

Gradle project `:flyweights-miax-miaxoptions-ais-mach-v2-6-b` builds package `omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ComplexLiquiditySeekingEventNotificationMessage` | `messages.application` | `'l'` | 42 |
| `ComplexStrategyDefinitionUpdateMessage` | `messages.application` | `'C'` | 33+ |
| `EndOfRefreshNotificationMessage` | `messages.application` | `'E'` | 1 |
| `RefreshRequestMessage` | `messages.application` | `'R'` | 1 |
| `SimpleLiquiditySeekingEventNotificationMessage` | `messages.application` | `'L'` | 46 |
| `SystemStateMessage` | `messages.application` | `'S'` | 17 |
| `SystemTimeMessage` | `messages.application` | `'1'` | 4 |
| `TheoreticalSettlementPriceNotificationMessage` | `messages.application` | `'N'` | 32 |
| `UnderlyingTradingStatusNotificationMessage` | `messages.application` | `'H'` | 25 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Refresh Response Message: its layout is not one the Classes target can lay out either
- Simple Series Update Message: 'Expiration Date' is a TextClock field, which Flyweights does not read yet
- Theoretical Settlement Reference Price Notification Message: 'Expiration Date' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-miaxoptions-ais-mach-v2-6-b:build
```

