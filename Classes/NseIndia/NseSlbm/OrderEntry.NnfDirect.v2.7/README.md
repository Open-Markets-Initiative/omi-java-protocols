# National Stock Exchange of India Ltd Order Entry NnfDirect v2.7

Generated Java parser for NseIndia Order Entry NnfDirect v2.7.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [NSE Securities Lending and Borrowing Market](..).

## Usage

Gradle project `:nseindia-nseslbm-orderentry-nnfdirect-v2-7` builds package `omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.BoardLotOutMessage;

BoardLotOutMessage message = new BoardLotOutMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BoardLotOutMessage` | `messages.application` |  | 174 |
| `BoxSignOffMessage` | `messages.application` |  | 2 |
| `BoxSignOnRequestMessage` | `messages.application` |  | 20 |
| `BoxSignOnResponseMessage` | `messages.application` |  | 12 |
| `CancelNegotiatedOrderMessage` | `messages.application` |  | 174 |
| `CancellationOfOrdersInBatchMessage` | `messages.application` |  | 174 |
| `ControlMessageToTraderMessage` | `messages.application` |  | 249 |
| `ErrorResponseMessage` | `messages.application` |  | 140 |
| `GatewayRouterRequestMessage` | `messages.application` |  | 8 |
| `GatewayRouterResponseMessage` | `messages.application` |  | 84 |
| `LogonRequestMessage` | `messages.application` |  | 172 |
| `MarketPriceConfirmationResponseMessage` | `messages.application` |  | 174 |
| `MessageDownloadDataMessage` | `messages.application` |  | 0 |
| `MessageDownloadRequestMessage` | `messages.application` |  | 8 |
| `NegotiatedOrderEnteredByCounterPartyMessage` | `messages.application` |  | 174 |
| `NegotiatedOrderToRegularLotMessage` | `messages.application` |  | 174 |
| `OrderCancellationConfirmationResponseMessage` | `messages.application` |  | 174 |
| `OrderCancellationErrorResponseMessage` | `messages.application` |  | 174 |
| `OrderCancellationRequestMessage` | `messages.application` |  | 174 |
| `OrderCancellationResponseMessage` | `messages.application` |  | 174 |
| `OrderConfirmationResponseMessage` | `messages.application` |  | 174 |
| `OrderEntryRequestMessage` | `messages.application` |  | 174 |
| `OrderErrorResponseMessage` | `messages.application` |  | 174 |
| `OrderFreezeResponseMessage` | `messages.application` |  | 174 |
| `OrderModificationConfirmationResponseMessage` | `messages.application` |  | 174 |
| `OrderModificationErrorResponseMessage` | `messages.application` |  | 174 |
| `OrderModificationRequestMessage` | `messages.application` |  | 174 |
| `OrderModificationResponseMessage` | `messages.application` |  | 174 |
| `PartialSystemInformationResponseMessage` | `messages.application` |  | 48 |
| `SecureBoxRegistrationRequestMessage` | `messages.application` |  | 2 |
| `StopLossOrderTriggeringMessage` | `messages.application` |  | 114 |
| `SystemInformationResponseMessage` | `messages.application` |  | 48 |
| `TradeCancellationConfirmationResponseMessage` | `messages.application` |  | 114 |
| `TradeCancellationErrorMessage` | `messages.application` |  | 74 |
| `TradeCancellationRejectionMessage` | `messages.application` |  | 114 |
| `TradeCancellationRequestMessage` | `messages.application` |  | 74 |
| `TradeCancellationRequestedResponseMessage` | `messages.application` |  | 74 |
| `TradeConfirmationMessage` | `messages.application` |  | 114 |
| `TradeModificationConfirmationMessage` | `messages.application` |  | 114 |
| `TradeModificationRejectionMessage` | `messages.application` |  | 114 |
| `TradeModificationRequestMessage` | `messages.application` |  | 74 |
| `TradeModificationRequestedResponseMessage` | `messages.application` |  | 74 |
| `UpdateLocalDatabaseDataMessage` | `messages.application` |  | 0 |
| `UpdateLocalDatabaseHeaderMessage` | `messages.application` |  | 2 |
| `UpdateLocalDatabaseRequestMessage` | `messages.application` |  | 18 |
| `UpdateLocalDatabaseTrailerMessage` | `messages.application` |  | 2 |
| `SystemInformationRequestMessage` | `messages.session` |  | 0 |
| `LogoffRequestMessage` | `messages.session` |  | 0 |
| `HeartbeatMessage` | `messages.session` |  | 0 |
| `MessageDownloadHeaderMessage` | `messages.session` |  | 0 |
| `MessageDownloadTrailerMessage` | `messages.session` |  | 0 |
| `LogoffConfirmationResponseMessage` | `messages.session` |  | 0 |
| `SecureBoxRegistrationResponseMessage` | `messages.session` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nseindia-nseslbm-orderentry-nnfdirect-v2-7:build
```

Run the round trip alone:

```
gradle :nseindia-nseslbm-orderentry-nnfdirect-v2-7:roundTrip
```

