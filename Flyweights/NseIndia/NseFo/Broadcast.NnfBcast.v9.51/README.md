# National Stock Exchange of India Ltd NnfBcast v9.51

Generated Java Flyweights parser for NseIndia NnfBcast v9.51.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Futures & Options](..).

## Usage

Gradle project `:flyweights-nseindia-nsefo-broadcast-nnfbcast-v9-51` builds package `omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_51`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BroadcastJournalVctMessage` | `messages.application` |  | 279 |
| `InstrumentMasterChangeMessage` | `messages.application` |  | 38 |
| `MarketStatusMessage` | `messages.application` |  | 279 |
| `ParticipantMasterChangeMessage` | `messages.application` |  | 43 |
| `SecurityOpenPriceMessage` | `messages.application` |  | 20 |
| `SpreadCombinationMasterChangeMessage` | `messages.application` |  | 92 |
| `SystemInformationBroadcastMessage` | `messages.application` |  | 66 |
| `TurnoverExceededMessage` | `messages.application` |  | 58 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Asset Open Interest Message: 'Asset Open Interest' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Cas Reference Price Message: 'Token And Ref Price' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Enhanced Asset Open Interest Message: 'Enhncd Open Interest' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Enhanced Market Watch Round Robin Message: 'St Enhncd Market Watch Bcast' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Enhanced Only Market By Price Message: 'Enhncd Interactive Only Mbp Data' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Enhanced Spread Market By Price Delta Message: 'Enhncd Mbp Buys' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Enhanced Ticker And Market Index Message: 'St Enhncd Ticker Index Info' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Indices Message: 'Ms Indices' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Industry Index Update Message: 'Industry Indices' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Limit Price Protection Range Message: 'Limit Price Protection Range Detail' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Market By Order And Market By Price Message: 'St Mbo Info' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Market Watch Round Robin Message: 'St Market Watch Bcast' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Only Market By Price Message: 'Interactive Only Mbp Data' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Security Master Change Message: 'St Sec Eligibility Per Mkt' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Security Status Change Message: 'Token And Eligibility' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Spread Market By Price Delta Message: 'Mbp Buys' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Ticker And Market Index Message: 'St Ticker Index Info' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nsefo-broadcast-nnfbcast-v9-51:build
```

