# National Stock Exchange of India Ltd NnfBcast v2.7

Generated Java Flyweights parser for NseIndia NnfBcast v2.7.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Securities Lending and Borrowing Market](..).

## Usage

Gradle project `:flyweights-nseindia-nseslbm-broadcast-nnfbcast-v2-7` builds package `omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionActivityMessage` | `messages.application` |  | 36 |
| `BrokerReactivatedMessage` | `messages.application` |  | 37 |
| `ChangeInSystemStatusParametersMessage` | `messages.application` |  | 48 |
| `ChangeOfAuctionStatusMessage` | `messages.application` |  | 261 |
| `ChangeParticipantStatusMessage` | `messages.application` |  | 43 |
| `ContingencyBroadcastMessage` | `messages.application` |  | 204 |
| `GeneralMessageBroadcastMessage` | `messages.application` |  | 257 |
| `MarketCloseMessage` | `messages.application` |  | 257 |
| `MarketOpenMessage` | `messages.application` |  | 257 |
| `NormalMarketPreopenEndedMessage` | `messages.application` |  | 257 |
| `PreopenShutdownMessage` | `messages.application` |  | 257 |
| `SecurityOpenMessage` | `messages.application` |  | 20 |
| `TurnoverLimitExceededMessage` | `messages.application` |  | 37 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Broadcast Buy Back Information Message: 'Buybackdata' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Broadcast Industry Index Message: 'Industry Indices' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Change In Security Master Message: 'Security Eligibility Per Market' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Change Of Security Status Message: 'Token And Eligibility' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Change Of Security Status Preopen Message: 'Token And Eligibility' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Market By Order Market By Price Update Message: 'Mbo Information' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Market Statistics Report Message: 'Report Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Watch Update Message: 'Marketwatchbroadcast' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Multiple Index Broadcast Message: 'Indices' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Only Market By Price Update Message: 'Interactive Only Mbp Data' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Ticker And Market Index Message: 'Ticker Index Information' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nseslbm-broadcast-nnfbcast-v2-7:build
```

