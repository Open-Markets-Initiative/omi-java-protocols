# The Securities Industry Automation Corporation Cta v2.1.Hft

Generated Java Flyweights parser for Siac Cta v2.1.Hft.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Consolidated Quotation System](..).

## Usage

Gradle project `:flyweights-siac-cqs-snapshot-cta-v2-1-hft` builds package `omi.flyweights.siac.cqs.snapshot.cta.v2_1_hft`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ConsolidatedSnapshotMessage` | `messages.application` |  | 95 |
| `FinraSnapshotMessage` | `messages.application` |  | 63 |
| `MarketWideCircuitBreakerDeclineLevelStatusSnapshotMessage` | `messages.application` |  | 25 |
| `ParticipantSnapshotMessage` | `messages.application` |  | 57 |
| `SymbolReferenceDataMessage` | `messages.application` |  | 56 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-siac-cqs-snapshot-cta-v2-1-hft:build
```

