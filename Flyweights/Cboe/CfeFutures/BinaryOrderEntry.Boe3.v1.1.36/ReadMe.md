# Chicago Board Options Exchange Futures Binary Order Entry Boe3 v1.1.36

Generated Java Flyweights parser for Cboe Futures Binary Order Entry Boe3 v1.1.36.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Futures Exchange](..).

## Usage

Gradle project `:flyweights-cboe-cfefutures-binaryorderentry-boe3-v1-1-36` builds package `omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_36`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrder` | `messages.application` |  | 43 |
| `CancelRejected` | `messages.application` |  | 93 |
| `LoginRequestMessage` | `messages.session` |  | 20+ |
| `LoginResponseMessage` | `messages.session` |  | 66+ |
| `LogoutResponseMessage` | `messages.session` |  | 61 |
| `MassCancelAcknowledgement` | `messages.application` |  | 40 |
| `MassCancelRejected` | `messages.application` |  | 89 |
| `ModifyOrder` | `messages.application` |  | 92 |
| `ModifyRejected` | `messages.application` |  | 113 |
| `NewComplexInstrumentAcceptedOption` | `messages.application` |  | 41+ |
| `NewComplexInstrumentOption` | `messages.application` |  | 25+ |
| `NewComplexInstrumentRejectedOption` | `messages.application` |  | 93 |
| `OrderCancelled` | `messages.application` |  | 41 |
| `OrderExecution` | `messages.application` |  | 91 |
| `OrderExecutionOption` | `messages.application` |  | 103 |
| `OrderModified` | `messages.application` |  | 101 |
| `OrderRejected` | `messages.application` |  | 93 |
| `PurgeAcknowledgement` | `messages.application` |  | 40 |
| `PurgeRejected` | `messages.application` |  | 89 |
| `QuoteCancelled` | `messages.application` |  | 40 |
| `QuoteExecution` | `messages.application` |  | 71 |
| `QuoteRestated` | `messages.application` |  | 52 |
| `QuoteUpdate` | `messages.application` |  | 69+ |
| `QuoteUpdateAcknowledgement` | `messages.application` |  | 33+ |
| `QuoteUpdateOption` | `messages.application` |  | 69+ |
| `QuoteUpdateRejected` | `messages.application` |  | 25 |
| `ResetRisk` | `messages.application` |  | 36 |
| `ResetRiskAcknowledgement` | `messages.application` |  | 25 |
| `TasQuoteRestatement` | `messages.application` |  | 54 |
| `TasRestatement` | `messages.application` |  | 104 |
| `TradeCancelCorrect` | `messages.application` |  | 92 |
| `TradeCancelCorrectOption` | `messages.application` |  | 104 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Mass Cancel Order: 'Mass Cancel Inst' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order: 'Prevent Match' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Option: 'Prevent Match' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Acknowledgement: 'Prevent Match' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Acknowledgement Option: 'Prevent Match' is not a field of fixed width and position, which is all Flyweights reads yet
- Purge Orders: 'Mass Cancel Inst' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-cfefutures-binaryorderentry-boe3-v1-1-36:build
```

