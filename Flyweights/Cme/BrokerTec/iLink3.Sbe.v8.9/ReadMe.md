# CME Group iLink 3 Sbe v8.9

Generated Java Flyweights parser for Cme iLink 3 Sbe v8.9.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BrokerTec](..).

## Usage

Gradle project `:flyweights-cme-brokertec-ilink3-sbe-v8-9` builds package `omi.flyweights.cme.brokertec.ilink3.sbe.v8_9`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessReject` | `messages.application` |  | 330 |
| `EstablishmentAck` | `messages.application` |  | 39 |
| `EstablishmentReject` | `messages.application` |  | 73 |
| `ExecutionAck` | `messages.application` |  | 101 |
| `ExecutionReportCancel` | `messages.application` |  | 247 |
| `ExecutionReportElimination` | `messages.application` |  | 219 |
| `ExecutionReportModify` | `messages.application` |  | 226 |
| `ExecutionReportNew` | `messages.application` |  | 226 |
| `ExecutionReportReject` | `messages.application` |  | 483 |
| `ExecutionReportStatus` | `messages.application` |  | 513 |
| `NegotiationReject` | `messages.application` |  | 69 |
| `NewOrderSingle` | `messages.application` |  | 132 |
| `NotApplied` | `messages.application` |  | 17 |
| `OrderCancelReject` | `messages.application` |  | 409 |
| `OrderCancelReplaceReject` | `messages.application` |  | 409 |
| `OrderCancelReplaceRequest` | `messages.application` |  | 133 |
| `OrderCancelRequest` | `messages.application` |  | 96 |
| `OrderMassActionRequest` | `messages.application` |  | 79 |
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
- Execution Report Trade Addendum Outright: 'Calculated Ccy Last Qty' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Addendum Spread: 'Fills Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Addendum Spread Leg: 'Calculated Ccy Last Qty' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Outright: 'Calculated Ccy Last Qty' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Spread: 'Fills Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Spread Leg: 'Volatility' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Quote: 'Quote Entries Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Quote Ack: 'Quote Ack Entries Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Quote Request: 'Mass Quote Request Entries Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Quote Response: 'Mass Quote Response Entries Groups' is not a field of fixed width and position, which is all Flyweights reads yet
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
- Quote Cancel By Group: 'Quote Cancel By Group Entries Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Cancel By Instrument: 'Quote Cancel By Instrument Entries Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Cancel By Set: 'Quote Cancel By Set Entries Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Request For Cross: 'Sides Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Request For Quote: 'Related Sym Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Definition Request: 'Request Legs Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Definition Response: 'Maturity Month Year' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cme-brokertec-ilink3-sbe-v8-9:build
```

