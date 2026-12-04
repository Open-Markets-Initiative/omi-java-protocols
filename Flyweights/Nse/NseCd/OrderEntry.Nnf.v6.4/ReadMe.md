# National Stock Exchange of India Ltd Order Entry Nnf v6.4

Generated Java Flyweights parser for Nse Order Entry Nnf v6.4.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Currency Derivatives](..).

## Usage

Gradle project `:flyweights-nse-nsecd-orderentry-nnf-v6-4` builds package `omi.flyweights.nse.nsecd.orderentry.nnf.v6_4`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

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
| `ColUserStatusChangeInMessage` | `messages.application` |  | 12 |
| `ColUserStatusChangeOutMessage` | `messages.application` |  | 6 |
| `CtrlMsgToTraderMessage` | `messages.application` |  | 250 |
| `ErrorResponseOutMessage` | `messages.application` |  | 142 |
| `GrRequestMessage` | `messages.application` |  | 8 |
| `GrResponseMessage` | `messages.application` |  | 84 |
| `OpenOrderReportMessage` | `messages.application` |  | 68 |
| `ResetUserPasswordInMessage` | `messages.application` |  | 18 |
| `ResetUserPasswordOutMessage` | `messages.application` |  | 18 |
| `SecureBoxRegistrationReMessage` | `messages.application` |  | 2 |
| `SignOffRequestOutMessage` | `messages.application` |  | 150 |
| `SpreadOrderLogReportMessage` | `messages.application` |  | 68 |
| `SpreadTradeReportMessage` | `messages.application` |  | 68 |
| `SystemInformationInMessage` | `messages.application` |  | 4 |
| `TradeCancelInMessage` | `messages.application` |  | 194 |
| `TradeCancelOutMessage` | `messages.application` |  | 194 |
| `TradeErrorMessage` | `messages.application` |  | 194 |
| `TradeModInMessage` | `messages.application` |  | 194 |
| `UpdateLocaldbHeaderMessage` | `messages.application` |  | 2 |
| `UpdateLocaldbTrailerMessage` | `messages.application` |  | 2 |
| `UserAddrUnlockApproveOutMessage` | `messages.application` |  | 40 |
| `UserAddrUnlockConfirmOutMessage` | `messages.application` |  | 40 |
| `UserAddrUnlockInMessage` | `messages.application` |  | 74 |
| `UserAddrUnlockRejectOMessage` | `messages.application` |  | 40 |
| `UserTrdModCxlStatusChgInMessage` | `messages.application` |  | 12 |
| `UserTrdModCxlStatusChgOutMessage` | `messages.application` |  | 6 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Batch Order Cancel Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Batch Spread Cxl Out Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Board Lot In Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Board Lot Out Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Branch Ord Val Limit Upda Message: 'Branch Buy Value Limit' is a Float field, which Flyweights does not read yet
- Branch Ord Val Limit Update In Message: 'Branch Buy Value Limit' is a Float field, which Flyweights does not read yet
- Cancel Neg Order Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Cust Mba Qty Inq In Message: 'Total Value' is a Float field, which Flyweights does not read yet
- Cust Mba Qty Inq Out Message: 'Total Value' is a Float field, which Flyweights does not read yet
- Cust Mba Value Inq In Message: 'Total Value' is a Float field, which Flyweights does not read yet
- Cust Mba Value Inq Out Message: 'Total Value' is a Float field, which Flyweights does not read yet
- Cust Mba Wap Inq In Message: 'Total Value' is a Float field, which Flyweights does not read yet
- Cust Mba Wap Inq Out Message: 'Total Value' is a Float field, which Flyweights does not read yet
- Dealer Limit Update Out Message: 'Ord Qty Buff' is a Float field, which Flyweights does not read yet
- Download Request Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Freeze To Control Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Giveup App Confirm Tm Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Giveup Rej Confirm Tm Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Kill Switch In Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Neg Order By Cpid Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Neg Order To Bl Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Normal Ord Limit Update In Message: 'Order Qty Limit' is a Float field, which Flyweights does not read yet
- On Stop Notification Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Order Cancel Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Cancel In Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Cancel Out Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Cancel Reject Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Error Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Mod Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Mod In Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Mod Out Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Mod Reject Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Partial System Information Message: two of its fields would both be read as 'normal()' once its nested records are read in place
- Price Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Price Mod In Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Sign Off Trader In Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Sign Off Trader Out Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Sign On Request In Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Sign On Request Out Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Sp Board Lot In Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Sp Board Lot Out Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Sp Order Cancel In Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Sp Order Cancel Out Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Sp Order Confirmation Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Sp Order Cxl Confirmation Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Sp Order Cxl Rej Out Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Sp Order Error Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Sp Order Mod Con Out Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Sp Order Mod In Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Sp Order Mod Out Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Sp Order Mod Rej Out Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Spd Ord Limit Update Out Message: 'Spd Ord Qty Buff' is a Float field, which Flyweights does not read yet
- Spread Ord Limit Update In Message: 'Order Qty Limit' is a Float field, which Flyweights does not read yet
- System Information Out Message: two of its fields would both be read as 'normal()' once its nested records are read in place
- Thrl Board Lot In Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Thrl Board Lot Out Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Thrl Order Confirmation Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Thrl Order Cxl Confirmati Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Thrl Order Error Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Trade Cancel Confirm Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Cancel Reject Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Confirmation Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Modify Confirm Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Modify Reject Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Twol Board Lot In Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Twol Board Lot Out Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Twol Order Confirmation Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Twol Order Cxl Confirmati Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Twol Order Error Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Update Localdb In Message: two of its fields would both be read as 'normal()' once its nested records are read in place
- User Ord Val Limit Update In Message: 'User Order Buy Value Limit' is a Float field, which Flyweights does not read yet
- User Order Limit Update Out Message: 'Branch Buy Value Limit' is a Float field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nse-nsecd-orderentry-nnf-v6-4:build
```

