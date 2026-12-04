# National Stock Exchange of India Ltd NnfBcast v1.12

Generated Java Flyweights parser for Nse NnfBcast v1.12.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE International Exchange](..).

## Usage

Gradle project `:flyweights-nse-nseix-broadcast-nnfbcast-v1-12` builds package `omi.flyweights.nse.nseix.broadcast.nnfbcast.v1_12`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AssetInterestRateChangeMessage` | `messages.application` |  | 12 |
| `BroadcastJournalVctMessage` | `messages.application` |  | 279 |
| `CurrencyAssetsMessage` | `messages.application` |  | 36 |
| `InstrumentMasterChangeMessage` | `messages.application` |  | 39 |
| `MarketStatusMessage` | `messages.application` |  | 278 |
| `ParticipantMasterChangeMessage` | `messages.application` |  | 43 |
| `TurnoverExceededMessage` | `messages.application` |  | 58 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Asset Open Interest Message: 'Asset Open Interest' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Interest Rate Assets Message: 'Mbp Buy Level' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Market By Aggregate Delta Message: 'Mba Data' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Market By Order And Market By Price Message: 'St Interactive Mbo Data' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Watch Round Robin Message: 'St Market Watch Bcast' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Only Market By Price Message: 'Interactive Only Mbp Data' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Security Master Change Message: 'Issued Capital' is a Float field, which Flyweights does not read yet
- Security Status Change Message: 'Token And Eligibility' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Spread Combination Master Change Message: two of its fields would both be read as 'instrumentName()' once its nested records are read in place
- Spread Market By Price Delta Message: 'Total Traded Value' is a Float field, which Flyweights does not read yet
- Ticker And Market Index Message: 'St Ticker Index Info' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Trade Execution Range Message: 'Trade Execution Range Data' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nse-nseix-broadcast-nnfbcast-v1-12:build
```

