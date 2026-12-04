# Coinbase Orders Api Sbe v1.5

Generated Java Flyweights parser for Coinbase Orders Api Sbe v1.5.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Deribit](..).

## Usage

Gradle project `:flyweights-coinbase-deribit-ordersapi-sbe-v1-5` builds package `omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrderByIdRequestMessage` | `messages.application` |  | 24 |
| `CancelOrderRequestMessage` | `messages.application` |  | 24 |
| `GapFillMessage` | `messages.application` |  | 8 |
| `GetMassQuoteMmpStatusRejectMessage` | `messages.application` |  | 17 |
| `GetMassQuoteMmpStatusRequestMessage` | `messages.application` |  | 16 |
| `GetMassQuoteMmpStatusResponseMessage` | `messages.application` |  | 32 |
| `GetOrdersMmpStatusRejectMessage` | `messages.application` |  | 17 |
| `GetOrdersMmpStatusRequestMessage` | `messages.application` |  | 16 |
| `GetOrdersMmpStatusResponseMessage` | `messages.application` |  | 32 |
| `HeartbeatMessage` | `messages.application` |  | 8 |
| `LogonConfMessage` | `messages.application` |  | 6 |
| `MassCancelRequestMessage` | `messages.application` |  | 26 |
| `MassCancelResponseMessage` | `messages.application` |  | 36 |
| `MassQuoteCancelRequestMessage` | `messages.application` |  | 17 |
| `MassQuoteMmpUnfrozenMessage` | `messages.application` |  | 32 |
| `OrdersMmpUnfrozenMessage` | `messages.application` |  | 32 |
| `PositionMovedMessage` | `messages.application` |  | 52 |
| `ResendRequestMessage` | `messages.application` |  | 16 |
| `TestRequestMessage` | `messages.application` |  | 8 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Amend Order Reject Message: 'Details' is not a field of fixed width and position, which is all Flyweights reads yet
- Amend Order Request Message: two of its fields would both be read as 'exponent()' once its nested records are read in place
- Amend Order Response Message: 'Amend Order Response Message Fills Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Order Reject Message: 'Details' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Order Response Message: its layout is not one the Classes target can lay out either
- Logged Out Message: 'Reason' is not a field of fixed width and position, which is all Flyweights reads yet
- Logon Message: its layout is not one the Classes target can lay out either
- Logout Message: 'Reason' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Cancel Reject Message: 'Details' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Quote Mmp Triggered Message: 'Quantity Level' is a Float field, which Flyweights does not read yet
- Mass Quote Orders Placed Message: 'Mass Quote Orders Placed Message Orders Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Quote Reject Message: 'Details' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Quote Request Message: 'Mass Quote Request Message Quotes Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Quote Response Message: 'Mass Quote Response Message Quotes Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Reject Message: 'Details' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Request Message: two of its fields would both be read as 'exponent()' once its nested records are read in place
- New Order Response Message: its layout is not one the Classes target can lay out either
- Order Filled Message: 'Order Filled Message Fills Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Placed Message: 'Order Placed Message Fills Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Orders Canceled Message: 'Orders Canceled Message Orders Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Orders Mmp Triggered Message: 'Quantity Level' is a Float field, which Flyweights does not read yet
- Reject Message: 'Details' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-coinbase-deribit-ordersapi-sbe-v1-5:build
```

