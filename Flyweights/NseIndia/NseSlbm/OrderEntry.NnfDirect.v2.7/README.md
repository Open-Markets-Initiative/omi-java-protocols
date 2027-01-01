# National Stock Exchange of India Ltd Order Entry NnfDirect v2.7

Generated Java Flyweights parser for NseIndia Order Entry NnfDirect v2.7.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Securities Lending and Borrowing Market](..).

## Usage

Gradle project `:flyweights-nseindia-nseslbm-orderentry-nnfdirect-v2-7` builds package `omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BoardLotOutMessage` | `messages.application` |  | 174 |
| `BoxSignOffMessage` | `messages.application` |  | 2 |
| `BoxSignOnRequestMessage` | `messages.application` |  | 20 |
| `BoxSignOnResponseMessage` | `messages.application` |  | 12 |
| `CancelNegotiatedOrderMessage` | `messages.application` |  | 174 |
| `CancellationOfOrdersInBatchMessage` | `messages.application` |  | 174 |
| `ControlMessageToTraderMessage` | `messages.application` |  | 249 |
| `ErrorResponseMessage` | `messages.application` |  | 140 |
| `GatewayRouterRequestMessage` | `messages.application` |  | 8 |
| `GatewayRouterResponseMessage` | `messages.application` |  | 84 |
| `LogonRequestMessage` | `messages.application` |  | 172 |
| `MarketPriceConfirmationResponseMessage` | `messages.application` |  | 174 |
| `MessageDownloadDataMessage` | `messages.application` |  | 0+ |
| `MessageDownloadRequestMessage` | `messages.application` |  | 8 |
| `NegotiatedOrderEnteredByCounterPartyMessage` | `messages.application` |  | 174 |
| `NegotiatedOrderToRegularLotMessage` | `messages.application` |  | 174 |
| `OrderCancellationConfirmationResponseMessage` | `messages.application` |  | 174 |
| `OrderCancellationErrorResponseMessage` | `messages.application` |  | 174 |
| `OrderCancellationRequestMessage` | `messages.application` |  | 174 |
| `OrderCancellationResponseMessage` | `messages.application` |  | 174 |
| `OrderConfirmationResponseMessage` | `messages.application` |  | 174 |
| `OrderEntryRequestMessage` | `messages.application` |  | 174 |
| `OrderErrorResponseMessage` | `messages.application` |  | 174 |
| `OrderFreezeResponseMessage` | `messages.application` |  | 174 |
| `OrderModificationConfirmationResponseMessage` | `messages.application` |  | 174 |
| `OrderModificationErrorResponseMessage` | `messages.application` |  | 174 |
| `OrderModificationRequestMessage` | `messages.application` |  | 174 |
| `OrderModificationResponseMessage` | `messages.application` |  | 174 |
| `PartialSystemInformationResponseMessage` | `messages.application` |  | 48 |
| `SecureBoxRegistrationRequestMessage` | `messages.application` |  | 2 |
| `StopLossOrderTriggeringMessage` | `messages.application` |  | 114 |
| `SystemInformationResponseMessage` | `messages.application` |  | 48 |
| `TradeCancellationConfirmationResponseMessage` | `messages.application` |  | 114 |
| `TradeCancellationErrorMessage` | `messages.application` |  | 74 |
| `TradeCancellationRejectionMessage` | `messages.application` |  | 114 |
| `TradeCancellationRequestMessage` | `messages.application` |  | 74 |
| `TradeCancellationRequestedResponseMessage` | `messages.application` |  | 74 |
| `TradeConfirmationMessage` | `messages.application` |  | 114 |
| `TradeModificationConfirmationMessage` | `messages.application` |  | 114 |
| `TradeModificationRejectionMessage` | `messages.application` |  | 114 |
| `TradeModificationRequestMessage` | `messages.application` |  | 74 |
| `TradeModificationRequestedResponseMessage` | `messages.application` |  | 74 |
| `UpdateLocalDatabaseDataMessage` | `messages.application` |  | 0+ |
| `UpdateLocalDatabaseHeaderMessage` | `messages.application` |  | 2 |
| `UpdateLocalDatabaseRequestMessage` | `messages.application` |  | 18 |
| `UpdateLocalDatabaseTrailerMessage` | `messages.application` |  | 2 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Logon Response Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nseslbm-orderentry-nnfdirect-v2-7:build
```

