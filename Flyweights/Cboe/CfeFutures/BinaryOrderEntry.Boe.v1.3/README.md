# Chicago Board Options Exchange Futures Binary Order Entry Boe v1.3

Generated Java Flyweights parser for Cboe Futures Binary Order Entry Boe v1.3.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Futures Exchange](..).

## Usage

Gradle project `:flyweights-cboe-cfefutures-binaryorderentry-boe-v1-3` builds package `omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrderMessage` | `messages.application` |  | 21+ |
| `CancelRejectedMessage` | `messages.application` |  | 91+ |
| `LoginRequestMessage` | `messages.application` |  | 19+ |
| `LoginResponseMessage` | `messages.application` |  | 68+ |
| `LogoutMessage` | `messages.application` |  | 66+ |
| `MassCancelAcknowledgmentMessage` | `messages.application` |  | 33 |
| `ModifyOrderMessage` | `messages.application` |  | 41+ |
| `NewOrderMessage` | `messages.application` |  | 26+ |
| `OrderAcknowledgmentMessage` | `messages.application` |  | 38+ |
| `OrderCancelledMessage` | `messages.application` |  | 31+ |
| `OrderExecutionMessage` | `messages.application` |  | 60+ |
| `OrderModifiedMessage` | `messages.application` |  | 38+ |
| `OrderRejectedMessage` | `messages.application` |  | 91+ |
| `PurgeRejectedMessage` | `messages.application` |  | 71+ |
| `QuoteCancelledMessage` | `messages.application` |  | 40 |
| `QuoteExecutionMessage` | `messages.application` |  | 71 |
| `QuoteRestatedMessage` | `messages.application` |  | 52 |
| `QuoteUpdateAcknowledgmentMessage` | `messages.application` |  | 43+ |
| `QuoteUpdateMessage` | `messages.application` |  | 75+ |
| `QuoteUpdateRejectedMessage` | `messages.application` |  | 42 |
| `ResetRiskMessage` | `messages.application` |  | 40 |
| `RiskResetAcknowledgmentMessage` | `messages.application` |  | 17 |
| `TasQuoteRestatementMessage` | `messages.application` |  | 70 |
| `TasRestatementMessage` | `messages.application` |  | 38+ |
| `TradeCancelOrCorrectMessage` | `messages.application` |  | 84+ |
| `UserModifyRejectedMessage` | `messages.application` |  | 91+ |
| `VarianceQuoteRestatementMessage` | `messages.application` |  | 74 |
| `VarianceRestatementMessage` | `messages.application` |  | 38+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Purge Order Message: the repeating group 'Custom Group Id' follows the optional 'Purge Order Bitfield 1', which Flyweights does not place yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-cfefutures-binaryorderentry-boe-v1-3:build
```

