# National Stock Exchange of India Ltd NnfBcast v1.3

Generated Java parser for NseIndia NnfBcast v1.3.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [NSE Electronic Gold Receipts](..).

## Usage

Gradle project `:nseindia-nseegr-broadcast-nnfbcast-v1-3` builds package `omi.nseindia.nseegr.broadcast.nnfbcast.v1_3`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application.AuctionInquiryMessage;

AuctionInquiryMessage message = new AuctionInquiryMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionInquiryMessage` | `messages.application` |  | 36 |
| `AuctionStatusChangeMessage` | `messages.application` |  | 262 |
| `BroadcastJournalVctMessage` | `messages.application` |  | 258 |
| `BrokerReactivatedMessage` | `messages.application` |  | 37 |
| `ClosingEndMessage` | `messages.application` |  | 258 |
| `ClosingStartMessage` | `messages.application` |  | 258 |
| `MarketByOrderAndMarketByPriceMessage` | `messages.application` |  | 442 |
| `MarketCloseMessage` | `messages.application` |  | 258 |
| `MarketOpenMessage` | `messages.application` |  | 258 |
| `MarketWatchRoundRobinMessage` | `messages.application` |  | 426 |
| `NormalMarketPreopenEndedMessage` | `messages.application` |  | 258 |
| `OnlyMarketByPriceMessage` | `messages.application` |  | 526 |
| `ParticipantMasterChangeMessage` | `messages.application` |  | 44 |
| `PreopenShutdownMessage` | `messages.application` |  | 258 |
| `SecurityMasterChangeMessage` | `messages.application` |  | 224 |
| `SecurityOpenPriceMessage` | `messages.application` |  | 18 |
| `SecurityStatusChangeMessage` | `messages.application` |  | 402 |
| `SecurityStatusChangePreopenMessage` | `messages.application` |  | 402 |
| `SymbolStatusChangeActionMessage` | `messages.application` |  | 18 |
| `TurnoverExceededMessage` | `messages.application` |  | 37 |
| `CircuitCheckMessage` | `messages.session` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nseindia-nseegr-broadcast-nnfbcast-v1-3:build
```

Run the round trip alone:

```
gradle :nseindia-nseegr-broadcast-nnfbcast-v1-3:roundTrip
```

