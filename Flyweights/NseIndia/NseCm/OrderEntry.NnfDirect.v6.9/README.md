# National Stock Exchange of India Ltd Order Entry NnfDirect v6.9

Generated Java Flyweights parser for NseIndia Order Entry NnfDirect v6.9.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Capital Market](..).

## Usage

Gradle project `:flyweights-nseindia-nsecm-orderentry-nnfdirect-v6-9` builds package `omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionInquiryRequestMessage` | `messages.application` |  | 16 |
| `BoxSignOffMessage` | `messages.application` |  | 2 |
| `BoxSignOnRequestMessage` | `messages.application` |  | 20 |
| `BoxSignOnResponseMessage` | `messages.application` |  | 12 |
| `BranchOrderValueLimitUpdateInMessage` | `messages.application` |  | 64 |
| `BranchOrderValueLimitUpdateOutMessage` | `messages.application` |  | 64 |
| `CancelOnLogoutStatusRequestMessage` | `messages.application` |  | 12 |
| `CancelOnLogoutStatusResponseMessage` | `messages.application` |  | 6 |
| `ContingencyBroadcastMessage` | `messages.application` |  | 204 |
| `ControlMessageToTraderMessage` | `messages.application` |  | 250 |
| `ErrorResponseMessage` | `messages.application` |  | 140 |
| `GatewayRouterRequestMessage` | `messages.application` |  | 8 |
| `MessageDownloadRequestMessage` | `messages.application` |  | 8 |
| `OrderLimitUpdateInMessage` | `messages.application` |  | 28 |
| `OrderLimitUpdateOutMessage` | `messages.application` |  | 28 |
| `OrderModifyCancelRequestTrimmedMessage` | `messages.application` |  | 178 |
| `OrderModifyCancelResponseTrimmedMessage` | `messages.application` |  | 214 |
| `PasswordResetInMessage` | `messages.application` |  | 18 |
| `PasswordResetOutMessage` | `messages.application` |  | 18 |
| `QuickAcknowledgementMessage` | `messages.application` |  | 20 |
| `SecureBoxRegistrationRequestMessage` | `messages.application` |  | 2 |
| `SignOnRequestInMessage` | `messages.application` |  | 236 |
| `SignOnRequestOutMessage` | `messages.application` |  | 236 |
| `SignOnResponseMessage` | `messages.application` |  | 236 |
| `SystemInformationMessage` | `messages.application` |  | 54 |
| `TradeConfirmationTrimmedMessage` | `messages.application` |  | 190 |
| `TradeInquiryInMessage` | `messages.application` |  | 170 |
| `TradeInquiryOutMessage` | `messages.application` |  | 170 |
| `TradeModificationCancellationStatusRequestMessage` | `messages.application` |  | 12 |
| `TradeModificationCancellationStatusResponseMessage` | `messages.application` |  | 6 |
| `UpdateLocalDatabaseHeaderMessage` | `messages.application` |  | 2 |
| `UpdateLocalDatabaseRequestMessage` | `messages.application` |  | 22 |
| `UpdateLocalDatabaseTrailerMessage` | `messages.application` |  | 2 |
| `UserOrderValueLimitUpdateInMessage` | `messages.application` |  | 102 |
| `UserOrderValueLimitUpdateOutMessage` | `messages.application` |  | 102 |
| `UserUnlockApprovalRejectionMessage` | `messages.application` |  | 4 |
| `UserUnlockRequestMessage` | `messages.application` |  | 28 |
| `UserUnlockRequestedResponseMessage` | `messages.application` |  | 4 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Auction Inquiry Response Message: 'Inquirydata' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Gateway Router Response Message: its layout is not one the Classes target can lay out either
- Market Index Report Message: 'Index Report Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Statistics Report Message: 'Report Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Entry In Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Entry Out Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Entry Request Trimmed Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Entry Short Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Master Change Message: 'Secuirity Eligibility Per Market' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Security Status Change Message: 'Token And Eligibility' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Trade Confirmation Message: 'Gtd' is not a field of fixed width and position, which is all Flyweights reads yet
- Update Local Database Data Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nsecm-orderentry-nnfdirect-v6-9:build
```

