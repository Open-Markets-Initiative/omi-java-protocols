# The Securities Industry Automation Corporation Cta v2.9.b

Generated Java Flyweights parser for Siac Cta v2.9.b.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Consolidated Quotation System](..).

## Usage

Gradle project `:flyweights-siac-cqs-input-cta-v2-9-b` builds package `omi.flyweights.siac.cqs.input.cta.v2_9_b`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionStatusMessage` | `messages.application` |  | 99 |
| `LongQuoteMessage` | `messages.application` |  | 55 |
| `OddLotRefreshRequestMessage` | `messages.application` |  | 30 |
| `RejectionMessage` | `messages.application` |  | 14 |
| `SequenceInformationAndMessageCountResponseMessage` | `messages.application` |  | 20 |
| `ShortQuoteMessage` | `messages.application` |  | 15 |
| `SpecialLongQuoteMessage` | `messages.application` |  | 88 |
| `TestMessage` | `messages.application` |  | 256 |
| `TradingStatusMessage` | `messages.application` |  | 51 |
| `WarningMessage` | `messages.application` |  | 12 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Odd Lot Finra Adf Quote Message: 'Odd Lot Offer Extended Quote Appendage' follows the repeating group 'Odd Lot Bid Extended Quote Appendage', which Flyweights does not place yet
- Odd Lot Long Quote Message: 'Odd Lot Offer Long Quote Appendage' follows the repeating group 'Odd Lot Bid Long Quote Appendage', which Flyweights does not place yet
- Odd Lot Short Quote Message: 'Odd Lot Offer Short Quote Appendage' follows the repeating group 'Odd Lot Bid Short Quote Appendage', which Flyweights does not place yet
- Partial Rejection Message: its layout is not one the Classes target can lay out either
- Round Lot Finra Adf Quote Message: 'Odd Lot Offer Extended Quote Appendage' follows the repeating group 'Odd Lot Bid Extended Quote Appendage', which Flyweights does not place yet
- Round Lot Long Quote Message: 'Odd Lot Offer Long Quote Appendage' follows the repeating group 'Odd Lot Bid Long Quote Appendage', which Flyweights does not place yet
- Round Lot Short Quote Message: 'Odd Lot Offer Short Quote Appendage' follows the repeating group 'Odd Lot Bid Short Quote Appendage', which Flyweights does not place yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-siac-cqs-input-cta-v2-9-b:build
```

