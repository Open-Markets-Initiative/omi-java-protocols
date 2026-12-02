# Brasil, Bolsa, Balcão Binary Entry Point Sbe v8.4

Generated Java Flyweights parser for B3 Binary Entry Point Sbe v8.4.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [B3 Derivatives](..).

## Usage

Gradle project `:flyweights-b3-b3derivatives-binaryentrypoint-sbe-v8-4` builds package `omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `EstablishRejectMessage` | `messages.application` |  | 26 |
| `NegotiateRejectMessage` | `messages.application` |  | 36 |
| `NotAppliedMessage` | `messages.application` |  | 8 |
| `RetransmissionMessage` | `messages.application` |  | 20 |
| `RetransmitRejectMessage` | `messages.application` |  | 13 |
| `RetransmitRequestMessage` | `messages.application` |  | 20 |
| `SequenceMessage` | `messages.application` |  | 4 |
| `TerminateMessage` | `messages.application` |  | 13 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Allocation Instruction Message: 'Inbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Allocation Report Message: 'Outbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Business Message Reject Message: 'Outbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Establish Ack Message: 'Semantic Version' is not a field of fixed width and position, which is all Flyweights reads yet
- Establish Message: 'Credentials' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Cancel Message: 'Outbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Forward Message: 'Outbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Modify Message: 'Outbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report New Message: 'Outbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Reject Message: 'Outbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Message: 'Outbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Negotiate Message: 'Credentials' is not a field of fixed width and position, which is all Flyweights reads yet
- Negotiate Response Message: 'Semantic Version' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Cross Message: 'Inbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Single Message: 'Inbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancel Replace Request Message: 'Inbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancel Request Message: 'Inbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Mass Action Report Message: 'Outbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Mass Action Request Message: 'Inbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Position Maintenance Cancel Request Message: 'Inbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Position Maintenance Report Message: 'Outbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Position Maintenance Request Message: 'Inbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Cancel Message: 'Bidirectional Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Message: 'Bidirectional Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Request Message: 'Bidirectional Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Request Reject Message: 'Bidirectional Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Status Report Message: 'Bidirectional Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Definition Request Message: 'Inbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Definition Response Message: 'Outbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Simple Modify Order Message: 'Inbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Simple New Order Message: 'Inbound Business Header' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-b3-b3derivatives-binaryentrypoint-sbe-v8-4:build
```

