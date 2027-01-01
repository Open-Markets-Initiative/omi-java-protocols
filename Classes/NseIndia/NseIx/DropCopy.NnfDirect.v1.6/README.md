# National Stock Exchange of India Ltd Drop Copy NnfDirect v1.6

Generated Java parser for NseIndia Drop Copy NnfDirect v1.6.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [NSE International Exchange](..).

## Usage

Gradle project `:nseindia-nseix-dropcopy-nnfdirect-v1-6` builds package `omi.nseindia.nseix.dropcopy.nnfdirect.v1_6`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.BatchOrderCancelMessage;

BatchOrderCancelMessage message = new BatchOrderCancelMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BatchOrderCancelMessage` | `messages.application` |  | 276 |
| `BatchSpreadOrderCancelMessage` | `messages.application` |  | 440 |
| `BoardLotOutMessage` | `messages.application` |  | 276 |
| `DcDownloadRequestMessage` | `messages.application` |  | 8 |
| `DcOrdTrdRequestMessage` | `messages.application` |  | 8 |
| `DcOrderRequestMessage` | `messages.application` |  | 8 |
| `FreezeToControlMessage` | `messages.application` |  | 276 |
| `GiveupAppConfirmTmMessage` | `messages.application` |  | 82 |
| `GiveupRejConfirmTmMessage` | `messages.application` |  | 82 |
| `NetOrderErrorMessage` | `messages.application` |  | 276 |
| `NltConfirmationMessage` | `messages.application` |  | 276 |
| `NltCxlConfirmationMessage` | `messages.application` |  | 276 |
| `NltCxlRejectMessage` | `messages.application` |  | 276 |
| `NltModConfirmationMessage` | `messages.application` |  | 276 |
| `NltModRejectMessage` | `messages.application` |  | 276 |
| `NltTradeConfirmationMessage` | `messages.application` |  | 256 |
| `NltTrdCxlConfirmationMessage` | `messages.application` |  | 256 |
| `NltTrdCxlRejectMessage` | `messages.application` |  | 256 |
| `NltTrdModConfirmationMessage` | `messages.application` |  | 256 |
| `NltTrdModRejectMessage` | `messages.application` |  | 256 |
| `OrderCancelConfirmationMessage` | `messages.application` |  | 276 |
| `OrderCancelOutMessage` | `messages.application` |  | 276 |
| `OrderCancelRejectMessage` | `messages.application` |  | 276 |
| `OrderConfirmationMessage` | `messages.application` |  | 276 |
| `OrderErrorMessage` | `messages.application` |  | 276 |
| `OrderModConfirmationMessage` | `messages.application` |  | 276 |
| `OrderModOutMessage` | `messages.application` |  | 276 |
| `OrderModRejectMessage` | `messages.application` |  | 276 |
| `SignOnOutMessage` | `messages.application` |  | 174 |
| `SignonInMessage` | `messages.application` |  | 174 |
| `SpNetOrderErrorMessage` | `messages.application` |  | 440 |
| `SpOrderErrorMessage` | `messages.application` |  | 440 |
| `SpreadCxlConfirmationMessage` | `messages.application` |  | 440 |
| `SpreadCxlRejectMessage` | `messages.application` |  | 440 |
| `SpreadModConfirmationMessage` | `messages.application` |  | 440 |
| `SpreadModRejectMessage` | `messages.application` |  | 440 |
| `SpreadOrderConfirmationMessage` | `messages.application` |  | 440 |
| `ThrlNetOrderErrorMessage` | `messages.application` |  | 440 |
| `ThrlOrderConfirmationMessage` | `messages.application` |  | 440 |
| `ThrlOrderCxlConfirmationMessage` | `messages.application` |  | 440 |
| `ThrlOrderErrorMessage` | `messages.application` |  | 440 |
| `TradeCancelConfirmMessage` | `messages.application` |  | 256 |
| `TradeCancelRejectMessage` | `messages.application` |  | 256 |
| `TradeConfirmationMessage` | `messages.application` |  | 256 |
| `TradeModifyConfirmMessage` | `messages.application` |  | 256 |
| `TradeModifyRejectMessage` | `messages.application` |  | 256 |
| `TwolNetOrderErrorMessage` | `messages.application` |  | 440 |
| `TwolOrderConfirmationMessage` | `messages.application` |  | 440 |
| `TwolOrderCxlConfirmationMessage` | `messages.application` |  | 440 |
| `TwolOrderErrorMessage` | `messages.application` |  | 440 |
| `HeartbeatMessage` | `messages.session` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nseindia-nseix-dropcopy-nnfdirect-v1-6:build
```

Run the round trip alone:

```
gradle :nseindia-nseix-dropcopy-nnfdirect-v1-6:roundTrip
```

