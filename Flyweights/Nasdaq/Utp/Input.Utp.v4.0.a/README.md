# National Association of Securities Dealers Automated Quotations (Nasdaq) Utp v4.0.a

Generated Java Flyweights parser for Nasdaq Utp v4.0.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Unlisted Trading Privileges Plan](..).

## Usage

Gradle project `:flyweights-nasdaq-utp-input-utp-v4-0-a` builds package `omi.flyweights.nasdaq.utp.input.utp.v4_0_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AsOfTradeReportMessage` | `messages.application` | `'H'` | 70 |
| `AuctionCollarMessage` | `messages.application` | `'E'` | 66 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `EndOfDayMessage` | `messages.application` | `'F'` | 10 |
| `EndOfParticipantReportingMessage` | `messages.application` | `'G'` | 26 |
| `ExchangeCombinedQuoteMessageLongFormMessage` | `messages.application` | `'K'` | 67+ |
| `ExchangeCombinedQuoteMessageShortFormMessage` | `messages.application` | `'P'` | 45+ |
| `ExchangeOddLotQuoteMessageLongFormMessage` | `messages.application` | `'J'` | 41+ |
| `ExchangeOddLotQuoteMessageShortFormMessage` | `messages.application` | `'O'` | 35+ |
| `FinraAdfCombinedQuoteMessageWithBbo` | `messages.application` | `'R'` | 112+ |
| `FinraAdfOddLotQuotationMessage` | `messages.application` | `'H'` | 49+ |
| `FinraProtectedQuoteMessageWithBboInfoMessage` | `messages.application` | `'G'` | 107 |
| `FinraProtectedQuoteMessageWithoutBboInfoMessage` | `messages.application` | `'F'` | 75 |
| `FractionalAsOfTradeReportMessage` | `messages.application` | `'Q'` | 74 |
| `FractionalRegularTradeReportMessage` | `messages.application` | `'K'` | 73 |
| `FractionalTradeCancelErrorMessage` | `messages.application` | `'O'` | 74 |
| `FractionalTradeCorrectionMessage` | `messages.application` | `'P'` | 100 |
| `GeneralAdministrativeMessage` | `messages.application` | `'A'` | 28+ |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `MarketCenterMassTradingActionMessage` | `messages.application` | `'U'` | 57 |
| `MarketCenterTradingActionMessage` | `messages.application` | `'J'` | 46 |
| `MarketClosedMessage` | `messages.application` | `'Y'` | 26 |
| `MarketOpenMessage` | `messages.application` | `'X'` | 26 |
| `OpeningReferenceMidpointPriceMessage` | `messages.application` | `'M'` | 45 |
| `ProtectedExchangeQuoteMessageLongFormMessage` | `messages.application` | `'L'` | 63 |
| `ProtectedExchangeQuoteMessageShortFormMessage` | `messages.application` | `'Q'` | 41 |
| `RegShoShortSalePriceTestRestrictedIndicatorMessage` | `messages.application` | `'V'` | 38 |
| `RegularTradeReportMessage` | `messages.application` | `'E'` | 69 |
| `RejectMessage` | `messages.application` | `'R'` | 29 |
| `ReturnGeneralAdministrativeMessage` | `messages.application` | `'A'` | 12+ |
| `ReturnMarketCenterTradingActionAcknowledgementMessage` | `messages.application` | `'J'` | 30 |
| `ReturnMarketClosedMessage` | `messages.application` | `'Y'` | 10 |
| `ReturnMarketOpenMessage` | `messages.application` | `'X'` | 10 |
| `SequenceAcknowledgementMessage` | `messages.application` | `'K'` | 26 |
| `SequenceInquiryMessage` | `messages.application` | `'C'` | 26 |
| `SequenceInquiryResponseMessage` | `messages.application` | `'C'` | 27 |
| `StartOfDayMessage` | `messages.application` | `'E'` | 10 |
| `SymbolStateInquiryMessage` | `messages.application` | `'S'` | 37 |
| `SymbolStateInquiryResponseMessage` | `messages.application` | `'S'` | 30 |
| `T1AdjustedClosingPriceMessage` | `messages.application` | `'N'` | 45 |
| `TradeCancelErrorMessage` | `messages.application` | `'I'` | 70 |
| `TradeCorrectionMessage` | `messages.application` | `'J'` | 92 |
| `TradingActionMessage` | `messages.application` | `'O'` | 56 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Participant Input Warning Message: its layout is not one the Classes target can lay out either
- Sequenced Data Packet: its layout is not one the Classes target can lay out either
- Unsequenced Data Packet: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-utp-input-utp-v4-0-a:build
```

