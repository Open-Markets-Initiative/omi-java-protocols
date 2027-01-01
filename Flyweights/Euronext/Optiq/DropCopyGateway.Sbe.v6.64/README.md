# Euronext Drop Copy Gateway Sbe v6.64

Generated Java Flyweights parser for Euronext Drop Copy Gateway Sbe v6.64.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Euronext Optiq](..).

## Usage

Gradle project `:flyweights-euronext-optiq-dropcopygateway-sbe-v6-64` builds package `omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `DcClearBookMessage` | `messages.application` |  | 38 |
| `DcDeclarationNewMessage` | `messages.application` |  | 221 |
| `DcMarketStatusChangeMessage` | `messages.application` |  | 79 |
| `DcPriceUpdateMessage` | `messages.application` |  | 67 |
| `DcQuoteMessage` | `messages.application` |  | 83+ |
| `DcQuoteRequestMessage` | `messages.application` |  | 143+ |
| `DcShortDeclarationCancelMessage` | `messages.application` |  | 107 |
| `DcShortDeclarationFillMessage` | `messages.application` |  | 228 |
| `DcShortDeclarationRejectMessage` | `messages.application` |  | 102 |
| `DcShortOrderRejectMessage` | `messages.application` |  | 117+ |
| `DcShortTradeCancellationMessage` | `messages.application` |  | 77 |
| `DcShortTradeDeclarationCancellationMessage` | `messages.application` |  | 61 |
| `DcShortTradeDeclarationMessage` | `messages.application` |  | 61+ |
| `DcStaticCollarsMessage` | `messages.application` |  | 27+ |
| `DcTradeBustDeclarationMessage` | `messages.application` |  | 208 |
| `DcTradeMessage` | `messages.application` |  | 82+ |
| `DcafqrfeMessage` | `messages.application` |  | 59 |
| `LongOrderMessage` | `messages.application` |  | 300+ |
| `TradeBustNotificationMessage` | `messages.application` |  | 241+ |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-euronext-optiq-dropcopygateway-sbe-v6-64:build
```

