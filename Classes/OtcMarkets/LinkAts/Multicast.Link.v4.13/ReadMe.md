# OTC Markets Group OTC Markets Multicast Link v4.13

Generated Java parser for OtcMarkets OTC Markets Multicast Link v4.13.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [OTC Link ATS](..).

## Usage

Gradle project `:otcmarkets-linkats-multicast-link-v4-13` builds package `omi.otcmarkets.linkats.multicast.link.v4_13`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.otcmarkets.linkats.multicast.link.v4_13.messages.application.EndOfSpinMessage;

EndOfSpinMessage message = new EndOfSpinMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Decode one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers:

```java
import omi.otcmarkets.linkats.multicast.link.v4_13.dispatch.PacketDecoder;
import omi.otcmarkets.linkats.multicast.link.v4_13.types.Message;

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
| `EndOfSpinMessage` | `messages.application` | `'\f'` | 21 |
| `ExtendedSecurityMessage` | `messages.application` | `'\u000F'` | 162 |
| `ExtendedSecurityNoCusipMessage` | `messages.application` | `'\u0010'` | 153 |
| `ExtendedTradeMessage` | `messages.application` | `'\u0012'` | 51 |
| `FractionalExtendedSecurityMessage` | `messages.application` | `'\u0018'` | 170 |
| `FractionalExtendedSecurityNoCusipMessage` | `messages.application` | `'\u0019'` | 161 |
| `FractionalInsideMessage` | `messages.application` | `'\u0015'` | 64 |
| `FractionalInsideUpdateMessage` | `messages.application` | `'\u0016'` | 34 |
| `FractionalQuoteMessage` | `messages.application` | `'\u0013'` | 71 |
| `FractionalQuoteUpdateMessage` | `messages.application` | `'\u0014'` | 37 |
| `FractionalSecurityMessage` | `messages.application` | `'\u0017'` | 40 |
| `InsideMessage` | `messages.application` | `'\u0003'` | 56 |
| `InsideUpdateMessage` | `messages.application` | `'\u0004'` | 30 |
| `MarketCloseMessage` | `messages.application` | `'\u000E'` | 16 |
| `MarketOpenMessage` | `messages.application` | `'\r'` | 20 |
| `QuoteMessage` | `messages.application` | `'\u0001'` | 63 |
| `QuoteUpdateMessage` | `messages.application` | `'\u0002'` | 33 |
| `ReferencePriceMessage` | `messages.application` | `'\u0007'` | 54 |
| `ReferencePriceUpdateMessage` | `messages.application` | `'\b'` | 29 |
| `SecurityMessage` | `messages.application` | `'\t'` | 32 |
| `StartOfSpinMessage` | `messages.application` | `'\u000B'` | 17 |
| `TradeMessage` | `messages.application` | `'\u0011'` | 43 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

No public capture of this protocol is configured, so the build workflow does not run its capture test. Please post captures to [omi-data-packets](https://github.com/Open-Markets-Initiative/omi-data-packets) if you can.

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :otcmarkets-linkats-multicast-link-v4-13:build
```

Run the round trip alone:

```
gradle :otcmarkets-linkats-multicast-link-v4-13:roundTrip
```

Run the capture test on a capture or a directory of captures, its path relative to the directory gradle runs in:

```
gradle :otcmarkets-linkats-multicast-link-v4-13:captureTest -Pcapture=/path/to/capture.pcap
```

