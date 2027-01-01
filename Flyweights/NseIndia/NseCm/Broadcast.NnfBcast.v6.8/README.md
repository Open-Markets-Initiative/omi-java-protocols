# National Stock Exchange of India Ltd NnfBcast v6.8

Generated Java Flyweights parser for NseIndia NnfBcast v6.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Capital Market](..).

## Usage

Gradle project `:flyweights-nseindia-nsecm-broadcast-nnfbcast-v6-8` builds package `omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionInquiryMessage` | `messages.application` |  | 36 |
| `AuctionStatusChangeMessage` | `messages.application` |  | 262 |
| `BroadcastJournalVctMessage` | `messages.application` |  | 258 |
| `BrokerReactivatedMessage` | `messages.application` |  | 37 |
| `CasEndMessage` | `messages.application` |  | 258 |
| `CasStartMessage` | `messages.application` |  | 258 |
| `ClosingEndMessage` | `messages.application` |  | 258 |
| `ClosingStartMessage` | `messages.application` |  | 258 |
| `CtsCloseForCasMessage` | `messages.application` |  | 258 |
| `MarketCloseMessage` | `messages.application` |  | 258 |
| `MarketOpenMessage` | `messages.application` |  | 258 |
| `MarketOrderRestrictedMessage` | `messages.application` |  | 258 |
| `NormalMarketPreopenEndedMessage` | `messages.application` |  | 258 |
| `ParticipantMasterChangeMessage` | `messages.application` |  | 44 |
| `PreopenMarketOrderRestrictedMessage` | `messages.application` |  | 258 |
| `PreopenShutdownMessage` | `messages.application` |  | 258 |
| `RevisedPriceBandCompletedMessage` | `messages.application` |  | 258 |
| `SecurityOpenPriceMessage` | `messages.application` |  | 18 |
| `SymbolStatusChangeActionMessage` | `messages.application` |  | 18 |
| `SystemInformationBroadcastMessage` | `messages.application` |  | 54 |
| `TurnoverExceededMessage` | `messages.application` |  | 37 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Buy Back Message: 'Buybackdata' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Call Auction Market By Price Message: 'Interactive Call Auction Mbp Data' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Call Auction Market Watch Message: 'Ca Marketwatchbroadcast' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Call Auction Order Cancel Update Message: 'Interactive Ord Cxl Details' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Cas Reference Price Message: 'Token And Refprice' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Indicative Cas Indices Message: 'Indicative Cas Indices' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Indicative Cts Indices Message: 'Indicative Cts Indices' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Indices Message: 'Indices' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Indices Vix Message: 'Indices' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Industry Indices Message: 'Industry Indices' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Market By Order And Market By Price Message: 'Mbo Information' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Market Watch Round Robin Message: 'Marketwatchbroadcast' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Only Market By Price Message: 'Interactive Only Mbp Data' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Security Master Change Message: 'Security Eligibility Per Market' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Security Status Change Message: 'Token And Eligibility' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Security Status Change Preopen Message: 'Token And Eligibility' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Ticker And Market Index Message: 'Ticker Index Information' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nsecm-broadcast-nnfbcast-v6-8:build
```

