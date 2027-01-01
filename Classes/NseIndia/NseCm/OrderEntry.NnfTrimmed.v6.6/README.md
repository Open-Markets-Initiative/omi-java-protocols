# National Stock Exchange of India Ltd Order Entry NnfTrimmed v6.6

Generated Java parser for NseIndia Order Entry NnfTrimmed v6.6.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [NSE Capital Market](..).

## Usage

Gradle project `:nseindia-nsecm-orderentry-nnftrimmed-v6-6` builds package `omi.nseindia.nsecm.orderentry.nnftrimmed.v6_6`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nseindia.nsecm.orderentry.nnftrimmed.v6_6.messages.application.OrderEntryRequestTrimmedMessage;

OrderEntryRequestTrimmedMessage message = new OrderEntryRequestTrimmedMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `OrderEntryRequestTrimmedMessage` | `messages.application` |  | 134 |
| `OrderModifyCancelRequestTrimmedMessage` | `messages.application` |  | 178 |
| `OrderModifyCancelResponseTrimmedMessage` | `messages.application` |  | 214 |
| `QuickAcknowledgementMessage` | `messages.application` |  | 20 |
| `TradeConfirmationTrimmedMessage` | `messages.application` |  | 190 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nseindia-nsecm-orderentry-nnftrimmed-v6-6:build
```

Run the round trip alone:

```
gradle :nseindia-nsecm-orderentry-nnftrimmed-v6-6:roundTrip
```

