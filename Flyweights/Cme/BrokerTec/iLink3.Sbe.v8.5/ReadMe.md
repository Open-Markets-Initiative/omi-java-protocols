# CME Group iLink 3 Sbe v8.5

Generated Java Flyweights parser for Cme iLink 3 Sbe v8.5.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BrokerTec](..).

## Usage

Gradle project `:flyweights-cme-brokertec-ilink3-sbe-v8-5` builds package `omi.flyweights.cme.brokertec.ilink3.sbe.v8_5`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessReject` | `messages.application` |  | 330 |
| `EstablishmentAck` | `messages.application` |  | 38 |
| `EstablishmentReject` | `messages.application` |  | 72 |
| `ExecutionAck` | `messages.application` |  | 101 |
| `ExecutionReportCancel` | `messages.application` |  | 214 |
| `ExecutionReportElimination` | `messages.application` |  | 202 |
| `ExecutionReportModify` | `messages.application` |  | 217 |
| `ExecutionReportNew` | `messages.application` |  | 209 |
| `ExecutionReportReject` | `messages.application` |  | 467 |
| `ExecutionReportStatus` | `messages.application` |  | 480 |
| `NegotiationReject` | `messages.application` |  | 68 |
| `NewOrderSingle` | `messages.application` |  | 116 |
| `NotApplied` | `messages.application` |  | 17 |
| `OrderCancelReject` | `messages.application` |  | 409 |
| `OrderCancelReplaceReject` | `messages.application` |  | 409 |
| `OrderCancelReplaceRequest` | `messages.application` |  | 125 |
| `OrderCancelRequest` | `messages.application` |  | 88 |
| `OrderMassActionRequest` | `messages.application` |  | 71 |
| `OrderMassStatusRequest` | `messages.application` |  | 68 |
| `OrderStatusRequest` | `messages.application` |  | 62 |
| `RequestForQuoteAck` | `messages.application` |  | 358 |
| `Retransmission` | `messages.application` |  | 31 |
| `RetransmitReject` | `messages.application` |  | 75 |
| `RetransmitRequest` | `messages.application` |  | 30 |
| `Sequence` | `messages.application` |  | 14 |
| `Terminate` | `messages.application` |  | 67 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Establish: 'Hmac Signature' is a Struct field, which Flyweights does not read yet
- Execution Report Trade Addendum Outright: 'Fills Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Addendum Spread: 'Fills Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Addendum Spread Leg: 'Fills Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Outright: 'Fills Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Spread: 'Fills Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Spread Leg: 'Fills Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Quote: 'Quote Entries Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Quote Ack: 'Quote Ack Entries Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Negotiate: 'Hmac Signature' is a Struct field, which Flyweights does not read yet
- Negotiation Response: 'Credentials' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Cross: 'Sides Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Mass Action Report: 'Affected Orders Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Party Details Definition Request: 'Party Details Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Party Details Definition Request Ack: 'Party Details Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Party Details List Report: 'Party Details Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Party Details List Request: 'Requesting Party Ids Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Cancel: 'Quote Cancel Entries Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Cancel Ack: 'Quote Cancel Ack Entries Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Request For Quote: 'Related Sym Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Definition Request: 'Request Legs Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Definition Response: 'Response Legs Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cme-brokertec-ilink3-sbe-v8-5:build
```

