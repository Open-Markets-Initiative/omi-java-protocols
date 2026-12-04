# National Stock Exchange of India Ltd Order Entry NnfDirect v6.8

Generated Java Flyweights parser for Nse Order Entry NnfDirect v6.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Capital Market](..).

## Usage

Gradle project `:flyweights-nse-nsecm-orderentry-nnfdirect-v6-8` builds package `omi.flyweights.nse.nsecm.orderentry.nnfdirect.v6_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionInquiryRequestMessage` | `messages.application` |  | 16 |
| `BoxSignOffMessage` | `messages.application` |  | 2 |
| `BoxSignOnRequestMessage` | `messages.application` |  | 20 |
| `BoxSignOnResponseMessage` | `messages.application` |  | 12 |
| `CancelOnLogoutStatusRequestMessage` | `messages.application` |  | 12 |
| `CancelOnLogoutStatusResponseMessage` | `messages.application` |  | 6 |
| `ContingencyBroadcastMessage` | `messages.application` |  | 204 |
| `ControlMessageToTraderMessage` | `messages.application` |  | 250 |
| `ErrorResponseMessage` | `messages.application` |  | 140 |
| `GatewayRouterRequestMessage` | `messages.application` |  | 8 |
| `PasswordResetInMessage` | `messages.application` |  | 18 |
| `PasswordResetOutMessage` | `messages.application` |  | 18 |
| `QuickAcknowledgementMessage` | `messages.application` |  | 22 |
| `SecureBoxRegistrationRequestMessage` | `messages.application` |  | 2 |
| `SystemInformationMessage` | `messages.application` |  | 54 |
| `TradeInquiryInMessage` | `messages.application` |  | 170 |
| `TradeInquiryOutMessage` | `messages.application` |  | 170 |
| `TradeModificationCancellationStatusRequestMessage` | `messages.application` |  | 12 |
| `TradeModificationCancellationStatusResponseMessage` | `messages.application` |  | 6 |
| `UpdateLocalDatabaseHeaderMessage` | `messages.application` |  | 2 |
| `UpdateLocalDatabaseRequestMessage` | `messages.application` |  | 22 |
| `UpdateLocalDatabaseTrailerMessage` | `messages.application` |  | 2 |
| `UserUnlockApprovalRejectionMessage` | `messages.application` |  | 4 |
| `UserUnlockRequestMessage` | `messages.application` |  | 28 |
| `UserUnlockRequestedResponseMessage` | `messages.application` |  | 4 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Auction Inquiry Response Message: 'Inquirydata' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Branch Order Value Limit Update In Message: 'Branch Buy Value Limit' is a Float field, which Flyweights does not read yet
- Branch Order Value Limit Update Out Message: 'Branch Buy Value Limit' is a Float field, which Flyweights does not read yet
- Gateway Router Response Message: its layout is not one the Classes target can lay out either
- Market Index Report Message: its layout is not one the Classes target can lay out either
- Market Statistics Report Message: its layout is not one the Classes target can lay out either
- Message Download Request Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Order Entry In Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Entry Out Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Entry Request Trimmed Message: 'Nnf Field' is a Float field, which Flyweights does not read yet
- Order Entry Short Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Limit Update In Message: 'Order Qty Limit' is a Float field, which Flyweights does not read yet
- Order Limit Update Out Message: 'Order Qty Limit' is a Float field, which Flyweights does not read yet
- Order Modify Cancel Request Trimmed Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Modify Cancel Response Trimmed Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Security Master Change Message: 'Issued Capital' is a Float field, which Flyweights does not read yet
- Security Status Change Message: 'Token And Eligibility' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Sign On Request In Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Sign On Request Out Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Sign On Response Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Trade Confirmation Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Confirmation Trimmed Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Update Local Database Data Message: its layout is not one the Classes target can lay out either
- User Order Value Limit Update In Message: 'User Order Buy Value Limit' is a Float field, which Flyweights does not read yet
- User Order Value Limit Update Out Message: 'User Order Buy Value Limit' is a Float field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nse-nsecm-orderentry-nnfdirect-v6-8:build
```

