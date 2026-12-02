# CME Group Session Management Sbe v0.2

Generated Java Flyweights parser for Cme Session Management Sbe v0.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [CME Globex](..).

## Usage

Gradle project `:flyweights-cme-globex-sessionmgmt-sbe-v0-2` builds package `omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `Negotiate` | `messages.application` |  | 78 |
| `NegotiationReject` | `messages.application` |  | 70 |
| `NegotiationResponse` | `messages.application` |  | 22 |
| `RequestReject` | `messages.application` |  | 105 |
| `Terminate` | `messages.application` |  | 70 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Market Data Request: 'Market Data Request Security Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Request Ack: 'Request Ack Security Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Security List Request: 'Security List Request Security Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Status Request: 'Security Status Request Security Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cme-globex-sessionmgmt-sbe-v0-2:build
```

