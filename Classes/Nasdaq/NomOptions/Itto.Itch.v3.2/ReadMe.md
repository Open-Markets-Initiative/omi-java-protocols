# National Association of Securities Dealers Automated Quotations (Nasdaq) Itch to Trade Options Itch v3.2

Generated Java parser for Nasdaq Itch to Trade Options Itch v3.2.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Nasdaq Options Market](..).

## Usage

Gradle project `:nasdaq-nomoptions-itto-itch-v3-2` builds package `omi.nasdaq.nomoptions.itto.itch.v3_2`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.AddOrderMessageLongForm;

AddOrderMessageLongForm message = new AddOrderMessageLongForm();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `ClientPacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.nasdaq.nomoptions.itto.itch.v3_2.dispatch.ClientPacketStream;
import omi.nasdaq.nomoptions.itto.itch.v3_2.types.Message;

ClientPacketStream stream = new ClientPacketStream();
for (ClientPacketStream.Record record : stream.append(bytes, 0, bytes.length)) {
    for (Message message : record.decoded().messages()) {
        System.out.println(message);
    }
}
```

Each side of the connection has its own stream: `ClientPacketStream`, `ServerPacketStream`. A record stating a length that is not valid fails the stream, which then reads nothing more.

Decode one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers:

```java
import omi.nasdaq.nomoptions.itto.itch.v3_2.dispatch.PacketDecoder;
import omi.nasdaq.nomoptions.itto.itch.v3_2.types.Message;

PacketDecoder.Decoded decoded = PacketDecoder.decode(payload, 0, payload.length);
for (Message message : decoded.messages()) {
    System.out.println(message);
}
```

`decoded.complete()` says whether every counted message lay inside the packet, and `decoded.undecoded()` counts the messages of a type this package does not decode.

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessageLongForm` | `messages.application` | `'A'` | 21 |
| `AddOrderMessageShortForm` | `messages.application` | `'a'` | 17 |
| `AddQuoteMessageLongForm` | `messages.application` | `'J'` | 32 |
| `AddQuoteMessageShortForm` | `messages.application` | `'j'` | 24 |
| `BaseReferenceMessage` | `messages.application` | `'L'` | 12 |
| `BlockSingleSideDeleteMessage` | `messages.application` | `'Z'` | 6 |
| `BrokenTradeOrOrderExecutionMessage` | `messages.application` | `'B'` | 12 |
| `DebugPacket` | `messages.session` | `'+'` | 0 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `NetOrderImbalanceIndicatorMessage` | `messages.application` | `'I'` | 30 |
| `OptionOpenMessage` | `messages.application` | `'O'` | 9 |
| `OptionsCrossTradeMessage` | `messages.application` | `'Q'` | 25 |
| `OptionsDirectoryMessage` | `messages.application` | `'R'` | 39 |
| `OptionsTradeNonAuctionMessage` | `messages.application` | `'P'` | 25 |
| `OptionsTradingActionMessage` | `messages.application` | `'H'` | 9 |
| `OrderCancelMessage` | `messages.application` | `'X'` | 12 |
| `QuoteDeleteMessage` | `messages.application` | `'Y'` | 12 |
| `QuoteReplaceMessageLongForm` | `messages.application` | `'K'` | 36 |
| `QuoteReplaceMessageShortForm` | `messages.application` | `'k'` | 28 |
| `SecondsMessage` | `messages.application` | `'T'` | 4 |
| `SequencedDataPacket` | `messages.session` | `'S'` | 1 |
| `SingleSideDeleteMessage` | `messages.application` | `'D'` | 8 |
| `SingleSideExecutedMessage` | `messages.application` | `'E'` | 20 |
| `SingleSideExecutedWithPriceMessage` | `messages.application` | `'C'` | 25 |
| `SingleSideReplaceMessageLongForm` | `messages.application` | `'U'` | 20 |
| `SingleSideReplaceMessageShortForm` | `messages.application` | `'u'` | 16 |
| `SingleSideUpdateMessage` | `messages.application` | `'G'` | 17 |
| `SystemEventMessage` | `messages.application` | `'S'` | 5 |
| `UnsequencedDataPacket` | `messages.session` | `'U'` | 1 |
| `ClientHeartbeat` | `messages.session` | `'R'` | 0 |
| `LogoutRequest` | `messages.session` | `'O'` | 0 |
| `ServerHeartbeat` | `messages.session` | `'H'` | 0 |
| `EndOfSession` | `messages.session` | `'Z'` | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

No public capture of this protocol is configured, so the build workflow does not run its capture test. Please post captures to [omi-data-packets](https://github.com/Open-Markets-Initiative/omi-data-packets) if you can.

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nasdaq-nomoptions-itto-itch-v3-2:build
```

Run the round trip alone:

```
gradle :nasdaq-nomoptions-itto-itch-v3-2:roundTrip
```

Run the capture test on a capture or a directory of captures, its path relative to the directory gradle runs in:

```
gradle :nasdaq-nomoptions-itto-itch-v3-2:captureTest -Pcapture=/path/to/capture.pcap
```

