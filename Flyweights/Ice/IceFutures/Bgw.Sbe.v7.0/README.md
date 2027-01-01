# Intercontinental Exchange Binary Order Gateway Sbe v7.0

Generated Java Flyweights parser for Ice Binary Order Gateway Sbe v7.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Intercontinental Exchange Futures](..).

## Usage

Gradle project `:flyweights-ice-icefutures-bgw-sbe-v7-0` builds package `omi.flyweights.ice.icefutures.bgw.sbe.v7_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelReplaceRequestMessage` | `messages.application` |  | 333 |
| `CancelRequestMessage` | `messages.application` |  | 41 |
| `ErrorMessage` | `messages.session` |  | 129 |
| `ExecutionReportCancelMessage` | `messages.application` |  | 199 |
| `ExecutionReportModifyMessage` | `messages.application` |  | 153 |
| `ExecutionReportNewMessage` | `messages.application` |  | 133 |
| `ExecutionReportRejectMessage` | `messages.application` |  | 215 |
| `ExecutionReportSnapshotMessage` | `messages.application` |  | 380 |
| `ExecutionReportTradeMessage` | `messages.application` |  | 227 |
| `IpReportMessage` | `messages.application` |  | 108+ |
| `IpRequestMessage` | `messages.application` |  | 8+ |
| `LogonReportMessage` | `messages.session` |  | 127 |
| `LogonRequestMessage` | `messages.session` |  | 236 |
| `LogoutReportMessage` | `messages.session` |  | 124 |
| `LogoutRequestMessage` | `messages.session` |  | 20 |
| `MassQuoteReportMessage` | `messages.application` |  | 156+ |
| `MassQuoteRequestMessage` | `messages.application` |  | 78+ |
| `NewOrderCrossReportMessage` | `messages.application` |  | 145 |
| `NewOrderCrossRequestMessage` | `messages.application` |  | 183+ |
| `NewOrderRequestMessage` | `messages.application` |  | 327 |
| `NewsMessage` | `messages.application` |  | 26+ |
| `OrderMassCancelReportMessage` | `messages.application` |  | 151 |
| `OrderMassCancelRequestMessage` | `messages.application` |  | 89 |
| `QuoteCancelRequestMessage` | `messages.application` |  | 33+ |
| `QuoteReportMessage` | `messages.application` |  | 60 |
| `QuoteRequestMessage` | `messages.application` |  | 182 |
| `ResendReportMessage` | `messages.session` |  | 113 |
| `ResendRequestMessage` | `messages.session` |  | 8 |
| `SecurityDefinitionRejectMessage` | `messages.application` |  | 115 |
| `SecurityDefinitionReportMessage` | `messages.application` |  | 269+ |
| `SecurityDefinitionReportProductMessage` | `messages.application` |  | 55+ |
| `SecurityDefinitionReportStrategyMessage` | `messages.application` |  | 182+ |
| `SecurityDefinitionRequestCreateFlexMessage` | `messages.application` |  | 28 |
| `SecurityDefinitionRequestCreateStrategyMessage` | `messages.application` |  | 24+ |
| `SecurityDefinitionRequestMessage` | `messages.application` |  | 9 |
| `SequenceResetMessage` | `messages.session` |  | 5 |
| `SimpleOpenFramingHeaderMessage` | `messages.application` |  | 4 |
| `TraderLogonReportMessage` | `messages.session` |  | 128 |
| `TraderLogonRequestMessage` | `messages.session` |  | 106 |
| `TraderLogoutReportMessage` | `messages.session` |  | 124 |
| `TraderLogoutRequestMessage` | `messages.session` |  | 20 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-ice-icefutures-bgw-sbe-v7-0:build
```

