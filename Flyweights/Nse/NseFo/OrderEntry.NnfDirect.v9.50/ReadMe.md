# National Stock Exchange of India Ltd Order Entry NnfDirect v9.50

Generated Java Flyweights parser for Nse Order Entry NnfDirect v9.50.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Futures & Options](..).

## Usage

Gradle project `:flyweights-nse-nsefo-orderentry-nnfdirect-v9-50` builds package `omi.flyweights.nse.nsefo.orderentry.nnfdirect.v9_50`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BoxSignOffMessage` | `messages.application` |  | 2 |
| `BoxSignOnRequestInMessage` | `messages.application` |  | 20 |
| `BoxSignOnRequestOutMessage` | `messages.application` |  | 12 |
| `BroadcastJournalVctMessage` | `messages.application` |  | 279 |
| `CollateralUserStatusChangeRequestMessage` | `messages.application` |  | 12 |
| `CollateralUserStatusChangeResponseMessage` | `messages.application` |  | 6 |
| `ContingencyBroadcastMessage` | `messages.application` |  | 204 |
| `ControlMessageToTraderMessage` | `messages.application` |  | 249 |
| `ErrorResponseMessage` | `messages.application` |  | 142 |
| `ExchangePortfolioRequestMessage` | `messages.application` |  | 4 |
| `GatewayRouterRequestMessage` | `messages.application` |  | 8 |
| `GlobalIndicesMessage` | `messages.application` |  | 98 |
| `InstrumentMasterChangeMessage` | `messages.application` |  | 38 |
| `MarketIndexReportMessage` | `messages.application` |  | 26 |
| `ParticipantMasterChangeMessage` | `messages.application` |  | 43 |
| `QuickAcknowledgementMessage` | `messages.application` |  | 20 |
| `ResetUserPasswordMessage` | `messages.application` |  | 18 |
| `ResetUserPasswordResponseMessage` | `messages.application` |  | 18 |
| `SecureBoxRegistrationRequestInMessage` | `messages.application` |  | 2 |
| `SignOffRequestOutMessage` | `messages.application` |  | 149 |
| `SystemInformationInMessage` | `messages.application` |  | 4 |
| `SystemInformationOutMessage` | `messages.application` |  | 66 |
| `TradeInquiryMessage` | `messages.application` |  | 194 |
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

- Board Lot In Trimmed Message: 'Nnf Field' is a Float field, which Flyweights does not read yet
- Branch Order Value Limit Update Message: 'Branch Limits' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Branch Order Value Limit Update Response Message: 'Branch Limits' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Dealer Limit Update Message: 'Ord Qty Buff' is a Float field, which Flyweights does not read yet
- Download Request Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Enhanced Market Statistics Report Message: 'Enhncd Mkt Stats Data' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Exchange Portfolio Response Message: 'Portfolio Data' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Gateway Router Response Message: its layout is not one the Classes target can lay out either
- Giveup Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Global Contracts Message: 'Bid Size' is a Float field, which Flyweights does not read yet
- Industry Index Report Message: 'Industry Index' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Invalid Message Length Response Message: its layout is not one the Classes target can lay out either
- Kill Switch Request Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Market Statistics Report Message: its layout is not one the Classes target can lay out either
- Message Record Message: its layout is not one the Classes target can lay out either
- Normal Order Limit Update Message: 'Order Qty Limit' is a Float field, which Flyweights does not read yet
- Order Cancellation Confirmation Message: its layout is not one the Classes target can lay out either
- Order Cancellation Request Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Confirmation Trimmed Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Entry Request Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Modification Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Modification Request Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Modify Cancel Trimmed Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Response Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Price Modification Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Sector Index Report Message: 'Index Data' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Security Master Change Message: 'Issued Capital' is a Float field, which Flyweights does not read yet
- Security Status Change Message: 'Token And Eligibility' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Sign On Request In Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Sign On Request Out Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Spread Bhavcopy Message: its layout is not one the Classes target can lay out either
- Spread Order Entry Message: 'Spread Order Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Spread Order Limit Update Message: 'Spd Ord Qty Buff' is a Float field, which Flyweights does not read yet
- Spread Order Response Message: 'Spread Order Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Confirmation Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Confirmation Trimmed Message: 'Timestamp 1 Double' is a Float field, which Flyweights does not read yet
- Update Local Database Data Message: its layout is not one the Classes target can lay out either
- User Order Limit Update Message: 'Instrument User' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- User Order Value Limit Update Message: 'User Limits' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nse-nsefo-orderentry-nnfdirect-v9-50:build
```

