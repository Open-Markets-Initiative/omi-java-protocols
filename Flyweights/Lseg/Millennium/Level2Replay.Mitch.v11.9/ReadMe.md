# London Stock Exchange Mitch v11.9

Generated Java Flyweights parser for Lseg Mitch v11.9.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Millennium Exchange](..).

## Usage

Gradle project `:flyweights-lseg-millennium-level2replay-mitch-v11-9` builds package `omi.flyweights.lseg.millennium.level2replay.mitch.v11_9`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddAttributedOrderMessage` | `messages.application` |  | 43 |
| `AddOrderMessage` | `messages.application` |  | 42 |
| `AuctionInfoMessage` | `messages.application` |  | 28 |
| `AuctionTradeMessage` | `messages.application` |  | 32 |
| `LoginRequestMessage` | `messages.application` |  | 16 |
| `LoginResponseMessage` | `messages.application` |  | 1 |
| `OrderBookClearMessage` | `messages.application` |  | 11 |
| `OrderDeletedMessage` | `messages.application` |  | 17 |
| `OrderExecutedMessage` | `messages.application` |  | 24 |
| `OrderExecutedWithPriceSizeMessage` | `messages.application` |  | 37 |
| `OrderModifiedMessage` | `messages.application` |  | 25 |
| `ReplayRequestMessage` | `messages.application` |  | 7 |
| `ReplayResponseMessage` | `messages.application` |  | 8 |
| `StatisticsMessage` | `messages.application` |  | 21 |
| `SymbolDirectoryMessage` | `messages.application` |  | 63 |
| `SymbolStatusMessage` | `messages.application` |  | 26 |
| `SystemEventMessage` | `messages.application` |  | 5 |
| `TimeMessage` | `messages.application` |  | 4 |
| `TopOfBookMessage` | `messages.application` |  | 32 |
| `TradeMessage` | `messages.application` |  | 33 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-lseg-millennium-level2replay-mitch-v11-9:build
```

