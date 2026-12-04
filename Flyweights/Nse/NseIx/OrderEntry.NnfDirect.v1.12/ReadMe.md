# National Stock Exchange of India Ltd Order Entry NnfDirect v1.12

Generated Java Flyweights parser for Nse Order Entry NnfDirect v1.12.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE International Exchange](..).

## Usage

Gradle project `:flyweights-nse-nseix-orderentry-nnfdirect-v1-12` builds package `omi.flyweights.nse.nseix.orderentry.nnfdirect.v1_12`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BoxSignOffMessage` | `messages.application` |  | 2 |
| `BoxSignOnRequestInMessage` | `messages.application` |  | 20 |
| `BoxSignOnRequestOutMessage` | `messages.application` |  | 12 |
| `CollateralUserStatusChangeRequestMessage` | `messages.application` |  | 12 |
| `CollateralUserStatusChangeResponseMessage` | `messages.application` |  | 6 |
| `ContingencyBroadcastMessage` | `messages.application` |  | 204 |
| `ControlMessageToTraderMessage` | `messages.application` |  | 250 |
| `GatewayRouterRequestMessage` | `messages.application` |  | 8 |
| `GatewayRouterResponseMessage` | `messages.application` |  | 84 |
| `NltOrderInquiryRequestMessage` | `messages.application` |  | 6 |
| `NltOrderMessageToTraderMessage` | `messages.application` |  | 276 |
| `ResetUserPasswordMessage` | `messages.application` |  | 18 |
| `ResetUserPasswordResponseMessage` | `messages.application` |  | 18 |
| `SecureBoxRegistrationRequestInMessage` | `messages.application` |  | 2 |
| `SignOffRequestOutMessage` | `messages.application` |  | 150 |
| `SystemInformationInMessage` | `messages.application` |  | 4 |
| `TradeInquiryMessage` | `messages.application` |  | 194 |
| `TradeInquiryResponseMessage` | `messages.application` |  | 194 |
| `UpdateLocalDatabaseHeaderMessage` | `messages.application` |  | 2 |
| `UpdateLocalDatabaseTrailerMessage` | `messages.application` |  | 2 |
| `UserAddressUnlockApproveMessage` | `messages.application` |  | 40 |
| `UserAddressUnlockConfirmMessage` | `messages.application` |  | 40 |
| `UserAddressUnlockRequestMessage` | `messages.application` |  | 74 |
| `UserTradeModifyCancelStatusChangeRequestMessage` | `messages.application` |  | 12 |
| `UserTradeModifyCancelStatusChangeResponseMessage` | `messages.application` |  | 6 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Branch Order Value Limit Update Request Message: 'Branch Order Value Limit Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Branch Order Value Limit Update Response Message: its layout is not one the Classes target can lay out either
- Dealer Limit Update Message: 'Ord Qty Buff' is a Float field, which Flyweights does not read yet
- Download Request Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Giveup Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Kill Switch Request Message: its layout is not one the Classes target can lay out either
- Market Statistics Report Message: its layout is not one the Classes target can lay out either
- Mba Inquiry Request Message: 'Total Value' is a Float field, which Flyweights does not read yet
- Mba Inquiry Response Message: 'Total Value' is a Float field, which Flyweights does not read yet
- Message Record Message: its layout is not one the Classes target can lay out either
- Nlt Order Inquiry Response Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Normal Order Limit Update Message: 'Order Qty Limit' is a Float field, which Flyweights does not read yet
- Order Cancellation Confirmation Message: its layout is not one the Classes target can lay out either
- Order Cancellation Request Message: its layout is not one the Classes target can lay out either
- Order Confirmation Message: its layout is not one the Classes target can lay out either
- Order Entry Request Message: its layout is not one the Classes target can lay out either
- Order Modification Confirmation Message: its layout is not one the Classes target can lay out either
- Order Modification Request Message: its layout is not one the Classes target can lay out either
- Order Response Message: its layout is not one the Classes target can lay out either
- Price Modification Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Sign On Request In Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Sign On Request Out Message: its layout is not one the Classes target can lay out either
- Spread Bhavcopy Message: its layout is not one the Classes target can lay out either
- Spread Order Entry Request Message: 'Spread Order Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Spread Order Limit Update Message: 'Spd Ord Qty Buff' is a Float field, which Flyweights does not read yet
- Spread Order Response Message: 'Spread Order Body' is not a field of fixed width and position, which is all Flyweights reads yet
- System Information Out Message: two of its fields would both be read as 'normal()' once its nested records are read in place
- Trade Confirmation Message: its layout is not one the Classes target can lay out either
- Update Local Database Data Message: its layout is not one the Classes target can lay out either
- Update Local Database In Message: two of its fields would both be read as 'normal()' once its nested records are read in place
- User Order Limit Update Message: its layout is not one the Classes target can lay out either
- User Order Value Limit Update Message: 'User Order Value Limit Body' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nse-nseix-orderentry-nnfdirect-v1-12:build
```

