# London Stock Exchange Market Data Sbe v1.6

Generated Java Flyweights parser for Lseg Market Data Sbe v1.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [LSEG NDF Matching](..).

## Usage

Gradle project `:flyweights-lseg-ndfmatching-marketdata-sbe-v1-6` builds package `omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ContextMessage` | `messages.application` |  | 29 |
| `EstablishMessage` | `messages.application` |  | 33 |
| `FinishedSendingMessage` | `messages.application` |  | 29 |
| `HeartbeatMessage` | `messages.application` |  | 1 |
| `NegotiateMessage` | `messages.application` |  | 71 |
| `SecurityDefinitionRequestMessage` | `messages.application` |  | 10 |
| `SecurityStatusMessage` | `messages.application` |  | 37 |
| `TopicMessage` | `messages.application` |  | 24 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Encrypted Wrap Message: 'Nonce' is a UnsignedInteger field, which Flyweights does not read yet
- End Of Conflation Message: 'Decryption Key' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Data Incremental Refresh Message: its layout is not one the Classes target can lay out either
- Market Data Request Message: 'Market Data Request Message M D Entry Type Grp Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Data Request Rejection Message: 'Md Req Rej Reason' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Data Snapshot Full Refresh Message: its layout is not one the Classes target can lay out either
- Security Definition Message: 'Security Definition Message Rate Precision Grp Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Session Reject Message: 'Reason' is not a field of fixed width and position, which is all Flyweights reads yet
- Terminate Message: 'Reason' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-lseg-ndfmatching-marketdata-sbe-v1-6:build
```

