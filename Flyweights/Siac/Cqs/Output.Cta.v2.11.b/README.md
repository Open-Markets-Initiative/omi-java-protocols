# The Securities Industry Automation Corporation Cta v2.11.b

Generated Java Flyweights parser for Siac Cta v2.11.b.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Consolidated Quotation System](..).

## Usage

Gradle project `:flyweights-siac-cqs-output-cta-v2-11-b` builds package `omi.flyweights.siac.cqs.output.cta.v2_11_b`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionStatusMessage` | `messages.application` | `'A'` | 124 |
| `DisasterRecoveryDataCenterActivationMessage` | `messages.application` | `'P'` | 22 |
| `EndOfDayMessage` | `messages.application` | `'Z'` | 22 |
| `FinraCloseMessage` | `messages.application` | `'C'` | 22 |
| `FinraOpenMessage` | `messages.application` | `'O'` | 22 |
| `LineIntegrityMessage` | `messages.application` | `'T'` | 22 |
| `MarketWideCircuitBreakerDeclineLevelStatusMessage` | `messages.application` | `'K'` | 47 |
| `MarketWideCircuitBreakerStatusMessage` | `messages.application` | `'L'` | 24 |
| `ResetBlockSequenceNumberMessage` | `messages.application` | `'L'` | 22 |
| `StartOfDayMessage` | `messages.application` | `'A'` | 22 |
| `SymbolReferenceDataMessage` | `messages.application` | `'S'` | 205 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Long Quote Message: 'National Best Bid Long Appendage' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet
- Odd Lot Extended Quote Message: 'Best Odd Lot Bid Appendage' is optional and follows the repeating group 'Odd Lot Offer Extended Quote Appendage', which Flyweights does not place yet
- Odd Lot Long Quote Message: 'Best Odd Lot Bid Appendage' is optional and follows the repeating group 'Odd Lot Offer Long Quote Appendage', which Flyweights does not place yet
- Odd Lot Short Quote Message: 'Best Odd Lot Bid Appendage' is optional and follows the repeating group 'Odd Lot Offer Short Quote Appendage', which Flyweights does not place yet
- Round Lot Finra Adf Quote Message: 'National Best Bid Long Appendage' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet
- Round Lot Long Quote Message: 'National Best Bid Long Appendage' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet
- Round Lot Short Quote Message: 'National Best Bid Long Appendage' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet
- Short Quote Message: 'National Best Bid Long Appendage' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet
- Special Long Quote Message: 'National Best Bid Long Appendage' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-siac-cqs-output-cta-v2-11-b:build
```

