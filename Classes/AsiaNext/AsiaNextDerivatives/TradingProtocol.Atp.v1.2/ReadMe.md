# AsiaNext Aquis Trading Protocol Atp v1.2

Generated Java parser for AsiaNext Aquis Trading Protocol Atp v1.2.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [AsiaNext Derivatives](..).

## Usage

Gradle project `:asianext-asianextderivatives-tradingprotocol-atp-v1-2` builds package `omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.LoginMessage;

LoginMessage message = new LoginMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `PacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.dispatch.PacketStream;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Message;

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
| `LoginMessage` | `messages.application` | `'\u0001'` | 44 |
| `LoginResponseMessage` | `messages.application` | `'\u0002'` | 9 |
| `LogoutMessage` | `messages.application` | `'\u0004'` | 33 |
| `OrderAddExtendedMessage` | `messages.application` | `'\u0015'` | 71 |
| `OrderAddMessage` | `messages.application` | `'\u0005'` | 46 |
| `OrderCancelMessage` | `messages.application` | `'\u0007'` | 32 |
| `OrderModifyExtendedMessage` | `messages.application` | `'\u0016'` | 61 |
| `OrderModifyMessage` | `messages.application` | `'\t'` | 45 |
| `QuoteAddMessage` | `messages.application` | `'\r'` | 31 |
| `QuoteCancelMessage` | `messages.application` | `'\u000F'` | 10 |
| `QuoteModifyMessage` | `messages.application` | `'\u000E'` | 22 |
| `QuoteRequestMessage` | `messages.application` | `'\u001E'` | 37 |
| `QuoteRequestNotificationMessage` | `messages.application` | `'\u001F'` | 35 |
| `TradeBustMessage` | `messages.application` | `'\f'` | 37 |
| `TradeMessage` | `messages.application` | `'\u000B'` | 52 |
| `HeartbeatMessage` | `messages.application` | `'\u0000'` | 0 |
| `LogoutRequestMessage` | `messages.application` | `'\u0003'` | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :asianext-asianextderivatives-tradingprotocol-atp-v1-2:build
```

Run the round trip alone:

```
gradle :asianext-asianextderivatives-tradingprotocol-atp-v1-2:roundTrip
```

