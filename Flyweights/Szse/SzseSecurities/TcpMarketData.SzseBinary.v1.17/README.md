# Shenzhen Stock Exchange Szse Tcp Market Data SzseBinary v1.17

Generated Java Flyweights parser for Szse Szse Tcp Market Data SzseBinary v1.17.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Shenzhen Stock Exchange](..).

## Usage

Gradle project `:flyweights-szse-szsesecurities-tcpmarketdata-szsebinary-v1-17` builds package `omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AnnouncementsMessage` | `messages.application` |  | 158+ |
| `BusinessRejectMessage` | `messages.application` |  | 74 |
| `ChannelHeartbeatMessage` | `messages.application` |  | 12 |
| `ClientUserInformationReportingMessage` | `messages.application` |  | 26 |
| `LogonMessage` | `messages.application` |  | 92 |
| `LogoutMessage` | `messages.application` |  | 204 |
| `OrderTickDataInCallAuctionMessage` | `messages.application` |  | 51 |
| `OrderTickDataOfBidQuotationMessage` | `messages.application` |  | 407 |
| `OrderTickDataOfNegotiableTradeMessage` | `messages.application` |  | 100 |
| `OrderTickDataOfSecurityLendingMessage` | `messages.application` |  | 53 |
| `OrderTickDataOfSpotBondTradingMatchingDealMessage` | `messages.application` |  | 51 |
| `OrderTickDataOfSpotBondTradingQuotationMessage` | `messages.application` |  | 377 |
| `RealTimeMarketStatusMessage` | `messages.application` |  | 69 |
| `RetransmittingMessage` | `messages.application` |  | 44 |
| `StatisticIndicatorSnapshotMessage` | `messages.application` |  | 69 |
| `TransactionTickDataInCallAuctionMessage` | `messages.application` |  | 66 |
| `TransactionTickDataOfBidQuotationMessage` | `messages.application` |  | 95 |
| `TransactionTickDataOfBondGeneralPledgedRepoMessage` | `messages.application` |  | 66 |
| `TransactionTickDataOfNegotiableTradeMessage` | `messages.application` |  | 66 |
| `TransactionTickDataOfSecurityLendingMessage` | `messages.application` |  | 66 |
| `TransactionTickDataOfSpotBondTradingQuotationMessage` | `messages.application` |  | 69 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Index Snapshot Message: 'Index Md Entries' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Real Time Reference Net Value Of Funds Snapshot Message: 'Index Md Entries' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Real Time Status Of Security Message: 'Switch' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Snapshot Data Of After Hour Trading Block Trade Message: 'Trade Md Entries' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Snapshot Data Of After Hour Trading Message: 'Trade Md Entries' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Snapshot Data Of Cash Auction Message: 'Md Entries' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Snapshot Data Of Eligible Hk Stocks Message: 'Hk Stocks Md Entries' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Snapshot Data Of Spot Bond Trading Message: 'Md Entries' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Statistics Of Snapshot Data Channel Message: 'Md Stream I Ds' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-szse-szsesecurities-tcpmarketdata-szsebinary-v1-17:build
```

