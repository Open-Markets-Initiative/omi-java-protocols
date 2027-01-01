# National Stock Exchange of India Ltd Order Entry NnfTrimmed v9.50

Generated Java parser for NseIndia Order Entry NnfTrimmed v9.50.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [NSE Futures & Options](..).

## Usage

Gradle project `:nseindia-nsefo-orderentry-nnftrimmed-v9-50` builds package `omi.nseindia.nsefo.orderentry.nnftrimmed.v9_50`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nseindia.nsefo.orderentry.nnftrimmed.v9_50.messages.application.BoardLotInTrimmedMessage;

BoardLotInTrimmedMessage message = new BoardLotInTrimmedMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BoardLotInTrimmedMessage` | `messages.application` |  | 156 |
| `OrderConfirmationTrimmedMessage` | `messages.application` |  | 238 |
| `OrderModifyCancelTrimmedMessage` | `messages.application` |  | 184 |
| `QuickAcknowledgementMessage` | `messages.application` |  | 20 |
| `TradeConfirmationTrimmedMessage` | `messages.application` |  | 228 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nseindia-nsefo-orderentry-nnftrimmed-v9-50:build
```

Run the round trip alone:

```
gradle :nseindia-nsefo-orderentry-nnftrimmed-v9-50:roundTrip
```

