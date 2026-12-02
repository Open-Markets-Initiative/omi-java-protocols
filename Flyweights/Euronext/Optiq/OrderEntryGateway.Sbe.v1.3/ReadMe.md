# Euronext Order Entry Gateway Sbe v1.3

Generated Java Flyweights parser for Euronext Order Entry Gateway Sbe v1.3.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Euronext Optiq](..).

## Usage

Gradle project `:flyweights-euronext-optiq-orderentrygateway-sbe-v1-3` builds package `omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AckMessage` | `messages.application` |  | 125 |
| `AskForQuoteMessage` | `messages.application` |  | 18 |
| `CancelRequestMessage` | `messages.application` |  | 59 |
| `CollarBreachConfirmationMessage` | `messages.application` |  | 57 |
| `DeclarationCancelAndRefusalMessage` | `messages.application` |  | 42 |
| `DeclarationEntryAckMessage` | `messages.application` |  | 40 |
| `DeclarationEntryMessage` | `messages.application` |  | 198 |
| `DeclarationEntryRejectMessage` | `messages.application` |  | 35 |
| `DeclarationNoticeMessage` | `messages.application` |  | 201 |
| `FundPriceInputAckMessage` | `messages.application` |  | 34 |
| `FundPriceInputMessage` | `messages.application` |  | 42 |
| `KillMessage` | `messages.application` |  | 99 |
| `LiquidityProviderCommandMessage` | `messages.application` |  | 42 |
| `LogonAckMessage` | `messages.application` |  | 12 |
| `LogonMessage` | `messages.application` |  | 19 |
| `LogonRejectMessage` | `messages.application` |  | 17 |
| `LogoutMessage` | `messages.application` |  | 1 |
| `MassCancelAckMessage` | `messages.application` |  | 108 |
| `MassCancelMessage` | `messages.application` |  | 64 |
| `OpenOrderRequestMessage` | `messages.application` |  | 57 |
| `OwnershipRequestAckMessage` | `messages.application` |  | 42 |
| `OwnershipRequestMessage` | `messages.application` |  | 63 |
| `PriceInputMessage` | `messages.application` |  | 50 |
| `QuoteRequestMessage` | `messages.application` |  | 62 |
| `RequestForExecutionMessage` | `messages.application` |  | 17 |
| `RfqMatchingStatusMessage` | `messages.application` |  | 76 |
| `RfqNotificationMessage` | `messages.application` |  | 86 |
| `SynchronizationTimeMessage` | `messages.application` |  | 22 |
| `TechnicalRejectMessage` | `messages.application` |  | 17 |
| `TradeBustNotificationMessage` | `messages.application` |  | 69 |
| `UserNotificationMessage` | `messages.application` |  | 33 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Cancel Replace Message: 'Free Text Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Fill Message: 'Fill Optional Field Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Synchronization List Message: 'Instrument Synchronization Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Message: 'Free Text Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Ack Message: 'Quote Acks Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Quotes Message: 'Mifid Short Codes Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Reject Message: 'Collar Fields Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-euronext-optiq-orderentrygateway-sbe-v1-3:build
```

