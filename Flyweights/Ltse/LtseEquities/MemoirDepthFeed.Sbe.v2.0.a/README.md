# Long-Term Stock Exchange Member Order Information Record Depth Feed Sbe v2.0.a

Generated Java Flyweights parser for Ltse Member Order Information Record Depth Feed Sbe v2.0.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Ltse Equities](..).

## Usage

Gradle project `:flyweights-ltse-ltseequities-memoirdepthfeed-sbe-v2-0-a` builds package `omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionStatusMessage` | `messages.application` | `'\u0013'` | 87 |
| `AuctionTradeMessage` | `messages.application` | `'\u0014'` | 47 |
| `BrokenAuctionTradeMessage` | `messages.application` | `'\u0015'` | 42 |
| `BrokenTradeMessage` | `messages.application` | `'\u000F'` | 30 |
| `ClearBookMessage` | `messages.application` | `'\u0012'` | 10 |
| `CorrectedAuctionTradeMessage` | `messages.application` | `'\u0016'` | 66 |
| `CorrectedTradeMessage` | `messages.application` | `'\u0010'` | 42 |
| `InstrumentDirectoryMessage` | `messages.application` | `'\u0001'` | 27 |
| `OrderAddedMessage` | `messages.application` | `'\n'` | 32 |
| `OrderDeletedMessage` | `messages.application` | `'\u000B'` | 18 |
| `OrderExecutedMessage` | `messages.application` | `'\r'` | 38 |
| `OrderReducedMessage` | `messages.application` | `'\f'` | 22 |
| `RegShoRestrictionMessage` | `messages.application` | `'\u0002'` | 11 |
| `SecurityTradingStatusMessage` | `messages.application` | `'\u0003'` | 13 |
| `SnapshotCompleteMessage` | `messages.application` | `'d'` | 16 |
| `TradeMessage` | `messages.application` | `'\u000E'` | 30 |
| `TradingSessionStatusMessage` | `messages.application` | `'\u0005'` | 9 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-ltse-ltseequities-memoirdepthfeed-sbe-v2-0-a:build
```

