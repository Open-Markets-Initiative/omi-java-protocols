# Miami International Holdings Express Interface Fei v1.3.a

Generated Java parser for Miax Express Interface Fei v1.3.a.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [MIAX Futures Onyx](..).

## Usage

Gradle project `:miax-onyxfutures-expressinterface-fei-v1-3-a` builds package `omi.miax.onyxfutures.expressinterface.fei.v1_3_a`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.messages.application.CancelOrderRequestMessage;

CancelOrderRequestMessage message = new CancelOrderRequestMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `PacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.dispatch.PacketStream;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.types.Message;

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
| `CancelOrderRequestMessage` | `messages.application` |  | 99 |
| `CancelOrderResponse` | `messages.application` |  | 76 |
| `CancelReduceSizeOrderNotification` | `messages.application` |  | 102 |
| `ComplexExecutionNotification` | `messages.application` |  | 93 |
| `MassCancelRequest` | `messages.application` |  | 93 |
| `MassCancelResponse` | `messages.application` |  | 44 |
| `ModifyOrderNotification` | `messages.application` |  | 160 |
| `ModifyOrderRequestMessage` | `messages.application` |  | 140 |
| `ModifyOrderResponse` | `messages.application` |  | 80 |
| `NewOrderNotification` | `messages.application` |  | 190 |
| `NewOrderRequestMessage` | `messages.application` |  | 174 |
| `NewOrderResponseMessage` | `messages.application` |  | 56 |
| `OrderStatusUpdateNotification` | `messages.application` |  | 53 |
| `ReserveOrderReplenishmentNotification` | `messages.application` |  | 48 |
| `SimpleExecutionNotification` | `messages.application` |  | 159 |
| `StrategyCreationRequest` | `messages.application` |  | 74 |
| `StrategyCreationResponseMessage` | `messages.application` |  | 54 |
| `SystemStateNotificationMessage` | `messages.application` |  | 26 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :miax-onyxfutures-expressinterface-fei-v1-3-a:build
```

Run the round trip alone:

```
gradle :miax-onyxfutures-expressinterface-fei-v1-3-a:roundTrip
```

