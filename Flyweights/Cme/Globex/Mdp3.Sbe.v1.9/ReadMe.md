# CME Group Market Data Platform 3 Sbe v1.9

Generated Java Flyweights parser for Cme Market Data Platform 3 Sbe v1.9.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [CME Globex](..).

## Usage

Gradle project `:flyweights-cme-globex-mdp3-sbe-v1-9` builds package `omi.flyweights.cme.globex.mdp3.sbe.v1_9`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AdminLogin` | `messages.application` |  | 1 |
| `AdminLogout` | `messages.application` |  | 180 |
| `Negotiate` | `messages.application` |  | 78 |
| `NegotiationReject` | `messages.application` |  | 70 |
| `NegotiationResponse` | `messages.application` |  | 22 |
| `RequestReject` | `messages.application` |  | 105 |
| `SecurityStatus` | `messages.application` |  | 30 |
| `Terminate` | `messages.application` |  | 70 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Channel Reset: 'Channel Reset Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Data Request: 'Market Data Request Security Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Incremental Refresh Book: 'Incremental Refresh Book Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Incremental Refresh Book Legacy: 'Incremental Refresh Book Legacy Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Incremental Refresh Daily Statistics: 'Incremental Refresh Daily Statistics Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Incremental Refresh Daily Statistics Legacy: 'Incremental Refresh Daily Statistics Legacy Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Incremental Refresh Limits Banding: 'Incremental Refresh Limits Banding Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Incremental Refresh Limits Banding Legacy: 'Incremental Refresh Limits Banding Legacy Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Incremental Refresh Order Book: 'Incremental Refresh Order Book Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Incremental Refresh Order Book Legacy: 'Incremental Refresh Order Book Legacy Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Incremental Refresh Session Statistics: 'Incremental Refresh Session Statistics Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Incremental Refresh Session Statistics Legacy: 'Incremental Refresh Session Statistics Legacy Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Incremental Refresh Trade Summary: 'Incremental Refresh Trade Summary Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Incremental Refresh Trade Summary Legacy: 'Incremental Refresh Trade Summary Legacy Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Incremental Refresh Volume: 'Incremental Refresh Volume Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Instrument Definition Future: 'Maturity Month Year' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Instrument Definition Future Legacy: 'Maturity Month Year' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Instrument Definition Option: 'Maturity Month Year' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Instrument Definition Option Legacy: 'Maturity Month Year' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Instrument Definition Spread: 'Maturity Month Year' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Instrument Definition Spread Legacy: 'Maturity Month Year' is not a field of fixed width and position, which is all Flyweights reads yet
- Mdpsessionmgmt Message: its layout is not one the Classes target can lay out either
- Mktdata Message: its layout is not one the Classes target can lay out either
- Quote Request: 'Related Sym Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Request Ack: 'Request Ack Security Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Security List Request: 'Security List Request Security Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Status Request: 'Security Status Request Security Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Snapshot Full Refresh: 'Snapshot Full Refresh Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Snapshot Full Refresh Legacy: 'Snapshot Full Refresh Legacy Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Snapshot Full Refresh Order Book: 'Snapshot Full Refresh Order Book Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Snapshot Full Refresh Order Book Legacy: 'Snapshot Full Refresh Order Book Legacy Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cme-globex-mdp3-sbe-v1-9:build
```

