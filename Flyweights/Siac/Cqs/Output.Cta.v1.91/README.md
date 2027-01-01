# The Securities Industry Automation Corporation Output Cta v1.91

Generated Java Flyweights parser for Siac Output Cta v1.91.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Consolidated Quotation System](..).

## Usage

Gradle project `:flyweights-siac-cqs-output-cta-v1-91` builds package `omi.flyweights.siac.cqs.output.cta.v1_91`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AdministrativeUnformattedMessage` | `messages.application` | `'H'` | 26 |
| `AuctionStatusMessage` | `messages.application` | `'A'` | 63 |
| `DisasterRecoveryDataCenterActivationMessage` | `messages.application` | `'P'` | 22 |
| `EndOfDayMessage` | `messages.application` | `'Z'` | 22 |
| `EndOfTestCycleMessage` | `messages.application` | `'N'` | 22 |
| `FinraCloseMessage` | `messages.application` | `'C'` | 22 |
| `FinraOpenMessage` | `messages.application` | `'O'` | 22 |
| `LineIntegrityMessage` | `messages.application` | `'T'` | 22 |
| `MarketWideCircuitBreakerDeclineLevelStatusMessage` | `messages.application` | `'K'` | 47 |
| `MarketWideCircuitBreakerStatusMessage` | `messages.application` | `'L'` | 24 |
| `ResetBlockSequenceNumberMessage` | `messages.application` | `'L'` | 22 |
| `StartOfDayMessage` | `messages.application` | `'A'` | 22 |
| `StartOfTestCycleMessage` | `messages.application` | `'M'` | 22 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Long Quote Message: 'National Best Bid Long Appendage' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet
- Short Quote Message: 'National Best Bid Long Appendage' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet
- Special Long Quote Message: 'National Best Bid Long Appendage' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-siac-cqs-output-cta-v1-91:build
```

