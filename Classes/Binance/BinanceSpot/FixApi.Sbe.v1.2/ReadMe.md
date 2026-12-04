# Binance Fix Api Sbe v1.2

Generated Java parser for Binance Fix Api Sbe v1.2.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Binance Spot](..).

## Usage

Gradle project `:binance-binancespot-fixapi-sbe-v1-2` builds package `omi.binance.binancespot.fixapi.sbe.v1_2`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.ExecutionReportAckMessage;

ExecutionReportAckMessage message = new ExecutionReportAckMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `PacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.binance.binancespot.fixapi.sbe.v1_2.dispatch.PacketStream;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.Message;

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
| `ExecutionReportAckMessage` | `messages.application` |  | 35 |
| `HeartbeatMessage` | `messages.application` |  | 1 |
| `InstrumentListRequestMessage` | `messages.application` |  | 3 |
| `LimitQueryMessage` | `messages.application` |  | 1 |
| `LimitResponseMessage` | `messages.application` |  | 3 |
| `LogonAckMessage` | `messages.application` |  | 7 |
| `LogonMessage` | `messages.application` |  | 20 |
| `LogoutMessage` | `messages.application` |  | 2 |
| `MarketDataIncrementalBookTickerMessage` | `messages.application` |  | 15 |
| `MarketDataIncrementalDepthMessage` | `messages.application` |  | 25 |
| `MarketDataIncrementalTradeMessage` | `messages.application` |  | 17 |
| `MarketDataRequestRejectMessage` | `messages.application` |  | 8 |
| `MarketDataSnapshotMessage` | `messages.application` |  | 17 |
| `NewOrderSingleMessage` | `messages.application` |  | 86 |
| `NewsMessage` | `messages.application` |  | 2 |
| `OrderAmendKeepPriorityRequestMessage` | `messages.application` |  | 20 |
| `OrderAmendRejectMessage` | `messages.application` |  | 26 |
| `OrderCancelRejectMessage` | `messages.application` |  | 28 |
| `OrderCancelRequestAndNewOrderSingleMessage` | `messages.application` |  | 98 |
| `OrderCancelRequestMessage` | `messages.application` |  | 21 |
| `OrderMassCancelReportMessage` | `messages.application` |  | 19 |
| `OrderMassCancelRequestMessage` | `messages.application` |  | 3 |
| `RejectMessage` | `messages.application` |  | 16 |
| `TestRequestMessage` | `messages.application` |  | 1 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :binance-binancespot-fixapi-sbe-v1-2:build
```

Run the round trip alone:

```
gradle :binance-binancespot-fixapi-sbe-v1-2:roundTrip
```

