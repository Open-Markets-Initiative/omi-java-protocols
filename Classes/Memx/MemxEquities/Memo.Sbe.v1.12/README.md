# The Members Exchange Members Orders Sbe v1.12

Generated Java parser for Memx Members Orders Sbe v1.12.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Memx Equities](..).

## Usage

Gradle project `:memx-memxequities-memo-sbe-v1-12` builds package `omi.memx.memxequities.memo.sbe.v1_12`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.memx.memxequities.memo.sbe.v1_12.messages.application.ExecutionReportCanceledMessage;

ExecutionReportCanceledMessage message = new ExecutionReportCanceledMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `ClientPacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.memx.memxequities.memo.sbe.v1_12.dispatch.ClientPacketStream;
import omi.memx.memxequities.memo.sbe.v1_12.types.Message;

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
| `ExecutionReportCanceledMessage` | `messages.application` | `'\u000B'` | 78 |
| `ExecutionReportNewMessage` | `messages.application` | `'\u0006'` | 141 |
| `ExecutionReportPendingCancelMessage` | `messages.application` | `'\t'` | 81 |
| `ExecutionReportPendingNewMessage` | `messages.application` | `'\u0005'` | 133 |
| `ExecutionReportPendingReplaceMessage` | `messages.application` | `'\r'` | 104 |
| `ExecutionReportRejectedMessage` | `messages.application` | `'\u0007'` | 58 |
| `ExecutionReportReplacedMessage` | `messages.application` | `'\u000E'` | 112 |
| `ExecutionReportRestatementMessage` | `messages.application` | `'\u0011'` | 75 |
| `ExecutionReportTradeBreakMessage` | `messages.application` | `'\u0010'` | 70 |
| `ExecutionReportTradeCorrectionMessage` | `messages.application` | `'\u000F'` | 82 |
| `ExecutionReportTradeMessage` | `messages.application` | `'\b'` | 84 |
| `LoginAcceptedMessage` | `messages.session` | `'\u0001'` | 1 |
| `LoginRejectedMessage` | `messages.session` | `'\u0002'` | 1 |
| `LoginRequestMessage` | `messages.session` | `'d'` | 1 |
| `MassCancelDoneMessage` | `messages.application` | `'\f'` | 24 |
| `MassCancelRejectMessage` | `messages.application` | `'\u0014'` | 56 |
| `MassCancelRequestMessage` | `messages.application` | `'\u0004'` | 47 |
| `NewOrderSingleMessage` | `messages.application` | `'\u0001'` | 100 |
| `OrderCancelRejectMessage` | `messages.application` | `'\u0012'` | 30 |
| `OrderCancelReplaceRequestMessage` | `messages.application` | `'\u0002'` | 71 |
| `OrderCancelRequestMessage` | `messages.application` | `'\u0003'` | 52 |
| `PendingMassCancelMessage` | `messages.application` | `'\n'` | 55 |
| `ReplayAllRequestMessage` | `messages.session` | `'f'` | 8 |
| `ReplayBeginMessage` | `messages.session` | `'\u0005'` | 12 |
| `ReplayCompleteMessage` | `messages.session` | `'\u0007'` | 4 |
| `ReplayRejectedMessage` | `messages.session` | `'\u0006'` | 1 |
| `ReplayRequestMessage` | `messages.session` | `'e'` | 20 |
| `StartOfSessionMessage` | `messages.session` | `'\u0003'` | 8 |
| `StreamBeginMessage` | `messages.session` | `'\b'` | 16 |
| `StreamCompleteMessage` | `messages.session` | `'\n'` | 8 |
| `StreamRejectedMessage` | `messages.session` | `'\t'` | 1 |
| `StreamRequestMessage` | `messages.session` | `'g'` | 16 |
| `HeartbeatMessage` | `messages.session` | `'\u0000'` | 0 |
| `EndOfSessionMessage` | `messages.session` | `'\u0004'` | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :memx-memxequities-memo-sbe-v1-12:build
```

Run the round trip alone:

```
gradle :memx-memxequities-memo-sbe-v1-12:roundTrip
```

