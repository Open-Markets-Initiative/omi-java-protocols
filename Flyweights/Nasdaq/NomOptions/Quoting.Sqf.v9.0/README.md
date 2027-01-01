# National Association of Securities Dealers Automated Quotations (Nasdaq) Specialized Quote Interface Sqf v9.0

Generated Java Flyweights parser for Nasdaq Specialized Quote Interface Sqf v9.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Options Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nomoptions-quoting-sqf-v9-0` builds package `omi.flyweights.nasdaq.nomoptions.quoting.sqf.v9_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ActiveQpSelfReplenishmentParameterDefinitionNotificationMessage` | `messages.application` |  | 61 |
| `ActiveQpSelfReplenishmentRequestReentryMessage` | `messages.application` |  | 29 |
| `ActiveQpSelfReplenishmentRequestReentryReplyMessage` | `messages.application` |  | 38 |
| `ActiveQpSelfReplenishmentSetLimitMessage` | `messages.application` |  | 29 |
| `ActiveQpSelfReplenishmentSetLimitReplyMessage` | `messages.application` |  | 30 |
| `AddComplexInstrumentReplyMessage` | `messages.application` |  | 13 |
| `AddComplexInstrumentRequestMessage` | `messages.application` |  | 26+ |
| `AuctionNotificationMessage` | `messages.application` |  | 69+ |
| `ComplexInstrumentDirectoryMessage` | `messages.application` |  | 27+ |
| `ComplexInstrumentTradingActionMessage` | `messages.application` |  | 13 |
| `ComplexMsarAcceptMessage` | `messages.application` |  | 35 |
| `ComplexMsarLegNotificationMessage` | `messages.application` |  | 61 |
| `ComplexMsarNotificationMessage` | `messages.application` |  | 55 |
| `ComplexMsarRejectMessage` | `messages.application` |  | 13 |
| `ComplexMsarRequestMessage` | `messages.application` |  | 36 |
| `ComplexQuoteBlockDetailedMessage` | `messages.application` |  | 22+ |
| `ComplexQuoteBlockMessage` | `messages.application` |  | 22+ |
| `ComplexQuoteExecutionNotificationMessage` | `messages.application` |  | 50 |
| `ComplexQuoteLegExecutionNotificationMessage` | `messages.application` |  | 55 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `DetailedQuoteBlockReplyMessage` | `messages.application` |  | 25+ |
| `InstrumentPurgeNotificationMessage` | `messages.application` |  | 49 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 51 |
| `MarketReentryNotificationMessage` | `messages.application` |  | 42 |
| `MarketReentryReplyMessage` | `messages.application` |  | 21 |
| `MarketReentryRequestMessage` | `messages.application` |  | 26 |
| `MmParameterDefinitionNotificationMessage` | `messages.application` |  | 74 |
| `MmParameterDefinitionReplyMessage` | `messages.application` |  | 13 |
| `MmParameterDefinitionRequestMessage` | `messages.application` |  | 74 |
| `MsarAcceptMessage` | `messages.application` |  | 30 |
| `MsarRejectMessage` | `messages.application` |  | 13 |
| `NotificationSubscriptionReplyMessage` | `messages.application` |  | 13 |
| `NotificationSubscriptionRequestMessage` | `messages.application` |  | 36 |
| `OpeningRotationQuoteSpreadMultiplierNotificationMessage` | `messages.application` |  | 22 |
| `QuoteBlockReplyMessage` | `messages.application` |  | 25+ |
| `RapidFireConfigNotificationMessage` | `messages.application` |  | 33 |
| `RapidFireConfigReplyMessage` | `messages.application` |  | 5 |
| `RapidFireConfigRequestMessage` | `messages.application` |  | 25 |
| `SimpleInstrumentDirectoryMessage` | `messages.application` |  | 59 |
| `SimpleInstrumentTradingActionMessage` | `messages.application` |  | 13 |
| `SimpleMsarNotificationMessage` | `messages.application` |  | 47 |
| `SimpleMsarRequestMessage` | `messages.application` |  | 30 |
| `SimpleQuoteBlockLongFormDetailedMessage` | `messages.application` |  | 22+ |
| `SimpleQuoteBlockLongFormMessage` | `messages.application` |  | 22+ |
| `SimpleQuoteBlockShortFormDetailedMessage` | `messages.application` |  | 22+ |
| `SimpleQuoteBlockShortFormMessage` | `messages.application` |  | 22+ |
| `SimpleQuoteExecutionNotificationMessage` | `messages.application` |  | 46 |
| `SystemEventMessage` | `messages.application` |  | 11 |
| `UnderlyingPermissionNotificationMessage` | `messages.application` |  | 26 |
| `UnderlyingPurgeNotificationMessage` | `messages.application` |  | 42 |
| `UnderlyingPurgeReplyMessage` | `messages.application` |  | 29 |
| `UnderlyingPurgeRequestMessage` | `messages.application` |  | 34 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Sequenced Data Packet: its layout is not one the Classes target can lay out either
- Server Unsequenced Data Packet: its layout is not one the Classes target can lay out either
- Unsequenced Data Packet: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nomoptions-quoting-sqf-v9-0:build
```

