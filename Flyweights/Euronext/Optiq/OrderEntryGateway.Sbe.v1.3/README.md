# Euronext Order Entry Gateway Sbe v1.3

Generated Java Flyweights parser for Euronext Order Entry Gateway Sbe v1.3.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Euronext Optiq](..).

## Usage

Gradle project `:flyweights-euronext-optiq-orderentrygateway-sbe-v1-3` builds package `omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AckMessage` | `messages.application` |  | 125 |
| `AskForQuoteMessage` | `messages.application` |  | 18 |
| `CancelReplaceMessage` | `messages.application` |  | 89+ |
| `CancelRequestMessage` | `messages.application` |  | 59 |
| `CollarBreachConfirmationMessage` | `messages.application` |  | 57 |
| `DeclarationCancelAndRefusalMessage` | `messages.application` |  | 42 |
| `DeclarationEntryAckMessage` | `messages.application` |  | 40 |
| `DeclarationEntryMessage` | `messages.application` |  | 198 |
| `DeclarationEntryRejectMessage` | `messages.application` |  | 35 |
| `DeclarationNoticeMessage` | `messages.application` |  | 201 |
| `FillMessage` | `messages.application` |  | 101+ |
| `FundPriceInputAckMessage` | `messages.application` |  | 34 |
| `FundPriceInputMessage` | `messages.application` |  | 42 |
| `InstrumentSynchronizationListMessage` | `messages.application` |  | 16+ |
| `KillMessage` | `messages.application` |  | 99 |
| `LiquidityProviderCommandMessage` | `messages.application` |  | 42 |
| `LogonAckMessage` | `messages.application` |  | 12 |
| `LogonMessage` | `messages.application` |  | 19 |
| `LogonRejectMessage` | `messages.application` |  | 17 |
| `LogoutMessage` | `messages.application` |  | 1 |
| `MassCancelAckMessage` | `messages.application` |  | 108 |
| `MassCancelMessage` | `messages.application` |  | 64 |
| `NewOrderMessage` | `messages.application` |  | 72+ |
| `OpenOrderRequestMessage` | `messages.application` |  | 57 |
| `OwnershipRequestAckMessage` | `messages.application` |  | 42 |
| `OwnershipRequestMessage` | `messages.application` |  | 63 |
| `PriceInputMessage` | `messages.application` |  | 50 |
| `QuoteAckMessage` | `messages.application` |  | 80+ |
| `QuoteRequestMessage` | `messages.application` |  | 62 |
| `QuotesMessage` | `messages.application` |  | 43+ |
| `RejectMessage` | `messages.application` |  | 96+ |
| `RequestForExecutionMessage` | `messages.application` |  | 17 |
| `RfqMatchingStatusMessage` | `messages.application` |  | 76 |
| `RfqNotificationMessage` | `messages.application` |  | 86 |
| `SynchronizationTimeMessage` | `messages.application` |  | 22 |
| `TechnicalRejectMessage` | `messages.application` |  | 17 |
| `TradeBustNotificationMessage` | `messages.application` |  | 69 |
| `UserNotificationMessage` | `messages.application` |  | 33 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-euronext-optiq-orderentrygateway-sbe-v1-3:build
```

