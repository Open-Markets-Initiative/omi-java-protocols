# Bolsas y Mercados Españoles MEFF Market And Order BmeGate v1.6

Generated Java parser for Bme MEFF Market And Order BmeGate v1.6.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [MEFF](..).

## Usage

Gradle project `:bme-meff-marketandorder-bmegate-v1-6` builds package `omi.bme.meff.marketandorder.bmegate.v1_6`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.bme.meff.marketandorder.bmegate.v1_6.messages.application.BusinessMessageRejectMessage;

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
| `DeltaProtectionParametersAckNackMessage` | `messages.application` |  | 17 |
| `DeltaProtectionParametersMessage` | `messages.application` |  | 12 |
| `ExecutionPrivateInformation1LegBuyMarketOrderMessage` | `messages.application` |  | 124 |
| `ExecutionPrivateInformation1LegSellMarketOrderMessage` | `messages.application` |  | 124 |
| `ExecutionPrivateInformation2LegsMessage` | `messages.application` |  | 144 |
| `FamilyStatusMessage` | `messages.application` |  | 21 |
| `HeartbeatMessage` | `messages.application` |  | 4 |
| `IndicationOfInterestMessage` | `messages.application` |  | 36 |
| `LogonMessage` | `messages.application` |  | 53 |
| `LogonResponseMessage` | `messages.application` |  | 26 |
| `LogoutResponseMessage` | `messages.application` |  | 5 |
| `MassOrderquoteCancellationCompletionMessage` | `messages.application` |  | 18 |
| `MassOrderquoteCancellationMessage` | `messages.application` |  | 18 |
| `MassOrderquoteCancellationRejectMessage` | `messages.application` |  | 14 |
| `NetworkStatusMessage` | `messages.application` |  | 5 |
| `NewQuoteMessage` | `messages.application` |  | 34 |
| `NewsMessage` | `messages.application` |  | 82 |
| `OrderAndQuoteClientDataMessage` | `messages.application` |  | 78 |
| `OrderAndQuoteClientDataParametersAckNackMessage` | `messages.application` |  | 83 |
| `OrderBookClearMessage` | `messages.application` |  | 16 |
| `OrderCancelRejectMessage` | `messages.application` |  | 23 |
| `OrderCancellationMarketMemberMessage` | `messages.application` |  | 24 |
| `OrderCancellationRequestMessage` | `messages.application` |  | 12 |
| `OrderMarketPreTransparencyInformationMessage` | `messages.application` |  | 42 |
| `QuoteCancellationMarketMemberMessage` | `messages.application` |  | 24 |
| `QuoteCancellationRequestMessage` | `messages.application` |  | 10 |
| `QuoteMarketPreTransparencyInformationMessage` | `messages.application` |  | 56 |
| `QuoteModificationRequestMessage` | `messages.application` |  | 26 |
| `QuoteStatusMessage` | `messages.application` |  | 92 |
| `RejectMessage` | `messages.application` |  | 70 |
| `RfqMarketPreTransparencyInformationMessage` | `messages.application` |  | 189 |
| `SecurityListCancellationReportMessage` | `messages.application` |  | 50 |
| `SecurityListMessage` | `messages.application` |  | 713 |
| `SecurityListUpdateReportMessage` | `messages.application` |  | 713 |
| `SecurityStatusMessage` | `messages.application` |  | 34 |
| `SimpleNewOrderMessage` | `messages.application` |  | 28 |
| `SimpleNewOrderWithClientDataMessage` | `messages.application` |  | 98 |
| `SimpleOrderModificationMessage` | `messages.application` |  | 27 |
| `SimpleOrderModificationWithClientDataMessage` | `messages.application` |  | 97 |
| `SimpleOrderStatusMessage` | `messages.application` |  | 62 |
| `StatisticsMessage` | `messages.application` |  | 17 |
| `TopOfBookMessage` | `messages.application` |  | 46 |
| `TradeMarketPostTransparencyInformationFullDepthMessage` | `messages.application` |  | 104 |
| `TradeMarketPostTransparencyInformationTopOfBookMessage` | `messages.application` |  | 54 |
| `TradeTradeAmendmentOrCancellation1LegBuyPrivateInformationMessage` | `messages.application` |  | 255 |
| `TradeTradeAmendmentOrCancellation1LegSellPrivateInformationMessage` | `messages.application` |  | 255 |
| `TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage` | `messages.application` |  | 398 |
| `TradeTradeAmendmentOrCancellationMessage` | `messages.application` |  | 89 |
| `TradingSessionStatusMessage` | `messages.application` |  | 15 |
| `LogoutMessage` | `messages.application` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :bme-meff-marketandorder-bmegate-v1-6:build
```

Run the round trip alone:

```
gradle :bme-meff-marketandorder-bmegate-v1-6:roundTrip
```

