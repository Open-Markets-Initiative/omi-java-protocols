# The Members Exchange Member Order Information Record Top Sbe v1.6.a

Generated Java Flyweights parser for Memx Member Order Information Record Top Sbe v1.6.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Memx Options](..).

## Usage

Gradle project `:flyweights-memx-memxoptions-memoirtop-sbe-v1-6-a` builds package `omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BestBidMessage` | `messages.application` | `'\u000B'` | 32 |
| `BestBidOfferMessage` | `messages.application` | `'\n'` | 48 |
| `BestBidShortMessage` | `messages.application` | `'\r'` | 22 |
| `BestOfferMessage` | `messages.application` | `'\f'` | 32 |
| `BestOfferShortMessage` | `messages.application` | `'\u000E'` | 22 |
| `BrokenTradeMessage` | `messages.application` | `'\u0005'` | 36 |
| `ClearBookMessage` | `messages.application` | `'\u0010'` | 16 |
| `CorrectedTradeMessage` | `messages.application` | `'\u0006'` | 48 |
| `InstrumentDirectoryMessage` | `messages.application` | `'\u0001'` | 56 |
| `OptionsInstrumentStatusMessage` | `messages.application` | `'\u0002'` | 19 |
| `SnapshotCompleteMessage` | `messages.application` | `'\u0007'` | 16 |
| `TradeMessage` | `messages.application` | `'\u000F'` | 43 |
| `UnderlierInstrumentStatusMessage` | `messages.application` | `'\u0003'` | 15 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-memx-memxoptions-memoirtop-sbe-v1-6-a:build
```

