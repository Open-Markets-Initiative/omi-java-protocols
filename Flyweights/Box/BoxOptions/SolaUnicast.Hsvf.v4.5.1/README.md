# Box Options Market Sola Unicast Hsvf v4.5.1

Generated Java Flyweights parser for Box Sola Unicast Hsvf v4.5.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BOX Options Exchange](..).

## Usage

Gradle project `:flyweights-box-boxoptions-solaunicast-hsvf-v4-5-1` builds package `omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BeginningOfComplexOrderSummaryMessage` | `messages.application` |  | 1 |
| `BeginningOfOptionsSummaryMessage` | `messages.application` |  | 1 |
| `BulletinsMessage` | `messages.application` |  | 82 |
| `CircuitAssuranceMessage` | `messages.application` |  | 6 |
| `ComplexOrderGroupStatusMessage` | `messages.application` |  | 4 |
| `ComplexOrderImprovementProcessBeginningMessageMessage` | `messages.application` |  | 83 |
| `ComplexOrderInitialAndImprovementOrderMessage` | `messages.application` |  | 46 |
| `ComplexOrderInstrumentKeysMessage` | `messages.application` |  | 112+ |
| `ComplexOrderInstrumentTradeMessage` | `messages.application` |  | 68 |
| `ComplexOrderMarketDepthMessage` | `messages.application` |  | 33+ |
| `ComplexOrderMarketSheetInitialAndImprovementOrderMessage` | `messages.application` |  | 80 |
| `ComplexOrderQuoteMessage` | `messages.application` |  | 68 |
| `ComplexOrderSummaryMessage` | `messages.application` |  | 105 |
| `ComplexOrderTradeCancellationMessage` | `messages.application` |  | 60 |
| `ConnectionMessage` | `messages.application` |  | 21+ |
| `EndOfSalesMessage` | `messages.application` |  | 7 |
| `EndOfTransmissionMessage` | `messages.application` |  | 7 |
| `GapSequenceMessage` | `messages.application` |  | 9 |
| `GroupOpeningTimeMessage` | `messages.application` |  | 14 |
| `GroupStatusMessage` | `messages.application` |  | 8 |
| `InitialAndImprovementOrderMessage` | `messages.application` |  | 36 |
| `MarketSheetInitialAndImprovementOrderMessage` | `messages.application` |  | 69 |
| `OptionImprovementProcessBeginningMessage` | `messages.application` |  | 73 |
| `OptionInstrumentKeysMessage` | `messages.application` |  | 108 |
| `OptionMarketDepthMessage` | `messages.application` |  | 23+ |
| `OptionQuoteMessage` | `messages.application` |  | 57 |
| `OptionRequestForQuoteMessage` | `messages.application` |  | 29 |
| `OptionSummaryMessage` | `messages.application` |  | 116 |
| `OptionTradeCancellationMessage` | `messages.application` |  | 57 |
| `OptionTradeMessage` | `messages.application` |  | 65 |
| `SystemTimestampMessage` | `messages.application` |  | 9 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-box-boxoptions-solaunicast-hsvf-v4-5-1:build
```

