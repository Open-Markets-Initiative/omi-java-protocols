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
| `LogonMessage` | `messages.application` | `'L'` | 17 |
| `LogonRejectedMessage` | `messages.application` | `'J'` | 1 |
| `TradingStatusMessage` | `messages.application` | `'t'` | 12 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Expanded Ask Update Message: 'Ask Price Long' is a TextDecimal field, which Flyweights does not read yet
- Expanded Bid Update Message: 'Bid Price Long' is a TextDecimal field, which Flyweights does not read yet
- Expanded Spin Message: 'Timestamp' is a TextInteger field, which Flyweights does not read yet
- Expanded Trade Message: 'Last Price Long' is a TextDecimal field, which Flyweights does not read yet
- Expanded Two Sided Update Message: 'Bid Price Long' is a TextDecimal field, which Flyweights does not read yet
- Extended Ask Update Message: 'Ask Price Extended' is a TextDecimal field, which Flyweights does not read yet
- Extended Bid Update Message: 'Bid Price Extended' is a TextDecimal field, which Flyweights does not read yet
- Extended Spin Message: 'Timestamp' is a TextInteger field, which Flyweights does not read yet
- Extended Trade Message: 'Last Price Extended' is a TextDecimal field, which Flyweights does not read yet
- Extended Two Sided Update Message: 'Bid Price Extended' is a TextDecimal field, which Flyweights does not read yet
- Long Ask Update Message: 'Ask Price Long' is a TextDecimal field, which Flyweights does not read yet
- Long Bid Update Message: 'Bid Price Long' is a TextDecimal field, which Flyweights does not read yet
- Long Trade Message: 'Last Price Long' is a TextDecimal field, which Flyweights does not read yet
- Long Two Sided Update Message: 'Bid Price Long' is a TextDecimal field, which Flyweights does not read yet
- Milliseconds Message: 'Milliseconds' is a TextInteger field, which Flyweights does not read yet
- Seconds Message: 'Seconds' is a TextInteger field, which Flyweights does not read yet
- Short Ask Update Message: 'Ask Price Short' is a TextDecimal field, which Flyweights does not read yet
- Short Bid Update Message: 'Bid Price Short' is a TextDecimal field, which Flyweights does not read yet
- Short Trade Message: 'Last Price Short' is a TextDecimal field, which Flyweights does not read yet
- Short Two Sided Update Message: 'Bid Price Short' is a TextDecimal field, which Flyweights does not read yet
- Time Reference Message: 'Timestamp' is a TextInteger field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-edgxequities-top-asciipitch-v1-3-10:build
```

