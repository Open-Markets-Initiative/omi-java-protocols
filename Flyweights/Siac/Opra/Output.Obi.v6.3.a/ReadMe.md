# The Securities Industry Automation Corporation Output Obi v6.3.a

Generated Java Flyweights parser for Siac Output Obi v6.3.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Options Price Reporting Authority](..).

## Usage

Gradle project `:flyweights-siac-opra-output-obi-v6-3-a` builds package `omi.flyweights.siac.opra.output.obi.v6_3_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ControlMessage` | `messages.application` |  | 9 |
| `EquityAndIndexEndOfDaySummaryMessage` | `messages.application` | `' '` | 69 |
| `EquityAndIndexLastSaleMessage` | `messages.application` |  | 40 |
| `OpenInterestMessage` | `messages.application` | `' '` | 27 |
| `SeriesMappingMessage` | `messages.application` | `' '` | 152 |
| `UnderlyingValueBidAndOfferMessage` | `messages.application` | `'I'` | 24 |
| `UnderlyingValueLastSaleMessage` | `messages.application` | `' '` | 24 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Administrative Message: 'Message Data' is not a field of fixed width and position, which is all Flyweights reads yet
- Long Equity And Index Quote Message: 'Best Bid Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Short Equity And Index Quote Message: 'Best Bid Appendage' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-siac-opra-output-obi-v6-3-a:build
```

