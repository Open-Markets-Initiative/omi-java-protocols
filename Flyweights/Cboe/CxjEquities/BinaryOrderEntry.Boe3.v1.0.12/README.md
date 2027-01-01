# Chicago Board Options Exchange Binary Order Entry Boe3 v1.0.12

Generated Java Flyweights parser for Cboe Binary Order Entry Boe3 v1.0.12.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Japan](..).

## Usage

Gradle project `:flyweights-cboe-cxjequities-binaryorderentry-boe3-v1-0-12` builds package `omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrderJpEquitiesV` | `messages.application` |  | 24 |
| `CancelRejectedJpEquitiesV` | `messages.application` |  | 93 |
| `LoginRequestMessage` | `messages.session` |  | 20+ |
| `LoginResponseMessage` | `messages.session` |  | 66+ |
| `LogoutResponseMessage` | `messages.session` |  | 61 |
| `ModifyOrderJpEquitiesV` | `messages.application` |  | 57 |
| `ModifyRejectedJpEquitiesV` | `messages.application` |  | 113 |
| `NewOrderJpEquitiesV` | `messages.application` |  | 87 |
| `OrderAcknowledgementJpEquitiesV` | `messages.application` |  | 104 |
| `OrderCancelledJpEquitiesV` | `messages.application` |  | 33 |
| `OrderExecutionJpEquitiesV` | `messages.application` |  | 67 |
| `OrderModifiedJpEquitiesV` | `messages.application` |  | 81 |
| `OrderRejectedJpEquitiesV` | `messages.application` |  | 93 |
| `OrderRestatedJpEquitiesV` | `messages.application` |  | 78 |
| `PurgeAcknowledgementJpEquitiesV` | `messages.application` |  | 32 |
| `PurgeRejectedJpEquitiesV` | `messages.application` |  | 89 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Purge Orders Jp Equities V 1: 'Risk Group Id' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-cxjequities-binaryorderentry-boe3-v1-0-12:build
```

