# The Securities Industry Automation Corporation Cta v2.10.Hft

Generated Java Flyweights parser for Siac Cta v2.10.Hft.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Consolidated Quotation System](..).

## Usage

Gradle project `:flyweights-siac-cqs-output-cta-v2-10-hft` builds package `omi.flyweights.siac.cqs.output.cta.v2_10_hft`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionStatusMessage` | `messages.application` |  | 102 |
| `MarketWideCircuitBreakerDeclineLevelStatusMessage` | `messages.application` |  | 25 |
| `MarketWideCircuitBreakerStatusMessage` | `messages.application` |  | 2 |
| `SymbolReferenceDataMessage` | `messages.application` |  | 183 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Long Quote Message: 'National Best Bid Long Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Short Quote Message: 'National Best Bid Long Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Special Long Quote Message: 'National Best Bid Long Appendage' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-siac-cqs-output-cta-v2-10-hft:build
```

