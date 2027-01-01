# National Stock Exchange of India Ltd Drop Copy NnfDc v3.0

Generated Java parser for NseIndia Drop Copy NnfDc v3.0.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [NSE Futures & Options](..).

## Usage

Gradle project `:nseindia-nsefo-dropcopy-nnfdc-v3-0` builds package `omi.nseindia.nsefo.dropcopy.nnfdc.v3_0`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.BatchOrderCancelMessage;

BatchOrderCancelMessage message = new BatchOrderCancelMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `ClientPacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.dispatch.ClientPacketStream;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Message;

ClientPacketStream stream = new ClientPacketStream();
for (ClientPacketStream.Record record : stream.append(bytes, 0, bytes.length)) {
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
| `BatchOrderCancelMessage` | `messages.application` |  | 116 |
| `BatchSpreadCxlOutMessage` | `messages.application` |  | 132 |
| `DcErrorResponseOrderMessage` | `messages.application` |  | 128 |
| `DcErrorResponseTradeMessage` | `messages.application` |  | 128 |
| `DcOntSubscriptionRequestMessage` | `messages.application` |  | 8 |
| `DcSignOffMessage` | `messages.application` |  | 12 |
| `DcSignonInMessage` | `messages.application` |  | 16 |
| `DcSignonOutMessage` | `messages.application` |  | 12 |
| `DcTrdSubscriptionRequestMessage` | `messages.application` |  | 8 |
| `FreezeToControlMessage` | `messages.application` |  | 116 |
| `GiveupAppConfirmMessage` | `messages.application` |  | 132 |
| `GiveupRejConfirmMessage` | `messages.application` |  | 132 |
| `OnStopNotificationMessage` | `messages.application` |  | 116 |
| `OrderCancelConfirmationMessage` | `messages.application` |  | 116 |
| `OrderCancelRejectMessage` | `messages.application` |  | 116 |
| `OrderConfirmationMessage` | `messages.application` |  | 116 |
| `OrderErrorMessage` | `messages.application` |  | 116 |
| `OrderModConfirmationMessage` | `messages.application` |  | 116 |
| `OrderModRejectMessage` | `messages.application` |  | 116 |
| `PriceConfirmationMessage` | `messages.application` |  | 116 |
| `SpOrderConfirmationMessage` | `messages.application` |  | 132 |
| `SpOrderCxlConfirmationMessage` | `messages.application` |  | 132 |
| `SpOrderCxlRejectedMessage` | `messages.application` |  | 132 |
| `SpOrderModConfirmationMessage` | `messages.application` |  | 132 |
| `SpOrderModRejectMessage` | `messages.application` |  | 132 |
| `SpOrderRejectedMessage` | `messages.application` |  | 132 |
| `ThrlOrderConfirmationMessage` | `messages.application` |  | 132 |
| `ThrlOrderCxlConfirmationMessage` | `messages.application` |  | 132 |
| `ThrlOrderErrorMessage` | `messages.application` |  | 132 |
| `TradeCancelConfirmMessage` | `messages.application` |  | 132 |
| `TradeCancelRejectMessage` | `messages.application` |  | 132 |
| `TradeConfirmationMessage` | `messages.application` |  | 132 |
| `TradeModifyConfirmMessage` | `messages.application` |  | 132 |
| `TradeModifyRejectedMessage` | `messages.application` |  | 132 |
| `TwolOrderConfirmationMessage` | `messages.application` |  | 132 |
| `TwolOrderCxlConfirmationMessage` | `messages.application` |  | 132 |
| `TwolOrderErrorMessage` | `messages.application` |  | 132 |
| `GrRequestMessage` | `messages.session` |  | 0 |
| `GrSecureUserRegistrationRequestMessage` | `messages.session` |  | 0 |
| `HeartbeatMessage` | `messages.session` |  | 0 |
| `GrSecureUserRegistrationResponseMessage` | `messages.session` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nseindia-nsefo-dropcopy-nnfdc-v3-0:build
```

Run the round trip alone:

```
gradle :nseindia-nsefo-dropcopy-nnfdc-v3-0:roundTrip
```

