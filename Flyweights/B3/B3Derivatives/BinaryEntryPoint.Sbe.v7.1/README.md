# Brasil, Bolsa, Balcão Binary Entry Point Sbe v7.1

Generated Java Flyweights parser for B3 Binary Entry Point Sbe v7.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [B3 Derivatives](..).

## Usage

Gradle project `:flyweights-b3-b3derivatives-binaryentrypoint-sbe-v7-1` builds package `omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AllocationInstructionMessage` | `messages.application` |  | 88+ |
| `AllocationReportMessage` | `messages.application` |  | 84 |
| `BusinessMessageRejectMessage` | `messages.application` |  | 38+ |
| `EstablishAckMessage` | `messages.application` |  | 36 |
| `EstablishMessage` | `messages.application` |  | 43+ |
| `EstablishRejectMessage` | `messages.application` |  | 26 |
| `ExecutionReportCancelMessage` | `messages.application` |  | 158+ |
| `ExecutionReportForwardMessage` | `messages.application` |  | 154+ |
| `ExecutionReportModifyMessage` | `messages.application` |  | 162+ |
| `ExecutionReportNewMessage` | `messages.application` |  | 146+ |
| `ExecutionReportRejectMessage` | `messages.application` |  | 141+ |
| `ExecutionReportTradeMessage` | `messages.application` |  | 156+ |
| `NegotiateMessage` | `messages.application` |  | 32+ |
| `NegotiateRejectMessage` | `messages.application` |  | 36 |
| `NegotiateResponseMessage` | `messages.application` |  | 24 |
| `NewOrderCrossMessage` | `messages.application` |  | 79+ |
| `NewOrderSingleMessage` | `messages.application` |  | 131+ |
| `NotAppliedMessage` | `messages.application` |  | 8 |
| `OrderCancelReplaceRequestMessage` | `messages.application` |  | 147+ |
| `OrderCancelRequestMessage` | `messages.application` |  | 78+ |
| `OrderMassActionReportMessage` | `messages.application` |  | 76+ |
| `OrderMassActionRequestMessage` | `messages.application` |  | 54 |
| `PositionMaintenanceCancelRequestMessage` | `messages.application` |  | 65 |
| `PositionMaintenanceReportMessage` | `messages.application` |  | 101+ |
| `PositionMaintenanceRequestMessage` | `messages.application` |  | 75+ |
| `QuoteCancelMessage` | `messages.application` |  | 63+ |
| `QuoteMessage` | `messages.application` |  | 100+ |
| `QuoteRequestMessage` | `messages.application` |  | 106+ |
| `QuoteRequestRejectMessage` | `messages.application` |  | 110+ |
| `QuoteStatusReportMessage` | `messages.application` |  | 115+ |
| `RetransmissionMessage` | `messages.application` |  | 20 |
| `RetransmitRejectMessage` | `messages.application` |  | 13 |
| `RetransmitRequestMessage` | `messages.application` |  | 20 |
| `SecurityDefinitionRequestMessage` | `messages.application` |  | 44+ |
| `SecurityDefinitionResponseMessage` | `messages.application` |  | 83 |
| `SequenceMessage` | `messages.application` |  | 4 |
| `SimpleModifyOrderMessage` | `messages.application` |  | 103+ |
| `SimpleNewOrderMessage` | `messages.application` |  | 87+ |
| `TerminateMessage` | `messages.application` |  | 13 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-b3-b3derivatives-binaryentrypoint-sbe-v7-1:build
```

