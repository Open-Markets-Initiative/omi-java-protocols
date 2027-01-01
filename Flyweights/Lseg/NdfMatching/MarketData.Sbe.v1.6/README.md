# London Stock Exchange Market Data Sbe v1.6

Generated Java Flyweights parser for Lseg Market Data Sbe v1.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [LSEG NDF Matching](..).

## Usage

Gradle project `:flyweights-lseg-ndfmatching-marketdata-sbe-v1-6` builds package `omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ContextMessage` | `messages.application` |  | 29 |
| `EndOfConflationMessage` | `messages.application` |  | 10+ |
| `EstablishMessage` | `messages.application` |  | 33 |
| `FinishedSendingMessage` | `messages.application` |  | 29 |
| `HeartbeatMessage` | `messages.application` |  | 1 |
| `MarketDataRequestMessage` | `messages.application` |  | 25+ |
| `MarketDataRequestRejectionMessage` | `messages.application` |  | 10+ |
| `NegotiateMessage` | `messages.application` |  | 71 |
| `SecurityDefinitionMessage` | `messages.application` |  | 144+ |
| `SecurityDefinitionRequestMessage` | `messages.application` |  | 10 |
| `SecurityStatusMessage` | `messages.application` |  | 37 |
| `SessionRejectMessage` | `messages.application` |  | 32+ |
| `TerminateMessage` | `messages.application` |  | 24+ |
| `TopicMessage` | `messages.application` |  | 24 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Encrypted Wrap Message: 'Nonce' is a UnsignedInteger field, which Flyweights does not read yet
- Market Data Incremental Refresh Message: its layout is not one the Classes target can lay out either
- Market Data Snapshot Full Refresh Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-lseg-ndfmatching-marketdata-sbe-v1-6:build
```

