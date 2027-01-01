# Coinbase Orders Api Sbe v1.8

Generated Java Flyweights parser for Coinbase Orders Api Sbe v1.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Coinbase Derivatives](..).

## Usage

Gradle project `:flyweights-coinbase-coinbasederivatives-ordersapi-sbe-v1-8` builds package `omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrderMessage` | `messages.application` |  | 20 |
| `CancelOrderRejectMessage` | `messages.application` |  | 64 |
| `EventResendCompleteMessage` | `messages.application` |  | 12 |
| `EventResendRejectMessage` | `messages.application` |  | 64 |
| `EventResendRequestMessage` | `messages.application` |  | 24 |
| `GapFillMessage` | `messages.application` |  | 8 |
| `HeartbeatMessage` | `messages.application` |  | 8 |
| `InstrumentInfoMessage` | `messages.application` |  | 48 |
| `InstrumentInfoRequestMessage` | `messages.application` |  | 8 |
| `LastExecIdMessage` | `messages.application` |  | 24 |
| `LastExecIdRequestMessage` | `messages.application` |  | 8 |
| `LoggedOutMessage` | `messages.application` |  | 64 |
| `LogonConfMessage` | `messages.application` |  | 4 |
| `LogonMessage` | `messages.application` |  | 49 |
| `LogoutMessage` | `messages.application` |  | 64 |
| `MassCancelOrderAckMessage` | `messages.application` |  | 30 |
| `MassCancelOrderMessage` | `messages.application` |  | 23 |
| `MassCancelOrderRejectMessage` | `messages.application` |  | 48 |
| `NewIocOrderMessage` | `messages.application` |  | 37 |
| `NewOrderMessage` | `messages.application` |  | 36 |
| `ObsoleteStreamOrderMessage` | `messages.application` |  | 41 |
| `OrderCanceledMessage` | `messages.application` |  | 57 |
| `OrderEnteredMessage` | `messages.application` |  | 48 |
| `OrderFilledMessage` | `messages.application` |  | 81 |
| `OrderRejectMessage` | `messages.application` |  | 80 |
| `OrderReplacedMessage` | `messages.application` |  | 60 |
| `PingMessage` | `messages.application` |  | 17+ |
| `PongMessage` | `messages.application` |  | 26+ |
| `RejectMessage` | `messages.application` |  | 72 |
| `ReplaceOrderMessage` | `messages.application` |  | 35 |
| `ResendRequestMessage` | `messages.application` |  | 8 |
| `ResetOptionsFillProtectionAckMessage` | `messages.application` |  | 20 |
| `ResetOptionsFillProtectionMessage` | `messages.application` |  | 12 |
| `ResetOptionsFillProtectionRejectMessage` | `messages.application` |  | 48 |
| `SetAccountMessage` | `messages.application` |  | 24 |
| `SetAckMessage` | `messages.application` |  | 8 |
| `SetTraderMessage` | `messages.application` |  | 24 |
| `SpreadOrderFilledMessage` | `messages.application` |  | 97 |
| `TestRequestMessage` | `messages.application` |  | 8 |
| `UnlockTradingAckMessage` | `messages.application` |  | 20 |
| `UnlockTradingMessage` | `messages.application` |  | 9 |
| `UnlockTradingRejectMessage` | `messages.application` |  | 48 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Order Message: its layout is not one the Classes target can lay out either
- Session Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-coinbase-coinbasederivatives-ordersapi-sbe-v1-8:build
```

