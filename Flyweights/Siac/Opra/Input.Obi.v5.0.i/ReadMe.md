# The Securities Industry Automation Corporation Input Obi v5.0.i

Generated Java Flyweights parser for Siac Input Obi v5.0.i.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Options Price Reporting Authority](..).

## Usage

Gradle project `:flyweights-siac-opra-input-obi-v5-0-i` builds package `omi.flyweights.siac.opra.input.obi.v5_0_i`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BlockSequenceNumberStatusInquiryRequestMessage` | `messages.application` | `'L'` | 13 |
| `BlockSequenceNumberStatusResponseMessage` | `messages.application` | `'M'` | 13 |
| `ControlMessage` | `messages.application` |  | 5 |
| `MessageCountStatusInquiryRequestMessage` | `messages.application` | `'R'` | 13 |
| `MessageCountStatusResponseMessage` | `messages.application` | `'S'` | 13 |
| `UnderlyingValueBidAndOfferMessage` | `messages.application` | `'I'` | 20 |
| `UnderlyingValueLastSaleMessage` | `messages.application` | `' '` | 20 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Administrative Message: 'Message Data' is not a field of fixed width and position, which is all Flyweights reads yet
- Equity And Index End Of Day Summary Message: 'Expiration Block' is not a field of fixed width and position, which is all Flyweights reads yet
- Equity And Index Last Sale Message: 'Expiration Block' is not a field of fixed width and position, which is all Flyweights reads yet
- Long Equity And Index Quote Message: 'Expiration Block' is not a field of fixed width and position, which is all Flyweights reads yet
- Short Equity And Index Quote Message: 'Expiration Block' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-siac-opra-input-obi-v5-0-i:build
```

