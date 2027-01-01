# Texas Stock Exchange Session Enabled Entry Daemon Rake v1.0

Generated Java Flyweights parser for Txse Session Enabled Entry Daemon Rake v1.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Txse Equities](..).

## Usage

Gradle project `:flyweights-txse-txseequities-seed-rake-v1-0` builds package `omi.flyweights.txse.txseequities.seed.rake.v1_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrderMessage` | `messages.application` | `'C'` | 8 |
| `CancelRejectedMessage` | `messages.application` | `'W'` | 17 |
| `DefineSymbolMessage` | `messages.application` | `'s'` | 32+ |
| `LimitOrderAcceptedMessage` | `messages.application` | `'I'` | 46+ |
| `LimitOrderMessage` | `messages.application` | `'L'` | 30+ |
| `LimitOrderRejectedMessage` | `messages.application` | `'U'` | 39+ |
| `MarketOrderAcceptedMessage` | `messages.application` | `'D'` | 34+ |
| `MarketOrderMessage` | `messages.application` | `'A'` | 18+ |
| `MarketOrderRejectedMessage` | `messages.application` | `'T'` | 27+ |
| `MassCancelAcceptedMessage` | `messages.application` | `'O'` | 27+ |
| `MassCancelMessage` | `messages.application` | `'V'` | 11+ |
| `MassCancelRejectedMessage` | `messages.application` | `'P'` | 20+ |
| `MassCancelResultMessage` | `messages.application` | `'Q'` | 28 |
| `ModifyOrderMessage` | `messages.application` | `'M'` | 17+ |
| `ModifyRejectedMessage` | `messages.application` | `'N'` | 26+ |
| `OrderCanceledMessage` | `messages.application` | `'X'` | 25 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 48+ |
| `OrderModifiedMessage` | `messages.application` | `'Y'` | 37+ |
| `OrderReplacedMessage` | `messages.application` | `'J'` | 40+ |
| `OrderRestatedMessage` | `messages.application` | `'F'` | 26+ |
| `ReplaceOrderMessage` | `messages.application` | `'R'` | 20+ |
| `ReplaceRejectedMessage` | `messages.application` | `'K'` | 29+ |
| `SelfMatchPreventedMessage` | `messages.application` | `'Z'` | 52+ |
| `SymbolStatusMessage` | `messages.application` | `'y'` | 13+ |
| `TradingSessionStatusMessage` | `messages.application` | `'i'` | 11+ |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-txse-txseequities-seed-rake-v1-0:build
```

