# Miami International Holdings Express Interface Mei v2.12

Generated Java Flyweights parser for Miax Express Interface Mei v2.12.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Options](..).

## Usage

Gradle project `:flyweights-miax-miaxoptions-expressinterface-mei-v2-12` builds package `omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_12`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `Arm2FirmLevelProtectionNotification` | `messages.application` |  | 33 |
| `Arm2UnderlyingLevelProtectionNotification` | `messages.application` |  | 48 |
| `Arm2UnderlyingLevelProtectionSettingsNotification` | `messages.application` |  | 48 |
| `Arm2UnderlyingLevelProtectionSettingsUpdateRequest` | `messages.application` |  | 28 |
| `Arm2UnderlyingLevelProtectionSettingsUpdateResponse` | `messages.application` |  | 20 |
| `CancelNotification` | `messages.application` |  | 36 |
| `ComplexEnhancedQuoteEQuoteMessage` | `messages.application` |  | 59 |
| `ComplexEnhancedQuoteEQuoteResponse` | `messages.application` |  | 17 |
| `ComplexLiquidityProtectionTriggerNotification` | `messages.application` |  | 24 |
| `ComplexStrategyDefinitionNotification` | `messages.application` |  | 37+ |
| `FreeTradingQuoteWidthReliefNotification` | `messages.application` |  | 39 |
| `GoodbyePacket` | `messages.session` | `'G'` | 1+ |
| `LiquidityProtectionResetRequest` | `messages.application` |  | 29 |
| `LiquidityProtectionResetResponse` | `messages.application` |  | 10 |
| `LoginRequest` | `messages.session` | `'L'` | 35 |
| `LoginResponse` | `messages.session` | `'R'` | 10 |
| `LogoutRequest` | `messages.session` | `'X'` | 1+ |
| `MassLiquidityCancelRequestSimpleAndComplex` | `messages.application` |  | 37 |
| `MassLiquidityCancelResponse` | `messages.application` |  | 10 |
| `OpeningQuoteWidthReliefNotification` | `messages.application` |  | 23 |
| `OptionExecutionNotification` | `messages.application` |  | 49 |
| `ProductTradingStatusNotification` | `messages.application` |  | 21 |
| `RetransmissionRequest` | `messages.session` | `'A'` | 16 |
| `SimpleArmProtectionSettingsNotification` | `messages.application` |  | 59 |
| `SimpleArmSettingsUpdateRequest` | `messages.application` |  | 54 |
| `SimpleArmSettingsUpdateResponse` | `messages.application` |  | 20 |
| `SimpleBulkQuoteMessage` | `messages.application` |  | 49+ |
| `SimpleBulkQuoteResponse` | `messages.application` |  | 19+ |
| `SimpleEnhancedQuoteEQuoteMessage` | `messages.application` |  | 43 |
| `SimpleEnhancedQuoteEQuoteResponse` | `messages.application` |  | 17 |
| `SimpleMassQuoteCancelRequest` | `messages.application` |  | 31 |
| `SimpleMassQuoteCancelResponse` | `messages.application` |  | 9 |
| `SimpleQuoteProtectionResetRequest` | `messages.application` |  | 19 |
| `SimpleQuoteProtectionResetResponse` | `messages.application` |  | 9 |
| `SimpleQuoteProtectionTriggerNotification` | `messages.application` |  | 24 |
| `SimpleSeriesUpdate` | `messages.application` |  | 76 |
| `SingleSideLiquidityProtectionResetRequest` | `messages.application` |  | 18 |
| `SingleSideLiquidityProtectionResetResponse` | `messages.application` |  | 13 |
| `SingleSideLiquidityProtectionTriggerNotification` | `messages.application` |  | 27 |
| `SlapProtectionTriggerNotification` | `messages.application` |  | 35 |
| `StockLegExecutionNotification` | `messages.application` |  | 71 |
| `SystemStateNotification` | `messages.application` |  | 18 |
| `TestPacket` | `messages.session` | `'T'` | 0+ |
| `UnderlyingTradingStatusNotification` | `messages.application` |  | 29 |
| `ValidQuoteWidthForFreeTrading` | `messages.application` |  | 37 |
| `ValidQuoteWidthForOpening` | `messages.application` |  | 21 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-miaxoptions-expressinterface-mei-v2-12:build
```

