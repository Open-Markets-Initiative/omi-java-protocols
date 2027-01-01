# The Securities Industry Automation Corporation Output Obi v6.3.a

Generated Java Flyweights parser for Siac Output Obi v6.3.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Options Price Reporting Authority](..).

## Usage

Gradle project `:flyweights-siac-opra-output-obi-v6-3-a` builds package `omi.flyweights.siac.opra.output.obi.v6_3_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AdministrativeMessage` | `messages.application` | `' '` | 11+ |
| `ControlMessage` | `messages.application` |  | 9 |
| `EquityAndIndexEndOfDaySummaryMessage` | `messages.application` | `' '` | 69 |
| `EquityAndIndexLastSaleMessage` | `messages.application` |  | 40 |
| `OpenInterestMessage` | `messages.application` | `' '` | 27 |
| `SeriesMappingMessage` | `messages.application` | `'A'` | 152 |
| `UnderlyingValueBidAndOfferMessage` | `messages.application` | `'I'` | 24 |
| `UnderlyingValueLastSaleMessage` | `messages.application` | `' '` | 24 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Long Equity And Index Quote Message: 'Best Bid Appendage' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet
- Short Equity And Index Quote Message: 'Best Bid Appendage' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-siac-opra-output-obi-v6-3-a:build
```

