# Euronext Order Entry Gateway Sbe v6.70

Generated Java Flyweights parser for Euronext Order Entry Gateway Sbe v6.70.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Euronext Optiq](..).

## Usage

Gradle project `:flyweights-euronext-optiq-orderentrygateway-sbe-v6-70` builds package `omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AckMessage` | `messages.application` |  | 137+ |
| `AskForQuoteMessage` | `messages.application` |  | 18 |
| `ClearBookMessage` | `messages.application` |  | 17 |
| `CollarBreachConfirmationMessage` | `messages.application` |  | 57 |
| `CrossOrderMessage` | `messages.application` |  | 76+ |
| `DeclarationCancelAndRefusalMessage` | `messages.application` |  | 58 |
| `FillMessage` | `messages.application` |  | 126+ |
| `FundPriceInputAckMessage` | `messages.application` |  | 34 |
| `FundPriceInputMessage` | `messages.application` |  | 42 |
| `InstrumentSynchronizationListMessage` | `messages.application` |  | 16+ |
| `KillMessage` | `messages.application` |  | 104+ |
| `LiquidityProviderCommandMessage` | `messages.application` |  | 42 |
| `LogonAckMessage` | `messages.application` |  | 12 |
| `LogonMessage` | `messages.application` |  | 19 |
| `LogonRejectMessage` | `messages.application` |  | 17 |
| `LogoutMessage` | `messages.application` |  | 1 |
| `MassCancelAckMessage` | `messages.application` |  | 118+ |
| `MmProtectionAckMessage` | `messages.application` |  | 88+ |
| `MmProtectionRequestMessage` | `messages.application` |  | 40+ |
| `MmSignInAckMessage` | `messages.application` |  | 150 |
| `MmSignInMessage` | `messages.application` |  | 102 |
| `NewWholesaleOrderMessage` | `messages.application` |  | 66+ |
| `OpenOrderRequestMessage` | `messages.application` |  | 58 |
| `OwnershipRequestAckMessage` | `messages.application` |  | 43 |
| `OwnershipRequestMessage` | `messages.application` |  | 64 |
| `PriceInputMessage` | `messages.application` |  | 50 |
| `QuoteAckMessage` | `messages.application` |  | 85+ |
| `QuoteRequestMessage` | `messages.application` |  | 120+ |
| `QuotesMessage` | `messages.application` |  | 46+ |
| `RejectMessage` | `messages.application` |  | 100+ |
| `RequestForExecutionMessage` | `messages.application` |  | 17 |
| `RequestForImpliedExecutionMessage` | `messages.application` |  | 50 |
| `RfqAuditMessage` | `messages.application` |  | 59+ |
| `RfqMatchingStatusMessage` | `messages.application` |  | 76 |
| `RfqNotificationMessage` | `messages.application` |  | 96 |
| `RfqlpMatchingStatusMessage` | `messages.application` |  | 66 |
| `SecurityDefinitionAckMessage` | `messages.application` |  | 80 |
| `SecurityDefinitionRequestMessage` | `messages.application` |  | 35+ |
| `SynchronizationTimeMessage` | `messages.application` |  | 22 |
| `TechnicalRejectMessage` | `messages.application` |  | 17 |
| `TradeBustNotificationMessage` | `messages.application` |  | 113 |
| `WaveForLiquidityMessage` | `messages.application` |  | 55 |
| `WaveForLiquidityNotificationMessage` | `messages.application` |  | 111 |
| `WholesaleOrderAckMessage` | `messages.application` |  | 117+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Cancel Replace Message: its layout is not one the Classes target can lay out either
- Cancel Request Message: its layout is not one the Classes target can lay out either
- Declaration Entry Ack Message: its layout is not one the Classes target can lay out either
- Declaration Entry Message: its layout is not one the Classes target can lay out either
- Declaration Entry Reject Message: its layout is not one the Classes target can lay out either
- Declaration Notice Message: its layout is not one the Classes target can lay out either
- Mass Cancel Message: its layout is not one the Classes target can lay out either
- New Order Message: its layout is not one the Classes target can lay out either
- User Notification Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-euronext-optiq-orderentrygateway-sbe-v6-70:build
```

