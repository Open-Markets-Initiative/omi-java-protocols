# Nairobi Securities Exchange Nairobi Equities Snapshot Mitch v1.22

Generated Java Flyweights parser for NseKenya Nairobi Equities Snapshot Mitch v1.22.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nairobi Securities Exchange Equities](..).

## Usage

Gradle project `:flyweights-nsekenya-nairobiequities-snapshot-mitch-v1-22` builds package `omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddAttributedOrderMessage` | `messages.application` |  | 41 |
| `AddOrderMessage` | `messages.application` |  | 41 |
| `AuctionInfoMessage` | `messages.application` |  | 30 |
| `AuctionTradeMessage` | `messages.application` |  | 57 |
| `ConsolidatedStatisticsMessage` | `messages.application` |  | 57 |
| `DeletePricePointMessage` | `messages.application` |  | 20 |
| `ExtendedStatisticsMessage` | `messages.application` |  | 93 |
| `IndexMessage` | `messages.application` |  | 25 |
| `LoginRequestMessage` | `messages.application` |  | 16 |
| `LoginResponseMessage` | `messages.application` |  | 1 |
| `NewsMessage` | `messages.application` |  | 1063 |
| `OrderBookClearMessage` | `messages.application` |  | 18 |
| `OrderDeletedMessage` | `messages.application` |  | 12 |
| `OrderExecutedMessage` | `messages.application` |  | 60 |
| `OrderExecutedWithPriceSizeMessage` | `messages.application` |  | 69 |
| `OrderModifiedMessage` | `messages.application` |  | 27 |
| `SnapshotCompleteMessage` | `messages.application` |  | 29 |
| `SnapshotRequestMessage` | `messages.application` |  | 36 |
| `SnapshotResponseMessage` | `messages.application` |  | 14 |
| `StatisticsMessage` | `messages.application` |  | 23 |
| `SymbolStatusMessage` | `messages.application` |  | 32 |
| `SystemEventMessage` | `messages.application` |  | 5 |
| `TimeMessage` | `messages.application` |  | 4 |
| `TopOfBookMessage` | `messages.application` |  | 33 |
| `TradeBreakMessage` | `messages.application` |  | 13 |
| `TradeCorrectionMessage` | `messages.application` |  | 45 |
| `TradeMessage` | `messages.application` |  | 69 |
| `UpdatePricePointMessage` | `messages.application` |  | 34 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Aon Info Message: 'Date' is a TextClock field, which Flyweights does not read yet
- Off Book Trade Message: 'Trade Date' is a TextClock field, which Flyweights does not read yet
- Recovery Trade Message: 'Trade Date' is a TextClock field, which Flyweights does not read yet
- Symbol Directory Message: 'Expiration Date' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nsekenya-nairobiequities-snapshot-mitch-v1-22:build
```

