# National Stock Exchange of India Ltd Multicast Tick By Tick Tbt v6.9

Generated Java parser for NseIndia Multicast Tick By Tick Tbt v6.9.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [NSE Commodity Derivatives](..).

## Usage

Gradle project `:nseindia-nsecom-mtbt-tbt-v6-9` builds package `omi.nseindia.nsecom.mtbt.tbt.v6_9`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nseindia.nsecom.mtbt.tbt.v6_9.messages.application.HeartbeatMessage;

HeartbeatMessage message = new HeartbeatMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `HeartbeatMessage` | `messages.application` | `'Z'` | 4 |
| `NewOrderMessage` | `messages.application` | `'N'` | 29 |
| `NewSpreadOrderMessage` | `messages.application` | `'G'` | 29 |
| `OrderCancellationMessage` | `messages.application` | `'X'` | 29 |
| `OrderModificationMessage` | `messages.application` | `'M'` | 29 |
| `SpreadOrderCancellationMessage` | `messages.application` | `'J'` | 29 |
| `SpreadOrderModificationMessage` | `messages.application` | `'H'` | 29 |
| `SpreadTradeMessage` | `messages.application` | `'K'` | 36 |
| `TradeCancelMessage` | `messages.application` | `'C'` | 36 |
| `TradeMessage` | `messages.application` | `'T'` | 36 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nseindia-nsecom-mtbt-tbt-v6-9:build
```

Run the round trip alone:

```
gradle :nseindia-nsecom-mtbt-tbt-v6-9:roundTrip
```

