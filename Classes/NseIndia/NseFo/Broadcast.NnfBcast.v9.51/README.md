# National Stock Exchange of India Ltd NnfBcast v9.51

Generated Java parser for NseIndia NnfBcast v9.51.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [NSE Futures & Options](..).

## Usage

Gradle project `:nseindia-nsefo-broadcast-nnfbcast-v9-51` builds package `omi.nseindia.nsefo.broadcast.nnfbcast.v9_51`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.AssetOpenInterestMessage;

AssetOpenInterestMessage message = new AssetOpenInterestMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AssetOpenInterestMessage` | `messages.application` |  | 464 |
| `BroadcastJournalVctMessage` | `messages.application` |  | 279 |
| `CasReferencePriceMessage` | `messages.application` |  | 382 |
| `EnhancedAssetOpenInterestMessage` | `messages.application` |  | 420 |
| `EnhancedMarketWatchRoundRobinMessage` | `messages.application` |  | 452 |
| `EnhancedOnlyMarketByPriceMessage` | `messages.application` |  | 518 |
| `EnhancedSpreadMarketByPriceDeltaMessage` | `messages.application` |  | 208 |
| `EnhancedTickerAndMarketIndexMessage` | `messages.application` |  | 458 |
| `IndicesMessage` | `messages.application` |  | 428 |
| `IndustryIndexUpdateMessage` | `messages.application` |  | 382 |
| `InstrumentMasterChangeMessage` | `messages.application` |  | 38 |
| `LimitPriceProtectionRangeMessage` | `messages.application` |  | 304 |
| `MarketByOrderAndMarketByPriceMessage` | `messages.application` |  | 369 |
| `MarketStatusMessage` | `messages.application` |  | 279 |
| `MarketWatchRoundRobinMessage` | `messages.application` |  | 458 |
| `OnlyMarketByPriceMessage` | `messages.application` |  | 430 |
| `ParticipantMasterChangeMessage` | `messages.application` |  | 43 |
| `SecurityMasterChangeMessage` | `messages.application` |  | 258 |
| `SecurityOpenPriceMessage` | `messages.application` |  | 20 |
| `SecurityStatusChangeMessage` | `messages.application` |  | 422 |
| `SpreadCombinationMasterChangeMessage` | `messages.application` |  | 92 |
| `SpreadMarketByPriceDeltaMessage` | `messages.application` |  | 164 |
| `SystemInformationBroadcastMessage` | `messages.application` |  | 66 |
| `TickerAndMarketIndexMessage` | `messages.application` |  | 444 |
| `TurnoverExceededMessage` | `messages.application` |  | 58 |
| `CircuitCheckMessage` | `messages.session` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nseindia-nsefo-broadcast-nnfbcast-v9-51:build
```

Run the round trip alone:

```
gradle :nseindia-nsefo-broadcast-nnfbcast-v9-51:roundTrip
```

