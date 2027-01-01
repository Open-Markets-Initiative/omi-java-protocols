# National Stock Exchange of India Ltd Order Entry Nnf v6.4

Generated Java Flyweights parser for NseIndia Order Entry Nnf v6.4.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Currency Derivatives](..).

## Usage

Gradle project `:flyweights-nseindia-nsecd-orderentry-nnf-v6-4` builds package `omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BcastAssetMstrChgMessage` | `messages.application` |  | 392 |
| `BcastContMsgMessage` | `messages.application` |  | 204 |
| `BcastFailoverContMsgMessage` | `messages.application` |  | 204 |
| `BoxSignOffMessage` | `messages.application` |  | 2 |
| `BoxSignOnRequestInMessage` | `messages.application` |  | 20 |
| `BoxSignOnRequestOutMessage` | `messages.application` |  | 12 |
| `BranchOrdValLimitUpdaMessage` | `messages.application` |  | 96 |
| `BranchOrdValLimitUpdateInMessage` | `messages.application` |  | 96 |
| `ColUserStatusChangeInMessage` | `messages.application` |  | 12 |
| `ColUserStatusChangeOutMessage` | `messages.application` |  | 6 |
| `CtrlMsgToTraderMessage` | `messages.application` |  | 250 |
| `CustMbaQtyInqInMessage` | `messages.application` |  | 24 |
| `CustMbaQtyInqOutMessage` | `messages.application` |  | 32 |
| `CustMbaValueInqInMessage` | `messages.application` |  | 24 |
| `CustMbaValueInqOutMessage` | `messages.application` |  | 32 |
| `CustMbaWapInqInMessage` | `messages.application` |  | 24 |
| `CustMbaWapInqOutMessage` | `messages.application` |  | 32 |
| `DealerLimitUpdateOutMessage` | `messages.application` |  | 26 |
| `DownloadRequestMessage` | `messages.application` |  | 8 |
| `ErrorResponseOutMessage` | `messages.application` |  | 142 |
| `GiveupAppConfirmTmMessage` | `messages.application` |  | 82 |
| `GiveupRejConfirmTmMessage` | `messages.application` |  | 82 |
| `GrRequestMessage` | `messages.application` |  | 8 |
| `GrResponseMessage` | `messages.application` |  | 84 |
| `NormalOrdLimitUpdateInMessage` | `messages.application` |  | 26 |
| `OpenOrderReportMessage` | `messages.application` |  | 68 |
| `PartialSystemInformationMessage` | `messages.application` |  | 66 |
| `PriceModInMessage` | `messages.application` |  | 66 |
| `ResetUserPasswordInMessage` | `messages.application` |  | 18 |
| `ResetUserPasswordOutMessage` | `messages.application` |  | 18 |
| `SecureBoxRegistrationReMessage` | `messages.application` |  | 2 |
| `SignOffRequestOutMessage` | `messages.application` |  | 150 |
| `SignOffTraderInMessage` | `messages.application` |  | 238 |
| `SignOffTraderOutMessage` | `messages.application` |  | 238 |
| `SignOnRequestInMessage` | `messages.application` |  | 238 |
| `SignOnRequestOutMessage` | `messages.application` |  | 238 |
| `SpdOrdLimitUpdateOutMessage` | `messages.application` |  | 26 |
| `SpreadOrdLimitUpdateInMessage` | `messages.application` |  | 26 |
| `SpreadOrderLogReportMessage` | `messages.application` |  | 68 |
| `SpreadTradeReportMessage` | `messages.application` |  | 68 |
| `SystemInformationInMessage` | `messages.application` |  | 4 |
| `SystemInformationOutMessage` | `messages.application` |  | 66 |
| `TradeCancelInMessage` | `messages.application` |  | 194 |
| `TradeCancelOutMessage` | `messages.application` |  | 194 |
| `TradeErrorMessage` | `messages.application` |  | 194 |
| `TradeModInMessage` | `messages.application` |  | 194 |
| `UpdateLocaldbHeaderMessage` | `messages.application` |  | 2 |
| `UpdateLocaldbInMessage` | `messages.application` |  | 42 |
| `UpdateLocaldbTrailerMessage` | `messages.application` |  | 2 |
| `UserAddrUnlockApproveOutMessage` | `messages.application` |  | 40 |
| `UserAddrUnlockConfirmOutMessage` | `messages.application` |  | 40 |
| `UserAddrUnlockInMessage` | `messages.application` |  | 74 |
| `UserAddrUnlockRejectOMessage` | `messages.application` |  | 40 |
| `UserOrdValLimitUpdateInMessage` | `messages.application` |  | 168 |
| `UserOrderLimitUpdateOutMessage` | `messages.application` |  | 166 |
| `UserTrdModCxlStatusChgInMessage` | `messages.application` |  | 12 |
| `UserTrdModCxlStatusChgOutMessage` | `messages.application` |  | 6 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Batch Order Cancel Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Batch Spread Cxl Out Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Board Lot In Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Board Lot Out Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Neg Order Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Freeze To Control Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Kill Switch In Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Neg Order By Cpid Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Neg Order To Bl Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- On Stop Notification Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancel Confirmation Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancel In Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancel Out Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancel Reject Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Confirmation Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Error Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Mod Confirmation Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Mod In Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Mod Out Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Mod Reject Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Price Confirmation Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Board Lot In Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Board Lot Out Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Cancel In Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Cancel Out Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Confirmation Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Cxl Confirmation Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Cxl Rej Out Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Error Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Mod Con Out Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Mod In Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Mod Out Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Mod Rej Out Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Thrl Board Lot In Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Thrl Board Lot Out Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Thrl Order Confirmation Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Thrl Order Cxl Confirmati Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Thrl Order Error Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Cancel Confirm Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Cancel Reject Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Confirmation Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Modify Confirm Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Modify Reject Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Twol Board Lot In Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Twol Board Lot Out Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Twol Order Confirmation Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Twol Order Cxl Confirmati Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Twol Order Error Message: 'Good Till Date 1' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nsecd-orderentry-nnf-v6-4:build
```

