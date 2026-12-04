# Miami International Holdings Express Interface Mei v1.8

Generated Java Flyweights parser for Miax Express Interface Mei v1.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Options](..).

## Usage

Gradle project `:flyweights-miax-miaxoptions-expressinterface-mei-v1-8` builds package `omi.flyweights.miax.miaxoptions.expressinterface.mei.v1_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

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
| `LoginRequest` | `messages.session` | `'L'` | 35 |
| `LoginResponse` | `messages.session` | `'R'` | 10 |
| `MassQuoteCancelRequest` | `messages.application` |  | 19 |
| `MassQuoteCancelResponse` | `messages.application` |  | 9 |
| `ProductTradingStatusNotification` | `messages.application` |  | 21 |
| `QuoteProtectionResetRequest` | `messages.application` |  | 19 |
| `QuoteProtectionResetResponse` | `messages.application` |  | 9 |
| `QuoteProtectionTriggerNotification` | `messages.application` |  | 24 |
| `QuoteWidthReliefNotification` | `messages.application` |  | 23 |
| `RetransmissionRequest` | `messages.session` | `'A'` | 16 |
| `SystemStateNotification` | `messages.application` |  | 18 |
| `UnderlyingTradingStatusNotification` | `messages.application` |  | 29 |
| `ValidQuoteWidthForOpening` | `messages.application` |  | 21 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Goodbye Packet: 'Logout Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Logout Request: 'Logout Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Series Update: 'Expiration Date' is a TextClock field, which Flyweights does not read yet
- Test Packet: 'Test Text' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-miaxoptions-expressinterface-mei-v1-8:build
```

