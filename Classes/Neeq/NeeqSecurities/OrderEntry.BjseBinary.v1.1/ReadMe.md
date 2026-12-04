# National Equities Exchange and Quotations Neeq Order Entry BjseBinary v1.1

Generated Java parser for Neeq Neeq Order Entry BjseBinary v1.1.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [National Equities Exchange and Quotations](..).

## Usage

Gradle project `:neeq-neeqsecurities-orderentry-bjsebinary-v1-1` builds package `omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.messages.application.AfterHoursBlockTradeTradeCaptureReportAckMessage;

AfterHoursBlockTradeTradeCaptureReportAckMessage message = new AfterHoursBlockTradeTradeCaptureReportAckMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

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
| `PlatformInfoMessage` | `messages.application` |  | 6 |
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
| `ReportSynchronizationMessage` | `messages.application` |  | 4 |
| `SubscriptionExecutionReportMessage` | `messages.application` |  | 189 |
| `SubscriptionNewOrderMessage` | `messages.application` |  | 109 |
| `TenderOfferAcceptanceExecutionReportMessage` | `messages.application` |  | 189 |
| `TenderOfferAcceptanceNewOrderMessage` | `messages.application` |  | 109 |
| `TradingSessionStatusMessage` | `messages.application` |  | 42 |
| `HeartbeatMessage` | `messages.application` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :neeq-neeqsecurities-orderentry-bjsebinary-v1-1:build
```

Run the round trip alone:

```
gradle :neeq-neeqsecurities-orderentry-bjsebinary-v1-1:roundTrip
```

