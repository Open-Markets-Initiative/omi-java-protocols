# The Members Exchange Members Orders Sbe v1.10.a

Generated Java parser for Memx Members Orders Sbe v1.10.a.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Memx Options](..).

## Usage

Gradle project `:memx-memxoptions-memo-sbe-v1-10-a` builds package `omi.memx.memxoptions.memo.sbe.v1_10_a`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportBulkQuoteComponentNewMessage;

ExecutionReportBulkQuoteComponentNewMessage message = new ExecutionReportBulkQuoteComponentNewMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `ClientPacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.memx.memxoptions.memo.sbe.v1_10_a.dispatch.ClientPacketStream;
import omi.memx.memxoptions.memo.sbe.v1_10_a.types.Message;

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
| `ExecutionReportBulkQuoteComponentNewMessage` | `messages.application` | `'\r'` | 83 |
| `ExecutionReportBulkQuotePendingNewMessage` | `messages.application` | `'\f'` | 56 |
| `ExecutionReportCanceledMessage` | `messages.application` | `'\u0011'` | 93 |
| `ExecutionReportNewMessage` | `messages.application` | `'\u000B'` | 100 |
| `ExecutionReportPendingCancelMessage` | `messages.application` | `'\u0010'` | 75 |
| `ExecutionReportPendingReplaceMessage` | `messages.application` | `'\u0012'` | 96 |
| `ExecutionReportRejectedMessage` | `messages.application` | `'\u000E'` | 57 |
| `ExecutionReportReplacedMessage` | `messages.application` | `'\u0013'` | 105 |
| `ExecutionReportRestatementMessage` | `messages.application` | `'\u0016'` | 85 |
| `ExecutionReportTradeBreakMessage` | `messages.application` | `'\u0015'` | 79 |
| `ExecutionReportTradeCorrectionMessage` | `messages.application` | `'\u0014'` | 91 |
| `ExecutionReportTradeMessage` | `messages.application` | `'\u000F'` | 101 |
| `LoginAcceptedMessage` | `messages.session` | `'\u0001'` | 1 |
| `LoginRejectedMessage` | `messages.session` | `'\u0002'` | 1 |
| `LoginRequestMessage` | `messages.session` | `'d'` | 1 |
| `LongOneSidedBulkQuoteMessage` | `messages.application` | `'\u0005'` | 43 |
| `LongTwoSidedBulkQuoteMessage` | `messages.application` | `'\u0003'` | 43 |
| `MassCancelBulkClearAllLockoutsRequestMessage` | `messages.application` | `' '` | 28 |
| `MassCancelBulkClearLockoutAcceptedMessage` | `messages.application` | `'$'` | 28 |
| `MassCancelBulkClearLockoutRejectMessage` | `messages.application` | `'#'` | 30 |
| `MassCancelBulkClearLockoutsByEfidOrUnderlierRequestMessage` | `messages.application` | `'!'` | 38 |
| `MassCancelClearLockoutDoneMessage` | `messages.application` | `'\u001F'` | 50 |
| `MassCancelClearLockoutRejectMessage` | `messages.application` | `'\u001E'` | 44 |
| `MassCancelClearLockoutRequestMessage` | `messages.application` | `'\t'` | 42 |
| `MassCancelDoneMessage` | `messages.application` | `'\u0019'` | 40 |
| `MassCancelRejectMessage` | `messages.application` | `'\u0018'` | 52 |
| `MassCancelRequestMessage` | `messages.application` | `'\b'` | 50 |
| `NewOrderSingleMessage` | `messages.application` | `'\u0001'` | 66 |
| `OrderCancelRejectMessage` | `messages.application` | `'\u001A'` | 41 |
| `OrderCancelReplaceRequestMessage` | `messages.application` | `'\u0006'` | 79 |
| `OrderCancelRequestMessage` | `messages.application` | `'\u0007'` | 66 |
| `PendingMassCancelMessage` | `messages.application` | `'\u0017'` | 58 |
| `ReplayAllRequestMessage` | `messages.session` | `'f'` | 8 |
| `ReplayBeginMessage` | `messages.session` | `'\u0005'` | 12 |
| `ReplayCompleteMessage` | `messages.session` | `'\u0007'` | 4 |
| `ReplayRejectedMessage` | `messages.session` | `'\u0006'` | 1 |
| `ReplayRequestMessage` | `messages.session` | `'e'` | 20 |
| `ShortOneSidedBulkQuoteMessage` | `messages.application` | `'\u0004'` | 43 |
| `ShortTwoSidedBulkQuoteMessage` | `messages.application` | `'\u0002'` | 43 |
| `StartOfSessionMessage` | `messages.session` | `'\u0003'` | 8 |
| `StreamBeginMessage` | `messages.session` | `'\b'` | 16 |
| `StreamCompleteMessage` | `messages.session` | `'\n'` | 8 |
| `StreamRejectedMessage` | `messages.session` | `'\t'` | 1 |
| `StreamRequestMessage` | `messages.session` | `'g'` | 16 |
| `UserNotificationMessage` | `messages.application` | `'\u001D'` | 9 |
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
gradle :memx-memxoptions-memo-sbe-v1-10-a:build
```

Run the round trip alone:

```
gradle :memx-memxoptions-memo-sbe-v1-10-a:roundTrip
```

