# Box Options Market Binary Retransmission BoxBinary v1.0

Generated Java Flyweights parser for Box Binary Retransmission BoxBinary v1.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BOX Options Exchange](..).

## Usage

Gradle project `:flyweights-box-boxoptions-binaryretransmission-boxbinary-v1-0` builds package `omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `Complex1SidedQuoteLongMessage` | `messages.application` | `'P'` | 32 |
| `Complex2SidedQuoteLongMessage` | `messages.application` | `'<'` | 56 |
| `ComplexFlexInstrumentMessage` | `messages.application` | `'\u001A'` | 64+ |
| `ComplexMarketDepthLongMessage` | `messages.application` | `'('` | 8+ |
| `ComplexNonFlexInstrumentMessage` | `messages.application` | `'\u0019'` | 64+ |
| `ComplexOrderAuctionMessage` | `messages.application` | `'i'` | 48 |
| `ComplexOrderExpositionMessage` | `messages.application` | `'j'` | 48 |
| `ComplexOrderTradeCancelMessage` | `messages.application` | `'`'` | 48 |
| `ComplexOrderTradeMessage` | `messages.application` | `'_'` | 48 |
| `ErrorMessage` | `messages.application` | `'\f'` | 88 |
| `FlexOptionInstrumentMessage` | `messages.application` | `'\u0015'` | 56 |
| `HeartbeatMessage` | `messages.application` | `'\t'` | 8 |
| `LoginMessage` | `messages.application` | `'\u0001'` | 32 |
| `NonFlexOptionInstrumentMessage` | `messages.application` | `'\u0014'` | 56 |
| `Option1SidedQuoteLongMessage` | `messages.application` | `'F'` | 32 |
| `Option1SidedQuoteShortMessage` | `messages.application` | `'H'` | 16 |
| `Option2SidedQuoteLongMessage` | `messages.application` | `'2'` | 56 |
| `Option2SidedQuoteShortMessage` | `messages.application` | `'4'` | 24 |
| `OptionAuctionMessage` | `messages.application` | `'d'` | 48 |
| `OptionExpositionMessage` | `messages.application` | `'e'` | 48 |
| `OptionMarketDepthLongMessage` | `messages.application` | `'\u001E'` | 8+ |
| `OptionMarketDepthShortMessage` | `messages.application` | `' '` | 8+ |
| `OptionOpeningPriceMessage` | `messages.application` | `':'` | 48 |
| `OptionRequestForQuoteMessage` | `messages.application` | `';'` | 8 |
| `OptionTradeCancelMessage` | `messages.application` | `'['` | 48 |
| `OptionTradeMessage` | `messages.application` | `'Z'` | 48 |
| `RetransmissionLineStatusMessage` | `messages.application` | `'\b'` | 8+ |
| `RetransmissionRequestMessage` | `messages.application` | `'\u0005'` | 24 |
| `TradingStatusMessage` | `messages.application` | `'n'` | 40 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-box-boxoptions-binaryretransmission-boxbinary-v1-0:build
```

