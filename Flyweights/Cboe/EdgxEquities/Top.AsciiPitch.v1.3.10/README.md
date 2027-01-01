# Chicago Board Options Exchange Top AsciiPitch v1.3.10

Generated Java Flyweights parser for Cboe Top AsciiPitch v1.3.10.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Edgx Equities](..).

## Usage

Gradle project `:flyweights-cboe-edgxequities-top-asciipitch-v1-3-10` builds package `omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ExpandedAskUpdateMessage` | `messages.application` | `'e'` | 24 |
| `ExpandedBidUpdateMessage` | `messages.application` | `'E'` | 24 |
| `ExpandedSpinMessage` | `messages.application` | `'s'` | 85 |
| `ExpandedTradeMessage` | `messages.application` | `'f'` | 33 |
| `ExpandedTwoSidedUpdateMessage` | `messages.application` | `'F'` | 40 |
| `ExtendedAskUpdateMessage` | `messages.application` | `'n'` | 28 |
| `ExtendedBidUpdateMessage` | `messages.application` | `'N'` | 28 |
| `ExtendedSpinMessage` | `messages.application` | `'S'` | 97 |
| `ExtendedTradeMessage` | `messages.application` | `'r'` | 37 |
| `ExtendedTwoSidedUpdateMessage` | `messages.application` | `'d'` | 48 |
| `LogonMessage` | `messages.application` | `'L'` | 17 |
| `LogonRejectedMessage` | `messages.application` | `'J'` | 1 |
| `LongAskUpdateMessage` | `messages.application` | `'A'` | 22 |
| `LongBidUpdateMessage` | `messages.application` | `'B'` | 22 |
| `LongTradeMessage` | `messages.application` | `'V'` | 31 |
| `LongTwoSidedUpdateMessage` | `messages.application` | `'U'` | 38 |
| `MillisecondsMessage` | `messages.application` | `'M'` | 3 |
| `SecondsMessage` | `messages.application` | `'T'` | 5 |
| `ShortAskUpdateMessage` | `messages.application` | `'a'` | 14 |
| `ShortBidUpdateMessage` | `messages.application` | `'b'` | 14 |
| `ShortTradeMessage` | `messages.application` | `'v'` | 21 |
| `ShortTwoSidedUpdateMessage` | `messages.application` | `'u'` | 24 |
| `TimeReferenceMessage` | `messages.application` | `'Z'` | 36 |
| `TradingStatusMessage` | `messages.application` | `'t'` | 12 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-edgxequities-top-asciipitch-v1-3-10:build
```

