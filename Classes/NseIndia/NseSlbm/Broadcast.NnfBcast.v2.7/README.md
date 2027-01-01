# National Stock Exchange of India Ltd NnfBcast v2.7

Generated Java parser for NseIndia NnfBcast v2.7.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [NSE Securities Lending and Borrowing Market](..).

## Usage

Gradle project `:nseindia-nseslbm-broadcast-nnfbcast-v2-7` builds package `omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.AuctionActivityMessage;

AuctionActivityMessage message = new AuctionActivityMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionActivityMessage` | `messages.application` |  | 36 |
| `BroadcastBuyBackInformationMessage` | `messages.application` |  | 386 |
| `BroadcastIndustryIndexMessage` | `messages.application` |  | 427 |
| `BrokerReactivatedMessage` | `messages.application` |  | 37 |
| `ChangeInSecurityMasterMessage` | `messages.application` |  | 195 |
| `ChangeInSystemStatusParametersMessage` | `messages.application` |  | 48 |
| `ChangeOfAuctionStatusMessage` | `messages.application` |  | 261 |
| `ChangeOfSecurityStatusMessage` | `messages.application` |  | 422 |
| `ChangeOfSecurityStatusPreopenMessage` | `messages.application` |  | 422 |
| `ChangeParticipantStatusMessage` | `messages.application` |  | 43 |
| `ContingencyBroadcastMessage` | `messages.application` |  | 204 |
| `GeneralMessageBroadcastMessage` | `messages.application` |  | 257 |
| `MarketByOrderMarketByPriceUpdateMessage` | `messages.application` |  | 394 |
| `MarketCloseMessage` | `messages.application` |  | 257 |
| `MarketOpenMessage` | `messages.application` |  | 257 |
| `MarketStatisticsReportMessage` | `messages.application` |  | 6 |
| `MarketWatchUpdateMessage` | `messages.application` |  | 412 |
| `MultipleIndexBroadcastMessage` | `messages.application` |  | 428 |
| `NormalMarketPreopenEndedMessage` | `messages.application` |  | 257 |
| `OnlyMarketByPriceUpdateMessage` | `messages.application` |  | 428 |
| `PreopenShutdownMessage` | `messages.application` |  | 257 |
| `SecurityOpenMessage` | `messages.application` |  | 20 |
| `TickerAndMarketIndexMessage` | `messages.application` |  | 452 |
| `TurnoverLimitExceededMessage` | `messages.application` |  | 37 |
| `BroadcastCircuitCheckMessage` | `messages.session` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nseindia-nseslbm-broadcast-nnfbcast-v2-7:build
```

Run the round trip alone:

```
gradle :nseindia-nseslbm-broadcast-nnfbcast-v2-7:roundTrip
```

