# Investors Exchange Binary Order Entry Sbe v1.03

Generated Java Flyweights parser for Iex Binary Order Entry Sbe v1.03.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [IEX Options](..).

## Usage

Gradle project `:flyweights-iex-iexoptions-binaryorderentry-sbe-v1-03` builds package `omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ApplicationLayerRejectMessage` | `messages.application` |  | 47 |
| `BulkQuoteAckMessage` | `messages.application` |  | 32+ |
| `ExecutionReportMessage` | `messages.application` |  | 154 |
| `GatewayHeartbeatMessage` | `messages.application` |  | 3+ |
| `InstrumentRefDataMessage` | `messages.application` |  | 59 |
| `LoginRequestMessage` | `messages.application` |  | 48 |
| `LoginResponseMessage` | `messages.application` |  | 17 |
| `MarketMakerSymbolAppointmentMessage` | `messages.application` |  | 26 |
| `MassCancelAckMessage` | `messages.application` |  | 33 |
| `MassCancelRequestMessage` | `messages.application` |  | 27 |
| `MpidConfigurationAcknowledgementMessage` | `messages.application` |  | 76 |
| `NewBulkQuoteMessage` | `messages.application` |  | 33+ |
| `NewIocQuoteAckMessage` | `messages.application` |  | 51 |
| `NewOrderSingleMessage` | `messages.application` |  | 92 |
| `OrderAckMessage` | `messages.application` |  | 139 |
| `OrderCancelAckMessage` | `messages.application` |  | 55 |
| `OrderCancelReplaceRequestMessage` | `messages.application` |  | 100 |
| `OrderCancelRequestMessage` | `messages.application` |  | 24 |
| `PurgeAckMessage` | `messages.application` |  | 33+ |
| `PurgeRequestMessage` | `messages.application` |  | 28+ |
| `QuoteCanceledMessage` | `messages.application` |  | 39 |
| `QuoteRestatedMessage` | `messages.application` |  | 43 |
| `RiskActionRequestMessage` | `messages.application` |  | 20 |
| `RiskControlAcknowledgmentMessage` | `messages.application` |  | 50 |
| `RiskControlAlertMessage` | `messages.application` |  | 34 |
| `RiskLimitUpdateRequestMessage` | `messages.application` |  | 36 |
| `SequencedMessageHeaderMessage` | `messages.application` |  | 20 |
| `SessionConfigurationAcknowledgementMessage` | `messages.application` |  | 35 |
| `SubsessionJoinMessage` | `messages.application` |  | 16 |
| `SubsessionJoinResponseMessage` | `messages.application` |  | 9 |
| `SubsessionLeaveMessage` | `messages.application` |  | 8 |
| `SubsessionLeaveResponseMessage` | `messages.application` |  | 9 |
| `TerminateMessage` | `messages.application` |  | 1 |
| `TradeBustCorrectMessage` | `messages.application` |  | 86 |
| `UnderlyingRefDataMessage` | `messages.application` |  | 25 |
| `UnsolicitedModifyAckMessage` | `messages.application` |  | 67 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Client Business Message: its layout is not one the Classes target can lay out either
- Client Session Message: its layout is not one the Classes target can lay out either
- Server Business Message: its layout is not one the Classes target can lay out either
- Server Session Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-iex-iexoptions-binaryorderentry-sbe-v1-03:build
```

