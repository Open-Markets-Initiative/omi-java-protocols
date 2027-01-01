# National Stock Exchange of India Ltd Order Entry NnfDirect v1.12

Generated Java Flyweights parser for NseIndia Order Entry NnfDirect v1.12.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE International Exchange](..).

## Usage

Gradle project `:flyweights-nseindia-nseix-orderentry-nnfdirect-v1-12` builds package `omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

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
| `DealerLimitUpdateMessage` | `messages.application` |  | 26 |
| `DownloadRequestMessage` | `messages.application` |  | 8 |
| `GatewayRouterRequestMessage` | `messages.application` |  | 8 |
| `GatewayRouterResponseMessage` | `messages.application` |  | 84 |
| `GiveupConfirmationMessage` | `messages.application` |  | 82 |
| `MbaInquiryRequestMessage` | `messages.application` |  | 24 |
| `MbaInquiryResponseMessage` | `messages.application` |  | 32 |
| `NltOrderInquiryRequestMessage` | `messages.application` |  | 6 |
| `NltOrderInquiryResponseMessage` | `messages.application` |  | 38 |
| `NltOrderMessageToTraderMessage` | `messages.application` |  | 276 |
| `NormalOrderLimitUpdateMessage` | `messages.application` |  | 26 |
| `PriceModificationMessage` | `messages.application` |  | 66 |
| `ResetUserPasswordMessage` | `messages.application` |  | 18 |
| `ResetUserPasswordResponseMessage` | `messages.application` |  | 18 |
| `SecureBoxRegistrationRequestInMessage` | `messages.application` |  | 2 |
| `SignOffRequestOutMessage` | `messages.application` |  | 150 |
| `SignOnRequestInMessage` | `messages.application` |  | 174 |
| `SpreadOrderLimitUpdateMessage` | `messages.application` |  | 26 |
| `SystemInformationInMessage` | `messages.application` |  | 4 |
| `SystemInformationOutMessage` | `messages.application` |  | 66 |
| `TradeInquiryMessage` | `messages.application` |  | 194 |
| `TradeInquiryResponseMessage` | `messages.application` |  | 194 |
| `UpdateLocalDatabaseHeaderMessage` | `messages.application` |  | 2 |
| `UpdateLocalDatabaseInMessage` | `messages.application` |  | 42 |
| `UpdateLocalDatabaseTrailerMessage` | `messages.application` |  | 2 |
| `UserAddressUnlockApproveMessage` | `messages.application` |  | 40 |
| `UserAddressUnlockConfirmMessage` | `messages.application` |  | 40 |
| `UserAddressUnlockRequestMessage` | `messages.application` |  | 74 |
| `UserTradeModifyCancelStatusChangeRequestMessage` | `messages.application` |  | 12 |
| `UserTradeModifyCancelStatusChangeResponseMessage` | `messages.application` |  | 6 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Branch Order Value Limit Update Request Message: 'Branch Limits' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Branch Order Value Limit Update Response Message: its layout is not one the Classes target can lay out either
- Kill Switch Request Message: 'Order Entry Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Statistics Report Message: 'Report Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Message Record Message: its layout is not one the Classes target can lay out either
- Order Cancellation Confirmation Message: its layout is not one the Classes target can lay out either
- Order Cancellation Request Message: 'Order Entry Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Confirmation Message: 'Order Entry Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Entry Request Message: 'Order Entry Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Modification Confirmation Message: 'Order Entry Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Modification Request Message: 'Order Entry Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Response Message: 'Order Entry Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Sign On Request Out Message: its layout is not one the Classes target can lay out either
- Spread Bhavcopy Message: 'Spread Report Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Spread Order Entry Request Message: 'Ms Spd Leg Info' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Spread Order Response Message: 'Ms Spd Leg Info' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Trade Confirmation Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Update Local Database Data Message: its layout is not one the Classes target can lay out either
- User Order Limit Update Message: its layout is not one the Classes target can lay out either
- User Order Value Limit Update Message: 'User Limits' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nseix-orderentry-nnfdirect-v1-12:build
```

