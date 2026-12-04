# Box Options Market Binary Retransmission BoxBinary v1.0

Generated Java parser for Box Binary Retransmission BoxBinary v1.0.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [BOX Options Exchange](..).

## Usage

Gradle project `:box-boxoptions-binaryretransmission-boxbinary-v1-0` builds package `omi.box.boxoptions.binaryretransmission.boxbinary.v1_0`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.Complex1SidedQuoteLongMessage;

Complex1SidedQuoteLongMessage message = new Complex1SidedQuoteLongMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `PacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.dispatch.PacketStream;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;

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
| `Complex1SidedQuoteLongMessage` | `messages.application` | `'P'` | 32 |
| `Complex2SidedQuoteLongMessage` | `messages.application` | `'<'` | 56 |
| `ComplexFlexInstrumentMessage` | `messages.application` | `'\u001A'` | 64 |
| `ComplexMarketDepthLongMessage` | `messages.application` | `'('` | 8 |
| `ComplexNonFlexInstrumentMessage` | `messages.application` | `'\u0019'` | 64 |
| `ComplexOrderAuctionMessage` | `messages.application` | `'i'` | 48 |
| `ComplexOrderExpositionMessage` | `messages.application` | `'j'` | 48 |
| `ComplexOrderTradeCancelMessage` | `messages.application` | `'`'` | 48 |
| `ComplexOrderTradeMessage` | `messages.application` | `'_'` | 48 |
| `ErrorMessage` | `messages.application` | `'\f'` | 88 |
| `FlexOptionInstrumentMessage` | `messages.application` | `'\u0015'` | 56 |
| `HeartbeatMessage` | `messages.application` | `'\t'` | 8 |
| `LoginMessage` | `messages.application` | `'\u0001'` | 32 |
| `NonFlexOptionInstrumentMessage` | `messages.application` | `'\u0014'` | 56 |
| `Option1SidedQuoteLongMessage` | `messages.application` | `'F'` | 32 |
| `Option1SidedQuoteShortMessage` | `messages.application` | `'H'` | 16 |
| `Option2SidedQuoteLongMessage` | `messages.application` | `'2'` | 56 |
| `Option2SidedQuoteShortMessage` | `messages.application` | `'4'` | 24 |
| `OptionAuctionMessage` | `messages.application` | `'d'` | 48 |
| `OptionExpositionMessage` | `messages.application` | `'e'` | 48 |
| `OptionMarketDepthLongMessage` | `messages.application` | `'\u001E'` | 8 |
| `OptionMarketDepthShortMessage` | `messages.application` | `' '` | 8 |
| `OptionOpeningPriceMessage` | `messages.application` | `':'` | 48 |
| `OptionRequestForQuoteMessage` | `messages.application` | `';'` | 8 |
| `OptionTradeCancelMessage` | `messages.application` | `'['` | 48 |
| `OptionTradeMessage` | `messages.application` | `'Z'` | 48 |
| `RetransmissionLineStatusMessage` | `messages.application` | `'\b'` | 8 |
| `RetransmissionRequestMessage` | `messages.application` | `'\u0005'` | 24 |
| `TradingStatusMessage` | `messages.application` | `'n'` | 40 |
| `LoginAcknowledgementMessage` | `messages.application` | `'\u0002'` | 0 |
| `LogoutMessage` | `messages.application` | `'\u0003'` | 0 |
| `LogoutAcknowledgementMessage` | `messages.application` | `'\u0004'` | 0 |
| `RetransmissionBeginMessage` | `messages.application` | `'\u0006'` | 0 |
| `RetransmissionEndMessage` | `messages.application` | `'\u0007'` | 0 |
| `EndOfTransmissionMessage` | `messages.application` | `'\u000B'` | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :box-boxoptions-binaryretransmission-boxbinary-v1-0:build
```

Run the round trip alone:

```
gradle :box-boxoptions-binaryretransmission-boxbinary-v1-0:roundTrip
```

