# Chicago Board Options Exchange Futures Binary Order Entry Boe3 v1.1.38

Generated Java Flyweights parser for Cboe Futures Binary Order Entry Boe3 v1.1.38.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Futures Exchange](..).

## Usage

Gradle project `:flyweights-cboe-cfefutures-binaryorderentry-boe3-v1-1-38` builds package `omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_38`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrder` | `messages.application` |  | 43 |
| `CancelRejected` | `messages.application` |  | 93 |
| `LoginRequestMessage` | `messages.session` |  | 20+ |
| `LoginResponseMessage` | `messages.session` |  | 66+ |
| `LogoutResponseMessage` | `messages.session` |  | 61 |
| `MassCancelAcknowledgement` | `messages.application` |  | 40 |
| `MassCancelOrder` | `messages.application` |  | 65 |
| `MassCancelRejected` | `messages.application` |  | 89 |
| `ModifyOrder` | `messages.application` |  | 92 |
| `ModifyRejected` | `messages.application` |  | 113 |
| `NewComplexInstrumentAcceptedOption` | `messages.application` |  | 41+ |
| `NewComplexInstrumentOption` | `messages.application` |  | 25+ |
| `NewComplexInstrumentRejectedOption` | `messages.application` |  | 93 |
| `NewOrder` | `messages.application` |  | 131 |
| `OrderAcknowledgement` | `messages.application` |  | 161 |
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
| `ResetRiskAcknowledgement` | `messages.application` |  | 25 |
| `TasQuoteRestatement` | `messages.application` |  | 54 |
| `TasRestatement` | `messages.application` |  | 104 |
| `TradeCancelCorrect` | `messages.application` |  | 92 |
| `TradeCancelCorrectOption` | `messages.application` |  | 104 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- New Order Option: 'Leg Position Effect' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Order Acknowledgement Option: 'Leg Position Effect' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Purge Orders: 'Custom Group Id' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Reset Risk: 'Lockout Reset' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-cfefutures-binaryorderentry-boe3-v1-1-38:build
```

