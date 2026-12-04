# Moscow Exchange TWIME Spectra Order Entry Twime v9.12.0

Generated Java parser for Moex TWIME Spectra Order Entry Twime v9.12.0.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [MOEX Derivatives Market](..).

## Usage

Gradle project `:moex-spectra-orderentry-twime-v9-12-0` builds package `omi.moex.spectra.orderentry.twime.v9_12_0`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.BusinessMessageRejectMessage;

BusinessMessageRejectMessage message = new BusinessMessageRejectMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `ClientPacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.moex.spectra.orderentry.twime.v9_12_0.dispatch.ClientPacketStream;
import omi.moex.spectra.orderentry.twime.v9_12_0.types.Message;

ClientPacketStream stream = new ClientPacketStream();
for (ClientPacketStream.Record record : stream.append(bytes, 0, bytes.length)) {
    for (Message message : record.decoded().messages()) {
        System.out.println(message);
    }
}
```

Each side of the connection has its own stream: `ClientPacketStream`, `ServerPacketStream`. A record stating a length that is not valid fails the stream, which then reads nothing more.

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessMessageRejectMessage` | `messages.application` |  | 20 |
| `EmptyBookMessage` | `messages.application` |  | 12 |
| `EstablishMessage` | `messages.application` |  | 32 |
| `EstablishmentAckMessage` | `messages.application` |  | 20 |
| `EstablishmentRejectMessage` | `messages.application` |  | 9 |
| `ExecutionMultilegReportMessage` | `messages.application` |  | 85 |
| `ExecutionSingleReportMessage` | `messages.application` |  | 77 |
| `FloodRejectMessage` | `messages.application` |  | 16 |
| `NewOrderIcebergMessage` | `messages.application` |  | 54 |
| `NewOrderIcebergResponseMessage` | `messages.application` |  | 90 |
| `NewOrderIcebergXMessage` | `messages.application` |  | 55 |
| `NewOrderSingleMessage` | `messages.application` |  | 47 |
| `NewOrderSingleResponseMessage` | `messages.application` |  | 74 |
| `OrderCancelRequestMessage` | `messages.application` |  | 28 |
| `OrderCancelResponseMessage` | `messages.application` |  | 52 |
| `OrderIcebergCancelRequestMessage` | `messages.application` |  | 28 |
| `OrderIcebergReplaceRequestMessage` | `messages.application` |  | 41 |
| `OrderMassCancelByBfLimitRequestMessage` | `messages.application` |  | 15 |
| `OrderMassCancelRequestMessage` | `messages.application` |  | 50 |
| `OrderMassCancelResponseMessage` | `messages.application` |  | 20 |
| `OrderReplaceRequestMessage` | `messages.application` |  | 46 |
| `OrderReplaceResponseMessage` | `messages.application` |  | 69 |
| `RetransmissionMessage` | `messages.application` |  | 20 |
| `RetransmitRequestMessage` | `messages.application` |  | 20 |
| `SequenceMessage` | `messages.application` |  | 8 |
| `SessionRejectMessage` | `messages.application` |  | 13 |
| `SystemEventMessage` | `messages.application` |  | 21 |
| `TerminateMessage` | `messages.application` |  | 1 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :moex-spectra-orderentry-twime-v9-12-0:build
```

Run the round trip alone:

```
gradle :moex-spectra-orderentry-twime-v9-12-0:roundTrip
```

