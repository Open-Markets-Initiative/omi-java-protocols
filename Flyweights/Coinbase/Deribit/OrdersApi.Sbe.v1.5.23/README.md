# Coinbase Orders Api Sbe v1.5.23

Generated Java Flyweights parser for Coinbase Orders Api Sbe v1.5.23.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Deribit](..).

## Usage

Gradle project `:flyweights-coinbase-deribit-ordersapi-sbe-v1-5-23` builds package `omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AmendOrderRejectMessage` | `messages.application` |  | 50+ |
| `AmendOrderRequestMessage` | `messages.application` |  | 52 |
| `AmendOrderResponseMessage` | `messages.application` |  | 101+ |
| `CancelOrderByIdRequestMessage` | `messages.application` |  | 24 |
| `CancelOrderRejectMessage` | `messages.application` |  | 50+ |
| `CancelOrderRequestMessage` | `messages.application` |  | 24 |
| `GapFillMessage` | `messages.application` |  | 8 |
| `GetMassQuoteMmpStatusRejectMessage` | `messages.application` |  | 17 |
| `GetMassQuoteMmpStatusRequestMessage` | `messages.application` |  | 16 |
| `GetMassQuoteMmpStatusResponseMessage` | `messages.application` |  | 32 |
| `GetOrdersMmpStatusRejectMessage` | `messages.application` |  | 17 |
| `GetOrdersMmpStatusRequestMessage` | `messages.application` |  | 16 |
| `GetOrdersMmpStatusResponseMessage` | `messages.application` |  | 32 |
| `HeartbeatMessage` | `messages.application` |  | 8 |
| `LoggedOutMessage` | `messages.application` |  | 1+ |
| `LogonConfMessage` | `messages.application` |  | 6 |
| `LogoutMessage` | `messages.application` |  | 1+ |
| `MassCancelRejectMessage` | `messages.application` |  | 26+ |
| `MassCancelRequestMessage` | `messages.application` |  | 26 |
| `MassCancelResponseMessage` | `messages.application` |  | 36 |
| `MassQuoteCancelRequestMessage` | `messages.application` |  | 17 |
| `MassQuoteMmpTriggeredMessage` | `messages.application` |  | 57 |
| `MassQuoteMmpUnfrozenMessage` | `messages.application` |  | 32 |
| `MassQuoteOrdersPlacedMessage` | `messages.application` |  | 36+ |
| `MassQuoteRejectMessage` | `messages.application` |  | 42+ |
| `MassQuoteRequestMessage` | `messages.application` |  | 37+ |
| `MassQuoteResponseMessage` | `messages.application` |  | 64+ |
| `NewOrderRejectMessage` | `messages.application` |  | 50+ |
| `NewOrderRequestMessage` | `messages.application` |  | 63 |
| `OrderFilledMessage` | `messages.application` |  | 24+ |
| `OrderPlacedMessage` | `messages.application` |  | 96+ |
| `OrdersCanceledMessage` | `messages.application` |  | 21+ |
| `OrdersMmpTriggeredMessage` | `messages.application` |  | 57 |
| `OrdersMmpUnfrozenMessage` | `messages.application` |  | 32 |
| `PositionMovedMessage` | `messages.application` |  | 52 |
| `RejectMessage` | `messages.application` |  | 10+ |
| `ResendRequestMessage` | `messages.application` |  | 16 |
| `TestRequestMessage` | `messages.application` |  | 8 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Cancel Order Response Message: its layout is not one the Classes target can lay out either
- Logon Message: its layout is not one the Classes target can lay out either
- New Order Response Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-coinbase-deribit-ordersapi-sbe-v1-5-23:build
```

