# Chicago Board Options Exchange Europe Derivatives Binary Order Entry Boe v2.32

Generated Java Flyweights parser for Cboe Europe Derivatives Binary Order Entry Boe v2.32.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Europe Derivatives](..).

## Usage

Gradle project `:flyweights-cboe-cedxderivatives-binaryorderentry-boe-v2-32` builds package `omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrderV2Message` | `messages.application` |  | 21+ |
| `CancelRejectedV2Message` | `messages.application` |  | 91+ |
| `ComplexInstrumentRejectedMessage` | `messages.application` |  | 95+ |
| `CrossOrderRejectedMessage` | `messages.application` |  | 91+ |
| `LogoutMessage` | `messages.application` |  | 66+ |
| `MassCancelAcknowledgmentMessage` | `messages.application` |  | 33 |
| `ModifyOrderV2Message` | `messages.application` |  | 41+ |
| `NewOrderV2Message` | `messages.application` |  | 26+ |
| `OrderAcknowledgmentV2Message` | `messages.application` |  | 38+ |
| `OrderCancelledV2Message` | `messages.application` |  | 31+ |
| `OrderExecutionV2Message` | `messages.application` |  | 60+ |
| `OrderModifiedV2Message` | `messages.application` |  | 38+ |
| `OrderRejectedV2Message` | `messages.application` |  | 91+ |
| `OrderRestatedMessage` | `messages.application` |  | 39+ |
| `PurgeRejectedMessage` | `messages.application` |  | 71+ |
| `QuoteCancelledMessage` | `messages.application` |  | 41 |
| `QuoteExecutionMessage` | `messages.application` |  | 75 |
| `QuoteRestatedMessage` | `messages.application` |  | 52 |
| `QuoteUpdateAcknowledgmentMessage` | `messages.application` |  | 43+ |
| `QuoteUpdateMessage` | `messages.application` |  | 65+ |
| `QuoteUpdateRejectedMessage` | `messages.application` |  | 42 |
| `ResetRiskAcknowledgmentMessage` | `messages.application` |  | 17 |
| `ResetRiskMessage` | `messages.application` |  | 40 |
| `TradeCancelOrCorrectV2Message` | `messages.application` |  | 84+ |
| `TradeCaptureReportV2Message` | `messages.application` |  | 34+ |
| `UserModifyRejectedV2Message` | `messages.application` |  | 91+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Complex Instrument Accepted Message: the repeating group 'Complex Leg' follows the optional 'Complex Instrument Accepted Return Bitfield 1', which Flyweights does not place yet
- Cross Order Acknowledgment Message: the repeating group 'Cross Order Acknowledgment Order Allocations' follows the optional 'Cross Order Acknowledgment Return Bitfield 1', which Flyweights does not place yet
- Cross Order Cancelled Message: the repeating group 'Cross Order Cancelled Order Allocations' follows the optional 'Cross Order Cancelled Return Bitfield 1', which Flyweights does not place yet
- Login Request V 2 Message: an entry of 'Param Group' holds a member Flyweights does not read: 'ParamGroupPayload' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Response V 2 Message: an entry of 'Param Group' holds a member Flyweights does not read: 'ParamGroupPayload' is not a field of fixed width and position, which is all Flyweights reads yet
- New Complex Instrument Message: the repeating group 'Complex Leg' follows the optional 'New Complex Instrument Bitfield 1', which Flyweights does not place yet
- New Complex Order Message: the repeating group 'Complex Leg Order Info' follows the optional 'New Complex Order Bitfield 1', which Flyweights does not place yet
- New Order Cross Message: the repeating group 'Order Allocations' follows the optional 'New Order Cross Bitfield 1', which Flyweights does not place yet
- New Order Cross Multileg Message: the repeating group 'New Order Cross Multileg Order Allocations' follows the optional 'New Order Cross Multileg Bitfield 1', which Flyweights does not place yet
- Purge Orders Message: the repeating group 'Custom Group Ids' follows the optional 'Purge Orders Bitfield 1', which Flyweights does not place yet
- Trade Capture Confirm V 2 Message: the repeating group 'Trade Capture Confirm V 2 Trd Cap Ack Side Grp' follows the optional 'Trade Capture Confirm V 2 Return Bitfield 1', which Flyweights does not place yet
- Trade Capture Report Acknowledgment V 2 Message: the repeating group 'Trd Cap Ack Side Grp' follows the optional 'Trade Capture Report Acknowledgment V 2 Return Bitfield 1', which Flyweights does not place yet
- Trade Capture Report Decline V 2 Message: the repeating group 'Trade Capture Report Decline V 2 Trd Cap Ack Side Grp' follows the optional 'Trade Capture Report Decline V 2 Return Bitfield 1', which Flyweights does not place yet
- Trade Capture Report Reject V 2 Message: the repeating group 'Trade Capture Report Reject V 2 Trd Cap Ack Side Grp' follows the optional 'Trade Capture Report Reject V 2 Return Bitfield 1', which Flyweights does not place yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-cedxderivatives-binaryorderentry-boe-v2-32:build
```

