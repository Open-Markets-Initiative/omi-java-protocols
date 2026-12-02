# National Association of Securities Dealers Automated Quotations (Nasdaq) Itch To Trade Options Itch v4.0.2025

Generated Java Flyweights parser for Nasdaq Itch To Trade Options Itch v4.0.2025.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Options Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nomoptions-itto-itch-v4-0-2025` builds package `omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.dispatch.PacketDecoder;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.types.Message;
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
| `AddOrderMessageLongFormMessage` | `messages.application` | `'A'` | 29 |
| `AddOrderMessageShortMessageForm` | `messages.application` | `'a'` | 25 |
| `AddQuoteMessageLongFormMessage` | `messages.application` | `'J'` | 44 |
| `AddQuoteMessageShortFormMessage` | `messages.application` | `'j'` | 36 |
| `BrokenTradeOrderExecutedMessage` | `messages.application` | `'B'` | 16 |
| `EndOfReplaySequenceMessage` | `messages.application` | `'M'` | 20 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `NoiiMessage` | `messages.application` | `'I'` | 34 |
| `OptionsCrossTradeMessage` | `messages.application` | `'Q'` | 29 |
| `OptionsDirectoryMessage` | `messages.application` | `'R'` | 43 |
| `OptionsTradeMessagesNonAuction` | `messages.application` | `'P'` | 29 |
| `OrderCancelMessage` | `messages.application` | `'X'` | 20 |
| `QuoteDeleteMessage` | `messages.application` | `'Y'` | 24 |
| `QuoteReplaceMessageLongForm` | `messages.application` | `'K'` | 56 |
| `QuoteReplaceMessageShortForm` | `messages.application` | `'k'` | 48 |
| `SecurityOpenMessage` | `messages.application` | `'O'` | 13 |
| `SingleSideChangeMessage` | `messages.application` | `'G'` | 25 |
| `SingleSideDeleteMessage` | `messages.application` | `'D'` | 16 |
| `SingleSideExecutedMessage` | `messages.application` | `'E'` | 28 |
| `SingleSideExecutedWithPriceMessage` | `messages.application` | `'C'` | 33 |
| `SingleSideReplaceMessageLongForm` | `messages.application` | `'U'` | 32 |
| `SingleSideReplaceMessageShortForm` | `messages.application` | `'u'` | 28 |
| `SystemEventMessage` | `messages.application` | `'S'` | 9 |
| `TradingActionMessage` | `messages.application` | `'H'` | 13 |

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
gradle :flyweights-nasdaq-nomoptions-itto-itch-v4-0-2025:build
```

