# Miami International Holdings Headers Only ESesM v1.0.a

Generated Java Flyweights parser for Miax Headers Only ESesM v1.0.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Pearl Equities](..).

## Usage

Gradle project `:flyweights-miax-pearlequities-headeronly-esesm-v1-0-a` builds package `omi.flyweights.miax.pearlequities.headeronly.esesm.v1_0_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `GoodbyePacket` | `messages.session` | `'G'` | 1+ |
| `LoginRequest` | `messages.session` | `'l'` | 27+ |
| `LoginResponse` | `messages.session` | `'r'` | 1+ |
| `LogoutRequest` | `messages.session` | `'X'` | 1+ |
| `RetransmissionRequest` | `messages.session` | `'a'` | 16 |
| `SynchronizationComplete` | `messages.session` | `'c'` | 1 |
| `TestPacket` | `messages.session` | `'T'` | 0+ |
| `TradingSessionUpdate` | `messages.session` | `'u'` | 2 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-pearlequities-headeronly-esesm-v1-0-a:build
```

