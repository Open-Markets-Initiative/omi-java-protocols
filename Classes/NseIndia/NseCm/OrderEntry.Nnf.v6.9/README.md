# National Stock Exchange of India Ltd Order Entry Nnf v6.9

Generated Java parser for NseIndia Order Entry Nnf v6.9.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [NSE Capital Market](..).

## Usage

Gradle project `:nseindia-nsecm-orderentry-nnf-v6-9` builds package `omi.nseindia.nsecm.orderentry.nnf.v6_9`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nseindia.nsecm.orderentry.nnf.v6_9.messages.application.AuctionInquiryRequestMessage;

AuctionInquiryRequestMessage message = new AuctionInquiryRequestMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `ClientPacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.nseindia.nsecm.orderentry.nnf.v6_9.dispatch.ClientPacketStream;
import omi.nseindia.nsecm.orderentry.nnf.v6_9.types.Message;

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
| `AuctionInquiryRequestMessage` | `messages.application` |  | 16 |
| `AuctionInquiryResponseMessage` | `messages.application` |  | 182 |
| `BoxSignOffMessage` | `messages.application` |  | 2 |
| `BoxSignOnRequestMessage` | `messages.application` |  | 20 |
| `BoxSignOnResponseMessage` | `messages.application` |  | 12 |
| `BranchOrderValueLimitUpdateInMessage` | `messages.application` |  | 64 |
| `BranchOrderValueLimitUpdateOutMessage` | `messages.application` |  | 64 |
| `CancelOnLogoutStatusRequestMessage` | `messages.application` |  | 12 |
| `CancelOnLogoutStatusResponseMessage` | `messages.application` |  | 6 |
| `ContingencyBroadcastMessage` | `messages.application` |  | 204 |
| `ControlMessageToTraderMessage` | `messages.application` |  | 250 |
| `ErrorResponseMessage` | `messages.application` |  | 140 |
| `GatewayRouterRequestMessage` | `messages.application` |  | 8 |
| `MarketIndexReportMessage` | `messages.application` |  | 6 |
| `MarketStatisticsReportMessage` | `messages.application` |  | 6 |
| `MessageDownloadRequestMessage` | `messages.application` |  | 8 |
| `OrderEntryInMessage` | `messages.application` |  | 250 |
| `OrderEntryOutMessage` | `messages.application` |  | 250 |
| `OrderEntryShortMessage` | `messages.application` |  | 174 |
| `OrderLimitUpdateInMessage` | `messages.application` |  | 28 |
| `OrderLimitUpdateOutMessage` | `messages.application` |  | 28 |
| `PasswordResetInMessage` | `messages.application` |  | 18 |
| `PasswordResetOutMessage` | `messages.application` |  | 18 |
| `SecureBoxRegistrationRequestMessage` | `messages.application` |  | 2 |
| `SecurityMasterChangeMessage` | `messages.application` |  | 220 |
| `SecurityStatusChangeMessage` | `messages.application` |  | 402 |
| `SignOnRequestInMessage` | `messages.application` |  | 236 |
| `SignOnRequestOutMessage` | `messages.application` |  | 236 |
| `SignOnResponseMessage` | `messages.application` |  | 236 |
| `SystemInformationMessage` | `messages.application` |  | 54 |
| `TradeConfirmationMessage` | `messages.application` |  | 188 |
| `TradeInquiryInMessage` | `messages.application` |  | 170 |
| `TradeInquiryOutMessage` | `messages.application` |  | 170 |
| `TradeModificationCancellationStatusRequestMessage` | `messages.application` |  | 12 |
| `TradeModificationCancellationStatusResponseMessage` | `messages.application` |  | 6 |
| `UpdateLocalDatabaseHeaderMessage` | `messages.application` |  | 2 |
| `UpdateLocalDatabaseRequestMessage` | `messages.application` |  | 22 |
| `UpdateLocalDatabaseTrailerMessage` | `messages.application` |  | 2 |
| `UserOrderValueLimitUpdateInMessage` | `messages.application` |  | 102 |
| `UserOrderValueLimitUpdateOutMessage` | `messages.application` |  | 102 |
| `UserUnlockApprovalRejectionMessage` | `messages.application` |  | 4 |
| `UserUnlockRequestMessage` | `messages.application` |  | 28 |
| `UserUnlockRequestedResponseMessage` | `messages.application` |  | 4 |
| `SystemInformationRequestMessage` | `messages.session` |  | 0 |
| `SignOffRequestMessage` | `messages.session` |  | 0 |
| `HeartbeatMessage` | `messages.session` |  | 0 |
| `SignOffConfirmationMessage` | `messages.session` |  | 0 |
| `HeaderRecordMessage` | `messages.session` |  | 0 |
| `MessageRecordMessage` | `messages.session` |  | 0 |
| `TrailerRecordMessage` | `messages.session` |  | 0 |
| `SecureBoxRegistrationResponseMessage` | `messages.session` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nseindia-nsecm-orderentry-nnf-v6-9:build
```

Run the round trip alone:

```
gradle :nseindia-nsecm-orderentry-nnf-v6-9:roundTrip
```

