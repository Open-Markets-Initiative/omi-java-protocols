# The Securities Industry Automation Corporation Input Obi v5.1.b

Generated Java Flyweights parser for Siac Input Obi v5.1.b.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Options Price Reporting Authority](..).

## Usage

Gradle project `:flyweights-siac-opra-input-obi-v5-1-b` builds package `omi.flyweights.siac.opra.input.obi.v5_1_b`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AdministrativeMessage` | `messages.application` | `' '` | 7+ |
| `BlockSequenceNumberStatusInquiryRequestMessage` | `messages.application` | `'L'` | 13 |
| `BlockSequenceNumberStatusResponseMessage` | `messages.application` | `'M'` | 13 |
| `ControlMessage` | `messages.application` |  | 5 |
| `EquityAndIndexEndOfDaySummaryMessage` | `messages.application` | `' '` | 65 |
| `EquityAndIndexLastSaleMessage` | `messages.application` |  | 36 |
| `LongEquityAndIndexQuoteMessage` | `messages.application` |  | 36 |
| `MessageCountStatusInquiryRequestMessage` | `messages.application` | `'R'` | 13 |
| `MessageCountStatusResponseMessage` | `messages.application` | `'S'` | 13 |
| `ShortEquityAndIndexQuoteMessage` | `messages.application` |  | 22 |
| `UnderlyingValueBidAndOfferMessage` | `messages.application` | `'I'` | 20 |
| `UnderlyingValueLastSaleMessage` | `messages.application` | `' '` | 20 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-siac-opra-input-obi-v5-1-b:build
```

