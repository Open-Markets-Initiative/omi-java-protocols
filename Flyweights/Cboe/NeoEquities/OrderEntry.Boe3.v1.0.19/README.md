# Chicago Board Options Exchange Order Entry Boe3 v1.0.19

Generated Java Flyweights parser for Cboe Order Entry Boe3 v1.0.19.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Canada NEO](..).

## Usage

Gradle project `:flyweights-cboe-neoequities-orderentry-boe3-v1-0-19` builds package `omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrderCaEquitiesV` | `messages.application` |  | 22 |
| `CancelRejectedCaEquitiesV` | `messages.application` |  | 91 |
| `CarriedRestatementCaEquitiesV` | `messages.application` |  | 262 |
| `DoneForDayCaEquitiesV` | `messages.application` |  | 38 |
| `LoginRequestMessage` | `messages.session` |  | 20+ |
| `LoginResponseMessage` | `messages.session` |  | 66+ |
| `LogoutResponseMessage` | `messages.session` |  | 61 |
| `ModifyOrderCaEquitiesV` | `messages.application` |  | 215 |
| `ModifyRejectedCaEquitiesV` | `messages.application` |  | 111 |
| `NewOrderCaEquitiesV1` | `messages.application` |  | 253 |
| `NewOrderCaEquitiesV2` | `messages.application` |  | 261 |
| `NewOrderCrossCaEquitiesV1` | `messages.application` |  | 342 |
| `NewOrderCrossCaEquitiesV2` | `messages.application` |  | 347 |
| `OrderAcknowledgementCaEquitiesV` | `messages.application` |  | 130 |
| `OrderCancelledCaEquitiesV` | `messages.application` |  | 31 |
| `OrderExecutionCaEquitiesV` | `messages.application` |  | 99 |
| `OrderModifiedCaEquitiesV` | `messages.application` |  | 242 |
| `OrderRejectedCaEquitiesV` | `messages.application` |  | 91 |
| `OrderRestatedCaEquitiesV` | `messages.application` |  | 80 |
| `TradeCancelCorrectCaEquitiesV` | `messages.application` |  | 119 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-neoequities-orderentry-boe3-v1-0-19:build
```

