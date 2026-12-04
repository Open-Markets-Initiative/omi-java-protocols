# Brasil, Bolsa, Balcão Binary Entry Point Sbe v7.1

Generated Java Flyweights parser for B3 Binary Entry Point Sbe v7.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [B3 Derivatives](..).

## Usage

Gradle project `:flyweights-b3-b3derivatives-binaryentrypoint-sbe-v7-1` builds package `omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AllocationReportMessage` | `messages.application` |  | 84 |
| `EstablishAckMessage` | `messages.application` |  | 36 |
| `EstablishRejectMessage` | `messages.application` |  | 26 |
| `NegotiateRejectMessage` | `messages.application` |  | 36 |
| `NegotiateResponseMessage` | `messages.application` |  | 24 |
| `NotAppliedMessage` | `messages.application` |  | 8 |
| `OrderMassActionRequestMessage` | `messages.application` |  | 54 |
| `PositionMaintenanceCancelRequestMessage` | `messages.application` |  | 65 |
| `RetransmissionMessage` | `messages.application` |  | 20 |
| `RetransmitRejectMessage` | `messages.application` |  | 13 |
| `RetransmitRequestMessage` | `messages.application` |  | 20 |
| `SecurityDefinitionResponseMessage` | `messages.application` |  | 83 |
| `SequenceMessage` | `messages.application` |  | 4 |
| `TerminateMessage` | `messages.application` |  | 13 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Allocation Instruction Message: 'Desk Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Business Message Reject Message: 'Memo' is not a field of fixed width and position, which is all Flyweights reads yet
- Establish Message: 'Credentials' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Cancel Message: 'Desk Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Forward Message: 'Desk Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Modify Message: 'Desk Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report New Message: 'Desk Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Reject Message: 'Desk Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Message: 'Desk Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Negotiate Message: 'Credentials' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Cross Message: 'Cross Sides Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Single Message: 'Deprecated Investor Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancel Replace Request Message: 'Deprecated Investor Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancel Request Message: 'Desk Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Mass Action Report Message: 'Comp Ids Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Position Maintenance Report Message: 'Positions Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Position Maintenance Request Message: 'Desk Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Cancel Message: 'Quote Req Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Message: 'Quote Req Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Request Message: 'Sides Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Request Reject Message: 'Sides Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Status Report Message: 'Quote Req Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Definition Request Message: 'Legs Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Simple Modify Order Message: 'Deprecated Investor Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Simple New Order Message: 'Deprecated Investor Id' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-b3-b3derivatives-binaryentrypoint-sbe-v7-1:build
```

