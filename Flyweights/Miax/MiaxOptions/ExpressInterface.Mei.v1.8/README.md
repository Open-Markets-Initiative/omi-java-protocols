# Miami International Holdings Express Interface Mei v1.8

Generated Java Flyweights parser for Miax Express Interface Mei v1.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Options](..).

## Usage

Gradle project `:flyweights-miax-miaxoptions-expressinterface-mei-v1-8` builds package `omi.flyweights.miax.miaxoptions.expressinterface.mei.v1_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `Arm2FirmLevelProtectionNotification` | `messages.application` |  | 33 |
| `Arm2UnderlyingLevelProtectionNotification` | `messages.application` |  | 48 |
| `Arm2UnderlyingLevelProtectionSettingsNotification` | `messages.application` |  | 48 |
| `Arm2UnderlyingLevelProtectionSettingsUpdateRequest` | `messages.application` |  | 28 |
| `Arm2UnderlyingLevelProtectionSettingsUpdateResponse` | `messages.application` |  | 20 |
| `ArmProtectionSettingsNotification` | `messages.application` |  | 31 |
| `ArmSettingsUpdateRequest` | `messages.application` |  | 26 |
| `ArmSettingsUpdateResponse` | `messages.application` |  | 20 |
| `BulkQuoteMessage` | `messages.application` |  | 9+ |
| `BulkQuoteResponse` | `messages.application` |  | 19+ |
| `CancelNotification` | `messages.application` |  | 36 |
| `EnhancedQuoteEQuoteMessage` | `messages.application` |  | 31 |
| `EnhancedQuoteEQuoteResponse` | `messages.application` |  | 17 |
| `ExecutionNotification` | `messages.application` |  | 49 |
| `GoodbyePacket` | `messages.session` | `'G'` | 1+ |
| `LoginRequest` | `messages.session` | `'L'` | 35 |
| `LoginResponse` | `messages.session` | `'R'` | 10 |
| `LogoutRequest` | `messages.session` | `'X'` | 1+ |
| `MassQuoteCancelRequest` | `messages.application` |  | 19 |
| `MassQuoteCancelResponse` | `messages.application` |  | 9 |
| `ProductTradingStatusNotification` | `messages.application` |  | 21 |
| `QuoteProtectionResetRequest` | `messages.application` |  | 19 |
| `QuoteProtectionResetResponse` | `messages.application` |  | 9 |
| `QuoteProtectionTriggerNotification` | `messages.application` |  | 24 |
| `QuoteWidthReliefNotification` | `messages.application` |  | 23 |
| `RetransmissionRequest` | `messages.session` | `'A'` | 16 |
| `SeriesUpdate` | `messages.application` |  | 76 |
| `SystemStateNotification` | `messages.application` |  | 18 |
| `TestPacket` | `messages.session` | `'T'` | 0+ |
| `UnderlyingTradingStatusNotification` | `messages.application` |  | 29 |
| `ValidQuoteWidthForOpening` | `messages.application` |  | 21 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-miaxoptions-expressinterface-mei-v1-8:build
```

