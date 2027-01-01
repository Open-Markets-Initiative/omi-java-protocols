# CIX Trading Inc. CIX Tcp Snapshot TcpOut v1.1

Generated Java parser for CixAts CIX Tcp Snapshot TcpOut v1.1.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [CIX Aspen](..).

## Usage

Gradle project `:cixats-cixaspen-snapshot-tcpout-v1-1` builds package `omi.cixats.cixaspen.snapshot.tcpout.v1_1`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.cixats.cixaspen.snapshot.tcpout.v1_1.messages.application.EndOfSnapshotMessage;

EndOfSnapshotMessage message = new EndOfSnapshotMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `PacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.cixats.cixaspen.snapshot.tcpout.v1_1.dispatch.PacketStream;
import omi.cixats.cixaspen.snapshot.tcpout.v1_1.types.Message;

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
| `EndOfSnapshotMessage` | `messages.application` | `'X'` | 8 |
| `MarketEventMessage` | `messages.application` | `'A'` | 11 |
| `NewOrderAddMessage` | `messages.application` | `'D'` | 50 |
| `OrderCancelAllMessage` | `messages.application` | `'G'` | 16 |
| `OrderExecutedMessage` | `messages.application` | `'J'` | 47 |
| `OrderPartialCancelMessage` | `messages.application` | `'F'` | 24 |
| `SymbolInformationMessage` | `messages.application` | `'B'` | 26 |
| `SymbolStateMessage` | `messages.application` | `'C'` | 27 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :cixats-cixaspen-snapshot-tcpout-v1-1:build
```

Run the round trip alone:

```
gradle :cixats-cixaspen-snapshot-tcpout-v1-1:roundTrip
```

