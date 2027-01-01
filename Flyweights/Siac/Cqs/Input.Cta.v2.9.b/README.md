# The Securities Industry Automation Corporation Cta v2.9.b

Generated Java Flyweights parser for Siac Cta v2.9.b.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Consolidated Quotation System](..).

## Usage

Gradle project `:flyweights-siac-cqs-input-cta-v2-9-b` builds package `omi.flyweights.siac.cqs.input.cta.v2_9_b`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionStatusMessage` | `messages.application` |  | 99 |
| `LongQuoteMessage` | `messages.application` |  | 55 |
| `OddLotFinraAdfQuoteMessage` | `messages.application` |  | 14+ |
| `OddLotLongQuoteMessage` | `messages.application` |  | 14+ |
| `OddLotRefreshRequestMessage` | `messages.application` |  | 30 |
| `OddLotShortQuoteMessage` | `messages.application` |  | 8+ |
| `RejectionMessage` | `messages.application` |  | 14 |
| `RoundLotFinraAdfQuoteMessage` | `messages.application` |  | 88+ |
| `RoundLotLongQuoteMessage` | `messages.application` |  | 55+ |
| `RoundLotShortQuoteMessage` | `messages.application` |  | 16+ |
| `SequenceInformationAndMessageCountResponseMessage` | `messages.application` |  | 20 |
| `ShortQuoteMessage` | `messages.application` |  | 15 |
| `SpecialLongQuoteMessage` | `messages.application` |  | 88 |
| `TestMessage` | `messages.application` |  | 256 |
| `TradingStatusMessage` | `messages.application` |  | 51 |
| `WarningMessage` | `messages.application` |  | 12 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Partial Rejection Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-siac-cqs-input-cta-v2-9-b:build
```

