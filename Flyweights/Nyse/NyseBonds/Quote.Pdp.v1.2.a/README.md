# New York Stock Exchange Quote Pdp v1.2.a

Generated Java Flyweights parser for Nyse Quote Pdp v1.2.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nyse Bonds](..).

## Usage

Gradle project `:flyweights-nyse-nysebonds-quote-pdp-v1-2-a` builds package `omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `MessageUnavailableMessage` | `messages.application` |  | 8 |
| `QuoteMessage` | `messages.application` |  | 36 |
| `RefreshQuoteMessage` | `messages.application` |  | 72 |
| `SequenceNumberResetMessage` | `messages.application` |  | 4 |
| `SymbolIndexMappingMessage` | `messages.application` |  | 44 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nyse-nysebonds-quote-pdp-v1-2-a:build
```

