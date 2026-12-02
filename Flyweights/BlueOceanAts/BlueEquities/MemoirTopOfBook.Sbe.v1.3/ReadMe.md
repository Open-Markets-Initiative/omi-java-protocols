# Blue Ocean Technologies Member Order Information Record Top Of Book Sbe v1.3

Generated Java Flyweights parser for BlueOceanAts Member Order Information Record Top Of Book Sbe v1.3.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Blue Equities](..).

## Usage

Gradle project `:flyweights-blueoceanats-blueequities-memoirtopofbook-sbe-v1-3` builds package `omi.flyweights.blueoceanats.blueequities.memoirtopofbook.sbe.v1_3`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BestBidMessage` | `messages.application` | `'\u000B'` | 22 |
| `BestBidOfferMessage` | `messages.application` | `'\n'` | 34 |
| `BestBidShortMessage` | `messages.application` | `'\r'` | 14 |
| `BestOfferMessage` | `messages.application` | `'\f'` | 22 |
| `BestOfferShortMessage` | `messages.application` | `'\u000E'` | 14 |
| `ClearBookMessage` | `messages.application` | `'\u000F'` | 10 |
| `InstrumentDirectoryMessage` | `messages.application` | `'\u0001'` | 35 |
| `RegShoRestrictionMessage` | `messages.application` | `'\u0002'` | 11 |
| `SecurityTradingStatusMessage` | `messages.application` | `'\u0003'` | 12 |
| `SnapshotCompleteMessage` | `messages.application` | `'\u0004'` | 16 |
| `TradingSessionStatusMessage` | `messages.application` | `'\u0005'` | 9 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-blueoceanats-blueequities-memoirtopofbook-sbe-v1-3:build
```

