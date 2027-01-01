# National Stock Exchange of India Ltd NnfBcast v1.3

Generated Java Flyweights parser for NseIndia NnfBcast v1.3.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Electronic Gold Receipts](..).

## Usage

Gradle project `:flyweights-nseindia-nseegr-broadcast-nnfbcast-v1-3` builds package `omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionInquiryMessage` | `messages.application` |  | 36 |
| `AuctionStatusChangeMessage` | `messages.application` |  | 262 |
| `BroadcastJournalVctMessage` | `messages.application` |  | 258 |
| `BrokerReactivatedMessage` | `messages.application` |  | 37 |
| `ClosingEndMessage` | `messages.application` |  | 258 |
| `ClosingStartMessage` | `messages.application` |  | 258 |
| `MarketCloseMessage` | `messages.application` |  | 258 |
| `MarketOpenMessage` | `messages.application` |  | 258 |
| `NormalMarketPreopenEndedMessage` | `messages.application` |  | 258 |
| `ParticipantMasterChangeMessage` | `messages.application` |  | 44 |
| `PreopenShutdownMessage` | `messages.application` |  | 258 |
| `SecurityOpenPriceMessage` | `messages.application` |  | 18 |
| `SymbolStatusChangeActionMessage` | `messages.application` |  | 18 |
| `TurnoverExceededMessage` | `messages.application` |  | 37 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Market By Order And Market By Price Message: 'Mbo Information' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Market Watch Round Robin Message: 'Marketwatchbroadcast' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Only Market By Price Message: 'Interactive Only Mbp Data' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Security Master Change Message: 'Security Eligibility Per Market' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Security Status Change Message: 'Token And Eligibility' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Security Status Change Preopen Message: 'Token And Eligibility' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nseegr-broadcast-nnfbcast-v1-3:build
```

