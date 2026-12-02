# Giełda Papierów Wartościowych w Warszawie Warsaw Stock Exchange Full Depth Stream Wats v1.7.6.20

Generated Java Flyweights parser for Gpw Warsaw Stock Exchange Full Depth Stream Wats v1.7.6.20.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Warsaw Stock Exchange](..).

## Usage

Gradle project `:flyweights-gpw-wse-streamfulldepth-wats-v1-7-6-20` builds package `omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AccruedInterestTableEntry` | `messages.application` |  | 16 |
| `AuctionSummary` | `messages.application` |  | 21 |
| `AuctionUpdate` | `messages.application` |  | 68 |
| `CalendarException` | `messages.application` |  | 9 |
| `CollarGroup` | `messages.application` |  | 20 |
| `CollarTableEntry` | `messages.application` |  | 54 |
| `ExternalUnderlying` | `messages.application` |  | 113 |
| `IndexSummary` | `messages.application` |  | 77 |
| `IndexationTableEntry` | `messages.application` |  | 16 |
| `Instrument` | `messages.application` |  | 699 |
| `InstrumentStatusChange` | `messages.application` |  | 11 |
| `InstrumentSummary` | `messages.application` |  | 95 |
| `MarketStructure` | `messages.application` |  | 63 |
| `News` | `messages.application` |  | 890 |
| `OrderAdd` | `messages.application` |  | 30 |
| `OrderBookEvent` | `messages.application` |  | 5 |
| `OrderCancel` | `messages.application` |  | 13 |
| `OrderCollars` | `messages.application` |  | 45 |
| `OrderExecute` | `messages.application` |  | 41 |
| `OrderModify` | `messages.application` |  | 30 |
| `PriceUpdate` | `messages.application` |  | 31 |
| `RealTimeIndex` | `messages.application` |  | 88 |
| `TestEvent` | `messages.application` |  | 201 |
| `TickTableEntry` | `messages.application` |  | 20 |
| `TopPriceLevelUpdate` | `messages.application` |  | 23 |
| `TradeCollars` | `messages.application` |  | 29 |
| `TradingPhaseScheduleEntry` | `messages.application` |  | 40 |
| `TradingSessionStatus` | `messages.application` |  | 13 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Index Params: 'Index Underlyings' is not a field of fixed width and position, which is all Flyweights reads yet
- Index Portfolio Entry: 'Public Product Identification' is not a field of fixed width and position, which is all Flyweights reads yet
- Position Report: 'Public Product Identification' is not a field of fixed width and position, which is all Flyweights reads yet
- Price Level Snapshot: 'Buy' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Product Summary: 'Clob Instrument' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade: 'Public Product Identification' is not a field of fixed width and position, which is all Flyweights reads yet
- Week Plan: 'Weekdays' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-gpw-wse-streamfulldepth-wats-v1-7-6-20:build
```

