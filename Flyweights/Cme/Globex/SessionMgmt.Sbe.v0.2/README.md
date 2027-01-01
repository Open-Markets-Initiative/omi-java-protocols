# CME Group Session Management Sbe v0.2

Generated Java Flyweights parser for Cme Session Management Sbe v0.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [CME Globex](..).

## Usage

Gradle project `:flyweights-cme-globex-sessionmgmt-sbe-v0-2` builds package `omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `MarketDataRequest` | `messages.application` |  | 11+ |
| `Negotiate` | `messages.application` |  | 78 |
| `NegotiationReject` | `messages.application` |  | 70 |
| `NegotiationResponse` | `messages.application` |  | 22 |
| `RequestAck` | `messages.application` |  | 12+ |
| `RequestReject` | `messages.application` |  | 105 |
| `SecurityListRequest` | `messages.application` |  | 11+ |
| `SecurityStatusRequest` | `messages.application` |  | 11+ |
| `Terminate` | `messages.application` |  | 70 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cme-globex-sessionmgmt-sbe-v0-2:build
```

