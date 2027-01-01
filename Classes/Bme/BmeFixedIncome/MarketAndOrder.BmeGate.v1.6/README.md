# Bolsas y Mercados Españoles BME Fixed Income Market And Order BmeGate v1.6

Generated Java parser for Bme BME Fixed Income Market And Order BmeGate v1.6.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [BME Fixed Income](..).

## Usage

Gradle project `:bme-bmefixedincome-marketandorder-bmegate-v1-6` builds package `omi.bme.bmefixedincome.marketandorder.bmegate.v1_6`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application.BusinessMessageRejectMessage;

BusinessMessageRejectMessage message = new BusinessMessageRejectMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessMessageRejectMessage` | `messages.application` |  | 83 |
| `ExecutionPrivateInformation1LegBuyMarketOrderMessage` | `messages.application` |  | 163 |
| `ExecutionPrivateInformation1LegSellMarketOrderMessage` | `messages.application` |  | 163 |
| `ExecutionPrivateInformation2LegsMessage` | `messages.application` |  | 184 |
| `HeartbeatMessage` | `messages.application` |  | 4 |
| `IndicationOfInterestMessage` | `messages.application` |  | 35 |
| `LogonMessage` | `messages.application` |  | 53 |
| `LogonResponseMessage` | `messages.application` |  | 26 |
| `LogoutResponseMessage` | `messages.application` |  | 5 |
| `MassOrderquoteCancellationCompletionMessage` | `messages.application` |  | 19 |
| `MassOrderquoteCancellationMessage` | `messages.application` |  | 48 |
| `MassOrderquoteCancellationRejectMessage` | `messages.application` |  | 14 |
| `NetworkStatusMessage` | `messages.application` |  | 5 |
| `NewQuoteMessage` | `messages.application` |  | 34 |
| `NewsMessage` | `messages.application` |  | 82 |
| `OrderAndQuoteClientDataMessage` | `messages.application` |  | 64 |
| `OrderAndQuoteClientDataParametersAckNackMessage` | `messages.application` |  | 69 |
| `OrderBookClearMessage` | `messages.application` |  | 16 |
| `OrderCancelRejectMessage` | `messages.application` |  | 23 |
| `OrderCancellationMarketMemberMessage` | `messages.application` |  | 24 |
| `OrderCancellationRequestMessage` | `messages.application` |  | 12 |
| `OrderMarketPreTransparencyInformationMessage` | `messages.application` |  | 49 |
| `QuoteCancellationMarketMemberMessage` | `messages.application` |  | 24 |
| `QuoteCancellationRequestMessage` | `messages.application` |  | 10 |
| `QuoteMarketPreTransparencyInformationMessage` | `messages.application` |  | 72 |
| `QuoteModificationRequestMessage` | `messages.application` |  | 26 |
| `QuoteStatusMessage` | `messages.application` |  | 108 |
| `RejectMessage` | `messages.application` |  | 70 |
| `RfqMarketPreTransparencyInformationMessage` | `messages.application` |  | 189 |
| `SecurityListCancellationReportMessage` | `messages.application` |  | 50 |
| `SecurityListMessage` | `messages.application` |  | 450 |
| `SecurityListUpdateReportMessage` | `messages.application` |  | 450 |
| `SecurityStatusMessage` | `messages.application` |  | 59 |
| `SimpleNewOrderMessage` | `messages.application` |  | 28 |
| `SimpleNewOrderWithClientDataMessage` | `messages.application` |  | 84 |
| `SimpleOrderModificationMessage` | `messages.application` |  | 27 |
| `SimpleOrderModificationWithClientDataMessage` | `messages.application` |  | 83 |
| `SimpleOrderStatusMessage` | `messages.application` |  | 70 |
| `StatisticsMessage` | `messages.application` |  | 17 |
| `TopOfBookMessage` | `messages.application` |  | 60 |
| `TradeMarketPostTransparencyInformationFullDepthMessage` | `messages.application` |  | 142 |
| `TradeMarketPostTransparencyInformationTopOfBookMessage` | `messages.application` |  | 78 |
| `TradeTradeAmendmentOrCancellation1LegBuyPrivateInformationMessage` | `messages.application` |  | 255 |
| `TradeTradeAmendmentOrCancellation1LegSellPrivateInformationMessage` | `messages.application` |  | 255 |
| `TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage` | `messages.application` |  | 367 |
| `TradeTradeAmendmentOrCancellationMessage` | `messages.application` |  | 125 |
| `TradingSessionStatusMessage` | `messages.application` |  | 15 |
| `LogoutMessage` | `messages.application` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :bme-bmefixedincome-marketandorder-bmegate-v1-6:build
```

Run the round trip alone:

```
gradle :bme-bmefixedincome-marketandorder-bmegate-v1-6:roundTrip
```

