# National Stock Exchange of India Ltd Order Entry Nnf v6.3

Generated Java Flyweights parser for Nse Order Entry Nnf v6.3.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Currency Derivatives](..).

## Usage

Gradle project `:flyweights-nse-nsecd-orderentry-nnf-v6-3` builds package `omi.flyweights.nse.nsecd.orderentry.nnf.v6_3`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BoxSignOffMessage` | `messages.application` |  | 2 |
| `BoxSignOnRequestInMessage` | `messages.application` |  | 20 |
| `BoxSignOnRequestOutMessage` | `messages.application` |  | 12 |
| `ColUserStatusChangeInMessage` | `messages.application` |  | 12 |
| `ColUserStatusChangeOutMessage` | `messages.application` |  | 6 |
| `ErrorResponseOutMessage` | `messages.application` |  | 142 |
| `GrRequestMessage` | `messages.application` |  | 8 |
| `GrResponseMessage` | `messages.application` |  | 84 |
| `OpenOrderReportMessage` | `messages.application` |  | 68 |
| `ResetUserPasswordInMessage` | `messages.application` |  | 18 |
| `ResetUserPasswordOutMessage` | `messages.application` |  | 18 |
| `SecureBoxRegistrationReMessage` | `messages.application` |  | 2 |
| `SpreadOrderLogReportMessage` | `messages.application` |  | 68 |
| `SpreadTradeReportMessage` | `messages.application` |  | 68 |
| `SystemInformationInMessage` | `messages.application` |  | 4 |
| `UpdateLocaldbHeaderMessage` | `messages.application` |  | 2 |
| `UpdateLocaldbTrailerMessage` | `messages.application` |  | 2 |
| `UserAddrUnlockApproveOutMessage` | `messages.application` |  | 40 |
| `UserAddrUnlockConfirmOutMessage` | `messages.application` |  | 40 |
| `UserAddrUnlockInMessage` | `messages.application` |  | 74 |
| `UserAddrUnlockRejectOMessage` | `messages.application` |  | 40 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Batch Order Cancel Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Bcast Asset Mstr Chg Message: 'Asset Details' is not a field of fixed width and position, which is all Flyweights reads yet
- Board Lot In Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Board Lot Out Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Branch Ord Val Limit Upda Message: 'Branch Limits 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Branch Ord Val Limit Update In Message: 'Branch Limits 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Neg Order Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Dealer Limit Update Out Message: 'Ord Qty Buff' is a Float field, which Flyweights does not read yet
- Download Request Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Freeze To Control Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Giveup App Confirm Tm Message: 'Giveup' is not a field of fixed width and position, which is all Flyweights reads yet
- Giveup Rej Confirm Tm Message: 'Giveup' is not a field of fixed width and position, which is all Flyweights reads yet
- Neg Order To Bl Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Normal Ord Limit Update In Message: 'Order Qty Limit' is a Float field, which Flyweights does not read yet
- On Stop Notification Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Order Cancel Confirmation Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancel In Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancel Out Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancel Reject Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Confirmation Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Error Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Mod Confirmation Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Mod In Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Mod Out Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Mod Reject Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Partial System Information Message: 'St Market Status' is not a field of fixed width and position, which is all Flyweights reads yet
- Price Mod In Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Sign Off Trader In Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Sign Off Trader Out Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Sign On Request In Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Sign On Request Out Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Sp Board Lot In Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Board Lot Out Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Cancel In Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Cancel Out Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Confirmation Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Cxl Confirmation Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Cxl Rej Out Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Mod Con Out Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Mod In Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Mod Out Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Sp Order Mod Rej Out Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Spd Ord Limit Update Out Message: 'Spd Ord Qty Buff' is a Float field, which Flyweights does not read yet
- Spread Ord Limit Update In Message: 'Order Qty Limit' is a Float field, which Flyweights does not read yet
- System Information Out Message: 'St Market Status' is not a field of fixed width and position, which is all Flyweights reads yet
- Thrl Board Lot In Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Thrl Board Lot Out Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Thrl Order Confirmation Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Thrl Order Cxl Confirmati Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Thrl Order Error Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Cancel Confirm Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Cancel In Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Cancel Out Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Cancel Reject Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Confirmation Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Error Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Mod In Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Modify Confirm Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Modify Reject Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Twol Board Lot In Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Twol Board Lot Out Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Twol Order Confirmation Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Twol Order Cxl Confirmati Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Twol Order Error Message: 'Contract Desc' is not a field of fixed width and position, which is all Flyweights reads yet
- Update Localdb In Message: 'St Market Status' is not a field of fixed width and position, which is all Flyweights reads yet
- User Ord Val Limit Update In Message: 'User Limits 1' is not a field of fixed width and position, which is all Flyweights reads yet
- User Order Limit Update Out Message: 'Instrument User' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nse-nsecd-orderentry-nnf-v6-3:build
```

