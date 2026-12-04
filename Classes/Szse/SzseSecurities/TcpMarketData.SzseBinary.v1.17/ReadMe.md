# Shenzhen Stock Exchange Szse Tcp Market Data SzseBinary v1.17

Generated Java parser for Szse Szse Tcp Market Data SzseBinary v1.17.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Shenzhen Stock Exchange](..).

## Usage

Gradle project `:szse-szsesecurities-tcpmarketdata-szsebinary-v1-17` builds package `omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.AnnouncementsMessage;

AnnouncementsMessage message = new AnnouncementsMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AnnouncementsMessage` | `messages.application` |  | 158 |
| `BusinessRejectMessage` | `messages.application` |  | 74 |
| `ChannelHeartbeatMessage` | `messages.application` |  | 12 |
| `ClientUserInformationReportingMessage` | `messages.application` |  | 26 |
| `IndexSnapshotMessage` | `messages.application` |  | 69 |
| `LogonMessage` | `messages.application` |  | 92 |
| `LogoutMessage` | `messages.application` |  | 204 |
| `OrderTickDataInCallAuctionMessage` | `messages.application` |  | 51 |
| `OrderTickDataOfBidQuotationMessage` | `messages.application` |  | 407 |
| `OrderTickDataOfNegotiableTradeMessage` | `messages.application` |  | 100 |
| `OrderTickDataOfSecurityLendingMessage` | `messages.application` |  | 53 |
| `OrderTickDataOfSpotBondTradingMatchingDealMessage` | `messages.application` |  | 51 |
| `OrderTickDataOfSpotBondTradingQuotationMessage` | `messages.application` |  | 377 |
| `RealTimeMarketStatusMessage` | `messages.application` |  | 69 |
| `RealTimeReferenceNetValueOfFundsSnapshotMessage` | `messages.application` |  | 69 |
| `RealTimeStatusOfSecurityMessage` | `messages.application` |  | 34 |
| `RetransmittingMessage` | `messages.application` |  | 44 |
| `SnapshotDataOfAfterHourTradingBlockTradeMessage` | `messages.application` |  | 69 |
| `SnapshotDataOfAfterHourTradingMessage` | `messages.application` |  | 69 |
| `SnapshotDataOfCashAuctionMessage` | `messages.application` |  | 69 |
| `SnapshotDataOfEligibleHkStocksMessage` | `messages.application` |  | 73 |
| `SnapshotDataOfSpotBondTradingMessage` | `messages.application` |  | 89 |
| `StatisticIndicatorSnapshotMessage` | `messages.application` |  | 69 |
| `StatisticsOfSnapshotDataChannelMessage` | `messages.application` |  | 14 |
| `TransactionTickDataInCallAuctionMessage` | `messages.application` |  | 66 |
| `TransactionTickDataOfBidQuotationMessage` | `messages.application` |  | 95 |
| `TransactionTickDataOfBondGeneralPledgedRepoMessage` | `messages.application` |  | 66 |
| `TransactionTickDataOfNegotiableTradeMessage` | `messages.application` |  | 66 |
| `TransactionTickDataOfSecurityLendingMessage` | `messages.application` |  | 66 |
| `TransactionTickDataOfSpotBondTradingQuotationMessage` | `messages.application` |  | 69 |
| `HeartbeatMessage` | `messages.application` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :szse-szsesecurities-tcpmarketdata-szsebinary-v1-17:build
```

Run the round trip alone:

```
gradle :szse-szsesecurities-tcpmarketdata-szsebinary-v1-17:roundTrip
```

