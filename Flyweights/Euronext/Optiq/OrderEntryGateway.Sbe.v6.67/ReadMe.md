# Euronext Order Entry Gateway Sbe v6.67

Generated Java Flyweights parser for Euronext Order Entry Gateway Sbe v6.67.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Euronext Optiq](..).

## Usage

Gradle project `:flyweights-euronext-optiq-orderentrygateway-sbe-v6-67` builds package `omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_67`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AskForQuoteMessage` | `messages.application` |  | 18 |
| `ClearBookMessage` | `messages.application` |  | 17 |
| `CollarBreachConfirmationMessage` | `messages.application` |  | 57 |
| `DeclarationCancelAndRefusalMessage` | `messages.application` |  | 58 |
| `FundPriceInputAckMessage` | `messages.application` |  | 34 |
| `FundPriceInputMessage` | `messages.application` |  | 42 |
| `LiquidityProviderCommandMessage` | `messages.application` |  | 42 |
| `LogonAckMessage` | `messages.application` |  | 12 |
| `LogonMessage` | `messages.application` |  | 19 |
| `LogonRejectMessage` | `messages.application` |  | 17 |
| `LogoutMessage` | `messages.application` |  | 1 |
| `MmSignInAckMessage` | `messages.application` |  | 150 |
| `MmSignInMessage` | `messages.application` |  | 102 |
| `OpenOrderRequestMessage` | `messages.application` |  | 58 |
| `OwnershipRequestAckMessage` | `messages.application` |  | 43 |
| `OwnershipRequestMessage` | `messages.application` |  | 64 |
| `PriceInputMessage` | `messages.application` |  | 50 |
| `RequestForExecutionMessage` | `messages.application` |  | 17 |
| `RequestForImpliedExecutionMessage` | `messages.application` |  | 50 |
| `RfqMatchingStatusMessage` | `messages.application` |  | 76 |
| `RfqNotificationMessage` | `messages.application` |  | 96 |
| `RfqlpMatchingStatusMessage` | `messages.application` |  | 66 |
| `SecurityDefinitionAckMessage` | `messages.application` |  | 80 |
| `SynchronizationTimeMessage` | `messages.application` |  | 22 |
| `TechnicalRejectMessage` | `messages.application` |  | 17 |
| `TradeBustNotificationMessage` | `messages.application` |  | 113 |
| `WaveForLiquidityMessage` | `messages.application` |  | 55 |
| `WaveForLiquidityNotificationMessage` | `messages.application` |  | 111 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Ack Message: 'Mifid Fields Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Replace Message: its layout is not one the Classes target can lay out either
- Cancel Request Message: its layout is not one the Classes target can lay out either
- Cross Order Message: 'Free Text Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Declaration Entry Ack Message: its layout is not one the Classes target can lay out either
- Declaration Entry Message: its layout is not one the Classes target can lay out either
- Declaration Entry Reject Message: its layout is not one the Classes target can lay out either
- Declaration Notice Message: its layout is not one the Classes target can lay out either
- Fill Message: 'Fill Optional Field Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Instrument Synchronization List Message: 'Instrument Synchronization Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Kill Message: 'Mifid Fields Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Cancel Ack Message: 'Mifid Fields Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Cancel Message: its layout is not one the Classes target can lay out either
- Mm Protection Ack Message: 'Mmp Ack Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Mm Protection Request Message: 'Mmp Request Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Message: its layout is not one the Classes target can lay out either
- New Wholesale Order Message: 'Wholesale Legs Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Ack Message: 'Quote Acks Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Request Message: 'Free Text Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Quotes Message: 'Mifid Short Codes Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Reject Message: 'Collar Fields Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Rfq Audit Message: 'Rfq Counterparts Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Definition Request Message: 'Strategy Legs Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- User Notification Message: its layout is not one the Classes target can lay out either
- Wholesale Order Ack Message: 'Wholesale Ack Legs Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-euronext-optiq-orderentrygateway-sbe-v6-67:build
```

