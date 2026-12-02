# Miami International Holdings Top Of Market Mach v1.0.b

Generated Java Flyweights parser for Miax Top Of Market Mach v1.0.b.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Futures Onyx](..).

## Usage

Gradle project `:flyweights-miax-onyxfutures-topofmarket-mach-v1-0-b` builds package `omi.flyweights.miax.onyxfutures.topofmarket.mach.v1_0_b`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BestBidAndOfferMessage` | `messages.application` | `'\u000F'` | 36 |
| `ComplexInstrumentDefinitionMessage` | `messages.application` | `'\u0002'` | 84+ |
| `InstrumentTradingStatusNotificationMessage` | `messages.application` | `'\u0004'` | 14 |
| `LastSaleMessage` | `messages.application` | `'\u0010'` | 32 |
| `SimpleInstrumentDefinitionMessage` | `messages.application` | `'\u0001'` | 119 |
| `SystemStateMessage` | `messages.application` | `'\u0003'` | 18 |
| `TradeCancelMessage` | `messages.application` | `'\u000E'` | 35 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-onyxfutures-topofmarket-mach-v1-0-b:build
```

