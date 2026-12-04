# National Stock Exchange of India Ltd Order Entry NnfDirect v2.7

Generated Java Flyweights parser for Nse Order Entry NnfDirect v2.7.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Securities Lending and Borrowing Market](..).

## Usage

Gradle project `:flyweights-nse-nseslbm-orderentry-nnfdirect-v2-7` builds package `omi.flyweights.nse.nseslbm.orderentry.nnfdirect.v2_7`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BoxSignOffMessage` | `messages.application` |  | 2 |
| `BoxSignOnRequestMessage` | `messages.application` |  | 20 |
| `BoxSignOnResponseMessage` | `messages.application` |  | 12 |
| `ControlMessageToTraderMessage` | `messages.application` |  | 249 |
| `ErrorResponseMessage` | `messages.application` |  | 140 |
| `GatewayRouterRequestMessage` | `messages.application` |  | 8 |
| `GatewayRouterResponseMessage` | `messages.application` |  | 84 |
| `PartialSystemInformationResponseMessage` | `messages.application` |  | 48 |
| `SecureBoxRegistrationRequestMessage` | `messages.application` |  | 2 |
| `SystemInformationResponseMessage` | `messages.application` |  | 48 |
| `TradeCancellationErrorMessage` | `messages.application` |  | 74 |
| `TradeCancellationRequestMessage` | `messages.application` |  | 74 |
| `TradeCancellationRequestedResponseMessage` | `messages.application` |  | 74 |
| `TradeModificationRequestMessage` | `messages.application` |  | 74 |
| `TradeModificationRequestedResponseMessage` | `messages.application` |  | 74 |
| `UpdateLocalDatabaseHeaderMessage` | `messages.application` |  | 2 |
| `UpdateLocalDatabaseRequestMessage` | `messages.application` |  | 18 |
| `UpdateLocalDatabaseTrailerMessage` | `messages.application` |  | 2 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Board Lot Out Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Cancel Negotiated Order Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Cancellation Of Orders In Batch Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Logon Request Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Logon Response Message: its layout is not one the Classes target can lay out either
- Market Price Confirmation Response Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Message Download Data Message: 'Data' is not a field of fixed width and position, which is all Flyweights reads yet
- Message Download Request Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Negotiated Order Entered By Counter Party Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Negotiated Order To Regular Lot Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Cancellation Confirmation Response Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Cancellation Error Response Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Cancellation Request Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Cancellation Response Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Confirmation Response Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Entry Request Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Error Response Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Freeze Response Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Modification Confirmation Response Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Modification Error Response Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Modification Request Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Modification Response Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Stop Loss Order Triggering Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Cancellation Confirmation Response Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Cancellation Rejection Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Confirmation Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Modification Confirmation Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Modification Rejection Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Update Local Database Data Message: 'Data' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nse-nseslbm-orderentry-nnfdirect-v2-7:build
```

