# Chicago Board Options Exchange Last Sale AsciiPitch v1.2.4

Generated Java Flyweights parser for Cboe Last Sale AsciiPitch v1.2.4.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Edga Equities](..).

## Usage

Gradle project `:flyweights-cboe-edgaequities-lastsale-asciipitch-v1-2-4` builds package `omi.flyweights.cboe.edgaequities.lastsale.asciipitch.v1_2_4`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `TradeBreakMessage` | `messages.application` | `'B'` | 12 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Last Sale Extended Message: 'Executed Shares' is a TextInteger field, which Flyweights does not read yet
- Last Sale Message: 'Executed Shares' is a TextInteger field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-edgaequities-lastsale-asciipitch-v1-2-4:build
```

