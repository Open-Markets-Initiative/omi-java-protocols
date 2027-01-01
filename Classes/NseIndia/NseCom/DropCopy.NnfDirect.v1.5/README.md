# National Stock Exchange of India Ltd Drop Copy NnfDirect v1.5

Generated Java parser for NseIndia Drop Copy NnfDirect v1.5.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [NSE Commodity Derivatives](..).

## Usage

Gradle project `:nseindia-nsecom-dropcopy-nnfdirect-v1-5` builds package `omi.nseindia.nsecom.dropcopy.nnfdirect.v1_5`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nseindia.nsecom.dropcopy.nnfdirect.v1_5.messages.application.DcDownloadRequestMessage;

DcDownloadRequestMessage message = new DcDownloadRequestMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `DcDownloadRequestMessage` | `messages.application` |  | 8 |
| `GiveupAppConfirmTmMessage` | `messages.application` |  | 82 |
| `GiveupRejConfirmTmMessage` | `messages.application` |  | 82 |
| `SignOnOutMessage` | `messages.application` |  | 238 |
| `SignonInMessage` | `messages.application` |  | 238 |
| `TradeCancelConfirmMessage` | `messages.application` |  | 256 |
| `TradeCancelRejectMessage` | `messages.application` |  | 256 |
| `TradeConfirmationMessage` | `messages.application` |  | 256 |
| `TradeModifyConfirmMessage` | `messages.application` |  | 256 |
| `TradeModifyRejectMessage` | `messages.application` |  | 256 |
| `HeartbeatMessage` | `messages.session` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nseindia-nsecom-dropcopy-nnfdirect-v1-5:build
```

Run the round trip alone:

```
gradle :nseindia-nsecom-dropcopy-nnfdirect-v1-5:roundTrip
```

