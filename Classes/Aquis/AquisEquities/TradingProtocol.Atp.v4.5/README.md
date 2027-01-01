# Aquis Exchange Aquis Trading Protocol Atp v4.5

Generated Java parser for Aquis Aquis Trading Protocol Atp v4.5.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Aquis Equities](..).

## Usage

Gradle project `:aquis-aquisequities-tradingprotocol-atp-v4-5` builds package `omi.aquis.aquisequities.tradingprotocol.atp.v4_5`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.IcebergOrderRefreshMessage;

IcebergOrderRefreshMessage message = new IcebergOrderRefreshMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `PacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.dispatch.PacketStream;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.types.Message;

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
| `IcebergOrderRefreshMessage` | `messages.application` | `'\u0017'` | 16 |
| `IoiAddMessage` | `messages.application` | `'\u001B'` | 99 |
| `IoiFirmupMessage` | `messages.application` | `'\u001D'` | 29 |
| `IoiInviteMessage` | `messages.application` | `'\u001C'` | 36 |
| `LoginMessage` | `messages.application` | `'\u0001'` | 40 |
| `LoginResponseMessage` | `messages.application` | `'\u0002'` | 5 |
| `LogoutMessage` | `messages.application` | `'\u0004'` | 33 |
| `OrderAddExtendedMessage` | `messages.application` | `'\u0015'` | 88 |
| `OrderAddMessage` | `messages.application` | `'\u0005'` | 43 |
| `OrderCancelMessage` | `messages.application` | `'\u0007'` | 28 |
| `OrderModifyExtendedMessage` | `messages.application` | `'\u0016'` | 57 |
| `OrderModifyMessage` | `messages.application` | `'\t'` | 41 |
| `TradeBustMessage` | `messages.application` | `'\f'` | 29 |
| `TradeCaptureMessage` | `messages.application` | `'\u0011'` | 27 |
| `TradeCaptureResponseMessage` | `messages.application` | `'\u0012'` | 19 |
| `TradeMessage` | `messages.application` | `'\u000B'` | 42 |
| `Heartbeat` | `messages.application` | `'\u0000'` | 0 |
| `LogoutRequestMessage` | `messages.application` | `'\u0003'` | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :aquis-aquisequities-tradingprotocol-atp-v4-5:build
```

Run the round trip alone:

```
gradle :aquis-aquisequities-tradingprotocol-atp-v4-5:roundTrip
```

