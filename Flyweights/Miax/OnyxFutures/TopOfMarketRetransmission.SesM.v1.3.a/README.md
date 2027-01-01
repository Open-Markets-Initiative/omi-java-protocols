# Miami International Holdings Top Of Market Retransmission SesM v1.3.a

Generated Java Flyweights parser for Miax Top Of Market Retransmission SesM v1.3.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Futures Onyx](..).

## Usage

Gradle project `:flyweights-miax-onyxfutures-topofmarketretransmission-sesm-v1-3-a` builds package `omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BestBidAndOfferMessage` | `messages.application` | `'\u000F'` | 36 |
| `ComplexInstrumentDefinitionDeprecatedMessage` | `messages.application` | `'\u0002'` | 84+ |
| `ComplexInstrumentDefinitionMessage` | `messages.application` | `'\u0011'` | 156+ |
| `InstrumentTradingStatusNotificationMessage` | `messages.application` | `'\u0004'` | 14 |
| `LastSaleMessage` | `messages.application` | `'\u0010'` | 45 |
| `SimpleInstrumentDefinitionMessage` | `messages.application` | `'\u0001'` | 138 |
| `SystemStateMessage` | `messages.application` | `'\u0003'` | 18 |
| `TradeCancelMessage` | `messages.application` | `'\u000E'` | 36 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-onyxfutures-topofmarketretransmission-sesm-v1-3-a:build
```

