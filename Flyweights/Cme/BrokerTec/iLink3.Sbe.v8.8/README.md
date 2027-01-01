# CME Group iLink 3 Sbe v8.8

Generated Java Flyweights parser for Cme iLink 3 Sbe v8.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BrokerTec](..).

## Usage

Gradle project `:flyweights-cme-brokertec-ilink3-sbe-v8-8` builds package `omi.flyweights.cme.brokertec.ilink3.sbe.v8_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessReject` | `messages.application` |  | 330 |
| `Establish` | `messages.application` |  | 134+ |
| `EstablishmentAck` | `messages.application` |  | 38 |
| `EstablishmentReject` | `messages.application` |  | 72 |
| `ExecutionAck` | `messages.application` |  | 101 |
| `ExecutionReportCancel` | `messages.application` |  | 247 |
| `ExecutionReportElimination` | `messages.application` |  | 219 |
| `ExecutionReportModify` | `messages.application` |  | 226 |
| `ExecutionReportNew` | `messages.application` |  | 226 |
| `ExecutionReportReject` | `messages.application` |  | 483 |
| `ExecutionReportStatus` | `messages.application` |  | 513 |
| `ExecutionReportTradeAddendumOutright` | `messages.application` |  | 228+ |
| `ExecutionReportTradeAddendumSpread` | `messages.application` |  | 196+ |
| `ExecutionReportTradeAddendumSpreadLeg` | `messages.application` |  | 202+ |
| `ExecutionReportTradeOutright` | `messages.application` |  | 299+ |
| `ExecutionReportTradeSpread` | `messages.application` |  | 239+ |
| `ExecutionReportTradeSpreadLeg` | `messages.application` |  | 225+ |
| `MassQuote` | `messages.application` |  | 126+ |
| `MassQuoteAck` | `messages.application` |  | 354+ |
| `Negotiate` | `messages.application` |  | 78+ |
| `NegotiationReject` | `messages.application` |  | 68 |
| `NegotiationResponse` | `messages.application` |  | 34+ |
| `NewOrderCross` | `messages.application` |  | 77+ |
| `NewOrderSingle` | `messages.application` |  | 132 |
| `NotApplied` | `messages.application` |  | 17 |
| `OrderCancelReject` | `messages.application` |  | 409 |
| `OrderCancelReplaceReject` | `messages.application` |  | 409 |
| `OrderCancelReplaceRequest` | `messages.application` |  | 133 |
| `OrderCancelRequest` | `messages.application` |  | 96 |
| `OrderMassActionReport` | `messages.application` |  | 133+ |
| `OrderMassActionRequest` | `messages.application` |  | 79 |
| `OrderMassStatusRequest` | `messages.application` |  | 68 |
| `OrderStatusRequest` | `messages.application` |  | 62 |
| `PartyDetailsDefinitionRequest` | `messages.application` |  | 153+ |
| `PartyDetailsDefinitionRequestAck` | `messages.application` |  | 165+ |
| `PartyDetailsListReport` | `messages.application` |  | 99+ |
| `PartyDetailsListRequest` | `messages.application` |  | 26+ |
| `QuoteCancel` | `messages.application` |  | 67+ |
| `QuoteCancelAck` | `messages.application` |  | 374+ |
| `RequestForQuote` | `messages.application` |  | 58+ |
| `RequestForQuoteAck` | `messages.application` |  | 358 |
| `Retransmission` | `messages.application` |  | 31 |
| `RetransmitReject` | `messages.application` |  | 75 |
| `RetransmitRequest` | `messages.application` |  | 30 |
| `SecurityDefinitionRequest` | `messages.application` |  | 78+ |
| `SecurityDefinitionResponse` | `messages.application` |  | 436+ |
| `Sequence` | `messages.application` |  | 14 |
| `Terminate` | `messages.application` |  | 67 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cme-brokertec-ilink3-sbe-v8-8:build
```

