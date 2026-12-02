# National Association of Securities Dealers Automated Quotations (Nasdaq) Top Of Market Itch v3.4

Generated Java Flyweights parser for Nasdaq Top Of Market Itch v3.4.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq PHLX](..).

## Usage

Gradle project `:flyweights-nasdaq-phlxoptions-topofmarket-itch-v3-4` builds package `omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.dispatch.PacketDecoder;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.types.Message;
import org.agrona.concurrent.UnsafeBuffer;

PacketDecoder decoder = new PacketDecoder();
UnsafeBuffer buffer = new UnsafeBuffer(payload); // or rewrap one with buffer.wrap(payload)
if (decoder.start(buffer, 0, payload.length)) {
    for (Message message = decoder.next(); message != null; message = decoder.next()) {
        System.out.println(message);
    }
}
```

Messages are read through an Agrona `DirectBuffer` (`org.agrona:agrona:2.7.2`), as SBE's decoders are, so one decoder reads a byte array, a `ByteBuffer` on or off the heap, a mapped file or an Aeron fragment where it lies. Agrona reads memory through a JDK internal, so a program using it must run with `--add-opens java.base/jdk.internal.misc=ALL-UNNAMED`, or creating the first buffer throws `IllegalAccessError`. Aeron needs the same flag. A flyweight checks its bounds once, when it is wrapped, so Agrona's check of every read repeats it: `-Dagrona.disable.bounds.checks=true` turns that off, for every Agrona buffer in the JVM, and on IEX TOPS cut the time to decode a message by about a sixth.

`decoder.undecoded()` counts the messages stepped over because this package decodes no message of their type, and `decoder.complete()` says whether the packet was walked to its end.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BrokenTradeReportMessage` | `messages.application` | `'X'` | 20 |
| `EndOfReplaySequenceMessage` | `messages.application` | `'M'` | 20 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LongBestAskUpdateMessage` | `messages.application` | `'A'` | 17 |
| `LongBestBidAndAskUpdateMessage` | `messages.application` | `'Q'` | 25 |
| `LongBestBidUpdateMessage` | `messages.application` | `'B'` | 17 |
| `OptionsDirectoryMessage` | `messages.application` | `'D'` | 39 |
| `SecurityOpenClosedMessage` | `messages.application` | `'O'` | 9 |
| `ShortBestAskUpdateMessage` | `messages.application` | `'a'` | 13 |
| `ShortBestBidAndAskUpdateMessage` | `messages.application` | `'q'` | 17 |
| `ShortBestBidUpdateMessage` | `messages.application` | `'b'` | 13 |
| `SystemEventMessage` | `messages.application` | `'S'` | 7 |
| `TimestampMessage` | `messages.application` | `'T'` | 4 |
| `TradeReportMessage` | `messages.application` | `'R'` | 21 |
| `TradingActionMessage` | `messages.application` | `'H'` | 9 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Debug Packet: 'Debug Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Accepted Packet: 'Accepted Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Request Packet: 'Requested Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-phlxoptions-topofmarket-itch-v3-4:build
```

