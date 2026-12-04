# Giełda Papierów Wartościowych w Warszawie Warsaw Stock Exchange Full Depth Replay Wats v1.7.6.20

Generated Java parser for Gpw Warsaw Stock Exchange Full Depth Replay Wats v1.7.6.20.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Warsaw Stock Exchange](..).

## Usage

Gradle project `:gpw-wse-replayfulldepth-wats-v1-7-6-20` builds package `omi.gpw.wse.replayfulldepth.wats.v1_7_6_20`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.gpw.wse.replayfulldepth.wats.v1_7_6_20.messages.application.AccruedInterestTableEntry;

AccruedInterestTableEntry message = new AccruedInterestTableEntry();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AccruedInterestTableEntry` | `messages.application` |  | 16 |
| `AuctionSummary` | `messages.application` |  | 21 |
| `AuctionUpdate` | `messages.application` |  | 68 |
| `CalendarException` | `messages.application` |  | 9 |
| `CollarGroup` | `messages.application` |  | 20 |
| `CollarTableEntry` | `messages.application` |  | 54 |
| `ExternalUnderlying` | `messages.application` |  | 113 |
| `IndexParams` | `messages.application` |  | 145 |
| `IndexPortfolioEntry` | `messages.application` |  | 59 |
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
| `PositionReport` | `messages.application` |  | 40 |
| `PriceLevelSnapshot` | `messages.application` |  | 317 |
| `PriceUpdate` | `messages.application` |  | 31 |
| `ProductSummary` | `messages.application` |  | 629 |
| `RealTimeIndex` | `messages.application` |  | 88 |
| `ReplayRequest` | `messages.application` |  | 9 |
| `TestEvent` | `messages.application` |  | 201 |
| `TickTableEntry` | `messages.application` |  | 20 |
| `TopPriceLevelUpdate` | `messages.application` |  | 23 |
| `Trade` | `messages.application` |  | 178 |
| `TradeCollars` | `messages.application` |  | 29 |
| `TradingPhaseScheduleEntry` | `messages.application` |  | 40 |
| `TradingSessionStatus` | `messages.application` |  | 13 |
| `WeekPlan` | `messages.application` |  | 11 |
| `Heartbeat` | `messages.application` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :gpw-wse-replayfulldepth-wats-v1-7-6-20:build
```

Run the round trip alone:

```
gradle :gpw-wse-replayfulldepth-wats-v1-7-6-20:roundTrip
```

