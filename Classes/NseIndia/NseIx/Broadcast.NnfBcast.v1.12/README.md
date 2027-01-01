# National Stock Exchange of India Ltd NnfBcast v1.12

Generated Java parser for NseIndia NnfBcast v1.12.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [NSE International Exchange](..).

## Usage

Gradle project `:nseindia-nseix-broadcast-nnfbcast-v1-12` builds package `omi.nseindia.nseix.broadcast.nnfbcast.v1_12`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.AssetInterestRateChangeMessage;

AssetInterestRateChangeMessage message = new AssetInterestRateChangeMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AssetInterestRateChangeMessage` | `messages.application` |  | 12 |
| `AssetOpenInterestMessage` | `messages.application` |  | 464 |
| `BroadcastJournalVctMessage` | `messages.application` |  | 279 |
| `CurrencyAssetsMessage` | `messages.application` |  | 36 |
| `InstrumentMasterChangeMessage` | `messages.application` |  | 39 |
| `InterestRateAssetsMessage` | `messages.application` |  | 222 |
| `MarketByAggregateDeltaMessage` | `messages.application` |  | 258 |
| `MarketByOrderAndMarketByPriceMessage` | `messages.application` |  | 369 |
| `MarketStatusMessage` | `messages.application` |  | 278 |
| `MarketWatchRoundRobinMessage` | `messages.application` |  | 432 |
| `OnlyMarketByPriceMessage` | `messages.application` |  | 428 |
| `ParticipantMasterChangeMessage` | `messages.application` |  | 43 |
| `SecurityMasterChangeMessage` | `messages.application` |  | 258 |
| `SecurityStatusChangeMessage` | `messages.application` |  | 422 |
| `SpreadCombinationMasterChangeMessage` | `messages.application` |  | 92 |
| `SpreadMarketByPriceDeltaMessage` | `messages.application` |  | 164 |
| `TickerAndMarketIndexMessage` | `messages.application` |  | 444 |
| `TradeExecutionRangeMessage` | `messages.application` |  | 304 |
| `TurnoverExceededMessage` | `messages.application` |  | 58 |
| `CircuitCheckMessage` | `messages.session` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nseindia-nseix-broadcast-nnfbcast-v1-12:build
```

Run the round trip alone:

```
gradle :nseindia-nseix-broadcast-nnfbcast-v1-12:roundTrip
```

