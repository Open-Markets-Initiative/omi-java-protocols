# Long-Term Stock Exchange Member Order Information Record Top Of Book Sbe v2.0.a

Generated Java Flyweights parser for Ltse Member Order Information Record Top Of Book Sbe v2.0.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Ltse Equities](..).

## Usage

Gradle project `:flyweights-ltse-ltseequities-memoirtopofbook-sbe-v2-0-a` builds package `omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionTradeMessage` | `messages.application` | `'\u0010'` | 47 |
| `BestBidMessage` | `messages.application` | `'\u000B'` | 23 |
| `BestBidOfferMessage` | `messages.application` | `'\n'` | 36 |
| `BestBidShortMessage` | `messages.application` | `'\r'` | 15 |
| `BestOfferMessage` | `messages.application` | `'\f'` | 23 |
| `BestOfferShortMessage` | `messages.application` | `'\u000E'` | 15 |
| `BrokenAuctionTradeMessage` | `messages.application` | `'\u0011'` | 42 |
| `ClearBookMessage` | `messages.application` | `'\u000F'` | 10 |
| `CorrectedAuctionTradeMessage` | `messages.application` | `'\u0012'` | 66 |
| `InstrumentDirectoryMessage` | `messages.application` | `'\u0001'` | 27 |
| `RegShoRestrictionMessage` | `messages.application` | `'\u0002'` | 11 |
| `SecurityTradingStatusMessage` | `messages.application` | `'\u0003'` | 13 |
| `SnapshotCompleteMessage` | `messages.application` | `'\u0004'` | 16 |
| `TradingSessionStatusMessage` | `messages.application` | `'\u0005'` | 9 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-ltse-ltseequities-memoirtopofbook-sbe-v2-0-a:build
```

