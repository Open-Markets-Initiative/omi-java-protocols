# CME Group iLink 3 Sbe v8.6

Generated Java Flyweights parser for Cme iLink 3 Sbe v8.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BrokerTec](..).

## Usage

Gradle project `:flyweights-cme-brokertec-ilink3-sbe-v8-6` builds package `omi.flyweights.cme.brokertec.ilink3.sbe.v8_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessReject` | `messages.application` |  | 330 |
| `Establish` | `messages.application` |  | 134+ |
| `EstablishmentAck` | `messages.application` |  | 38 |
| `EstablishmentReject` | `messages.application` |  | 72 |
| `ExecutionAck` | `messages.application` |  | 101 |
| `ExecutionReportCancel` | `messages.application` |  | 222 |
| `ExecutionReportElimination` | `messages.application` |  | 210 |
| `ExecutionReportModify` | `messages.application` |  | 225 |
| `ExecutionReportNew` | `messages.application` |  | 217 |
| `ExecutionReportReject` | `messages.application` |  | 475 |
| `ExecutionReportStatus` | `messages.application` |  | 488 |
| `ExecutionReportTradeAddendumOutright` | `messages.application` |  | 228+ |
| `ExecutionReportTradeAddendumSpread` | `messages.application` |  | 196+ |
| `ExecutionReportTradeAddendumSpreadLeg` | `messages.application` |  | 202+ |
| `ExecutionReportTradeOutright` | `messages.application` |  | 282+ |
| `ExecutionReportTradeSpread` | `messages.application` |  | 239+ |
| `ExecutionReportTradeSpreadLeg` | `messages.application` |  | 225+ |
| `MassQuote` | `messages.application` |  | 95+ |
| `MassQuoteAck` | `messages.application` |  | 353+ |
| `Negotiate` | `messages.application` |  | 78+ |
| `NegotiationReject` | `messages.application` |  | 68 |
| `NegotiationResponse` | `messages.application` |  | 34+ |
| `NewOrderCross` | `messages.application` |  | 77+ |
| `NewOrderSingle` | `messages.application` |  | 124 |
| `NotApplied` | `messages.application` |  | 17 |
| `OrderCancelReject` | `messages.application` |  | 409 |
| `OrderCancelReplaceReject` | `messages.application` |  | 409 |
| `OrderCancelReplaceRequest` | `messages.application` |  | 133 |
| `OrderCancelRequest` | `messages.application` |  | 88 |
| `OrderMassActionReport` | `messages.application` |  | 117+ |
| `OrderMassActionRequest` | `messages.application` |  | 71 |
| `OrderMassStatusRequest` | `messages.application` |  | 68 |
| `OrderStatusRequest` | `messages.application` |  | 62 |
| `PartyDetailsDefinitionRequest` | `messages.application` |  | 153+ |
| `PartyDetailsDefinitionRequestAck` | `messages.application` |  | 165+ |
| `PartyDetailsListReport` | `messages.application` |  | 99+ |
| `PartyDetailsListRequest` | `messages.application` |  | 26+ |
| `QuoteCancel` | `messages.application` |  | 58+ |
| `QuoteCancelAck` | `messages.application` |  | 357+ |
| `RequestForQuote` | `messages.application` |  | 58+ |
| `RequestForQuoteAck` | `messages.application` |  | 358 |
| `Retransmission` | `messages.application` |  | 31 |
| `RetransmitReject` | `messages.application` |  | 75 |
| `RetransmitRequest` | `messages.application` |  | 30 |
| `SecurityDefinitionRequest` | `messages.application` |  | 74+ |
| `SecurityDefinitionResponse` | `messages.application` |  | 432+ |
| `Sequence` | `messages.application` |  | 14 |
| `Terminate` | `messages.application` |  | 67 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cme-brokertec-ilink3-sbe-v8-6:build
```

