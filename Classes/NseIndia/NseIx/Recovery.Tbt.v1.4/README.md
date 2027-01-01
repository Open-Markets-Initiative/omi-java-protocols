# National Stock Exchange of India Ltd Mtbt Tick Data Recovery Tbt v1.4

Generated Java parser for NseIndia Mtbt Tick Data Recovery Tbt v1.4.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [NSE International Exchange](..).

## Usage

Gradle project `:nseindia-nseix-recovery-tbt-v1-4` builds package `omi.nseindia.nseix.recovery.tbt.v1_4`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nseindia.nseix.recovery.tbt.v1_4.messages.application.HeartbeatMessage;

HeartbeatMessage message = new HeartbeatMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `PacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.nseindia.nseix.recovery.tbt.v1_4.dispatch.PacketStream;
import omi.nseindia.nseix.recovery.tbt.v1_4.types.Message;

PacketStream stream = new PacketStream();
for (PacketStream.Record record : stream.append(bytes, 0, bytes.length)) {
    for (Message message : record.decoded().messages()) {
        System.out.println(message);
    }
}
```

A record stating a length that is not valid fails the stream, which then reads nothing more.

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `HeartbeatMessage` | `messages.application` | `'Z'` | 4 |
| `IndicativePriceAndQuantityMessage` | `messages.application` | `'P'` | 21 |
| `MarketStatusMessage` | `messages.application` | `'S'` | 18 |
| `NewOrderMessage` | `messages.application` | `'N'` | 29 |
| `NewSpreadOrderMessage` | `messages.application` | `'G'` | 29 |
| `OrderCancellationMessage` | `messages.application` | `'X'` | 29 |
| `OrderModificationMessage` | `messages.application` | `'M'` | 29 |
| `SpreadOrderCancellationMessage` | `messages.application` | `'J'` | 29 |
| `SpreadOrderModificationMessage` | `messages.application` | `'H'` | 29 |
| `SpreadTradeMessage` | `messages.application` | `'K'` | 36 |
| `TickDataRecoveryRequestMessage` | `messages.application` | `'R'` | 10 |
| `TickDataRecoveryResponseMessage` | `messages.application` | `'Y'` | 1 |
| `TradeMessage` | `messages.application` | `'T'` | 36 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nseindia-nseix-recovery-tbt-v1-4:build
```

Run the round trip alone:

```
gradle :nseindia-nseix-recovery-tbt-v1-4:roundTrip
```

