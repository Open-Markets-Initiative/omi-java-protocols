# Qatar Stock Exchange Qse Cash Market Data Xdp v2.6

Generated Java parser for Qse Qse Cash Market Data Xdp v2.6.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Qatar Stock Exchange](..).

## Usage

Gradle project `:qse-qsecash-marketdata-xdp-v2-6` builds package `omi.qse.qsecash.marketdata.xdp.v2_6`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.qse.qsecash.marketdata.xdp.v2_6.messages.application.AuctionSummaryMessage;

AuctionSummaryMessage message = new AuctionSummaryMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionSummaryMessage` | `messages.application` |  | 48 |
| `ClassStateChangeMessage` | `messages.application` |  | 24 |
| `CollarsMessage` | `messages.application` |  | 32 |
| `EndReferentialMessage` | `messages.application` |  | 4 |
| `EndRefreshMessage` | `messages.application` |  | 4 |
| `GlobalMarketActivitySummaryMessage` | `messages.application` |  | 30 |
| `IndexCompositionMessage` | `messages.application` |  | 48 |
| `IndexSummaryMessage` | `messages.application` |  | 88 |
| `IndicativeMatchingPriceMessage` | `messages.application` |  | 32 |
| `MailMessage` | `messages.application` |  | 964 |
| `OrderUpdateMarketSheetMessage` | `messages.application` |  | 60 |
| `OrderbookRetransmissionDelimiterMessage` | `messages.application` |  | 12 |
| `PriceUpdateMessage` | `messages.application` |  | 40 |
| `QuotesMessage` | `messages.application` |  | 48 |
| `RealTimeIndexMessage` | `messages.application` |  | 48 |
| `ReferentialMessage` | `messages.application` |  | 492 |
| `SessionTimetableMessage` | `messages.application` |  | 80 |
| `StartReferentialMessage` | `messages.application` |  | 4 |
| `StartRefreshMessage` | `messages.application` |  | 4 |
| `StockStateChangeMessage` | `messages.application` |  | 48 |
| `TradeCancellationMessage` | `messages.application` |  | 24 |
| `TradeCreationMessage` | `messages.application` |  | 40 |
| `TradeFullInformationMessage` | `messages.application` |  | 60 |
| `VwapClosingPriceMessage` | `messages.application` |  | 44 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :qse-qsecash-marketdata-xdp-v2-6:build
```

Run the round trip alone:

```
gradle :qse-qsecash-marketdata-xdp-v2-6:roundTrip
```

