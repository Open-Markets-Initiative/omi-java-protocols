# National Equities Exchange and Quotations Neeq Order Entry BjseBinary v1.1

Generated Java Flyweights parser for Neeq Neeq Order Entry BjseBinary v1.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [National Equities Exchange and Quotations](..).

## Usage

Gradle project `:flyweights-neeq-neeqsecurities-orderentry-bjsebinary-v1-1` builds package `omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AfterHoursBlockTradeTradeCaptureReportAckMessage` | `messages.application` |  | 204 |
| `AfterHoursBlockTradeTradeCaptureReportConfirmationMessage` | `messages.application` |  | 190 |
| `AfterHoursBlockTradeTradeCaptureReportMessage` | `messages.application` |  | 150 |
| `BondSpotMatchingExecutionReportMessage` | `messages.application` |  | 209 |
| `BondSpotMatchingNewOrderMessage` | `messages.application` |  | 131 |
| `BondSpotMatchingTradeExecutionReportMessage` | `messages.application` |  | 175 |
| `BondSpotNegotiatedTradeCaptureReportAckMessage` | `messages.application` |  | 348 |
| `BondSpotNegotiatedTradeCaptureReportConfirmationMessage` | `messages.application` |  | 334 |
| `BondSpotNegotiatedTradeCaptureReportMessage` | `messages.application` |  | 294 |
| `BusinessRejectMessage` | `messages.application` |  | 103 |
| `CancelRejectMessage` | `messages.application` |  | 150 |
| `CentralizedAuctionExecutionReportMessage` | `messages.application` |  | 209 |
| `CentralizedAuctionNewOrderMessage` | `messages.application` |  | 129 |
| `CentralizedAuctionTradeExecutionReportMessage` | `messages.application` |  | 173 |
| `ConversionExecutionReportMessage` | `messages.application` |  | 189 |
| `ConversionNewOrderMessage` | `messages.application` |  | 109 |
| `InquiryExecutionReportMessage` | `messages.application` |  | 189 |
| `InquiryNewOrderMessage` | `messages.application` |  | 109 |
| `LogonMessage` | `messages.application` |  | 92 |
| `LogoutMessage` | `messages.application` |  | 204 |
| `MarketMakingMutualTradeConfirmationTradeCaptureReportAckMessage` | `messages.application` |  | 203 |
| `MarketMakingMutualTradeConfirmationTradeCaptureReportConfirmationMessage` | `messages.application` |  | 189 |
| `MarketMakingMutualTradeConfirmationTradeCaptureReportMessage` | `messages.application` |  | 149 |
| `MutualTradeConfirmationTradeCaptureReportAckMessage` | `messages.application` |  | 203 |
| `MutualTradeConfirmationTradeCaptureReportConfirmationMessage` | `messages.application` |  | 189 |
| `MutualTradeConfirmationTradeCaptureReportMessage` | `messages.application` |  | 149 |
| `OrderCancelRequestMessage` | `messages.application` |  | 121 |
| `PlatformStateInfoMessage` | `messages.application` |  | 4 |
| `PutBackExecutionReportMessage` | `messages.application` |  | 189 |
| `PutBackNewOrderMessage` | `messages.application` |  | 109 |
| `RefinancingSecuritiesLendingAgreedTradeCaptureReportAckMessage` | `messages.application` |  | 208 |
| `RefinancingSecuritiesLendingAgreedTradeCaptureReportConfirmationMessage` | `messages.application` |  | 198 |
| `RefinancingSecuritiesLendingAgreedTradeCaptureReportMessage` | `messages.application` |  | 154 |
| `RefinancingSecuritiesLendingNonAgreedExecutionReportMessage` | `messages.application` |  | 194 |
| `RefinancingSecuritiesLendingNonAgreedNewOrderMessage` | `messages.application` |  | 114 |
| `RefinancingSecuritiesLendingNonAgreedTradeExecutionReportMessage` | `messages.application` |  | 181 |
| `ReportFinishedMessage` | `messages.application` |  | 14 |
| `SubscriptionExecutionReportMessage` | `messages.application` |  | 189 |
| `SubscriptionNewOrderMessage` | `messages.application` |  | 109 |
| `TenderOfferAcceptanceExecutionReportMessage` | `messages.application` |  | 189 |
| `TenderOfferAcceptanceNewOrderMessage` | `messages.application` |  | 109 |
| `TradingSessionStatusMessage` | `messages.application` |  | 42 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Platform Info Message: 'Partitions' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Report Synchronization Message: 'Partition Reports' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-neeq-neeqsecurities-orderentry-bjsebinary-v1-1:build
```

