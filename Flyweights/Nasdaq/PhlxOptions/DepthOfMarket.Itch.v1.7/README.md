# National Association of Securities Dealers Automated Quotations (Nasdaq) Depth Of Market Itch v1.7

Generated Java Flyweights parser for Nasdaq Depth Of Market Itch v1.7.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq PHLX](..).

## Usage

Gradle project `:flyweights-nasdaq-phlxoptions-depthofmarket-itch-v1-7` builds package `omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.dispatch.PacketDecoder;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.types.Message;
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

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderLongMessage` | `messages.application` | `'A'` | 25 |
| `AddOrderShortMessage` | `messages.application` | `'a'` | 21 |
| `AddQuoteLongMessage` | `messages.application` | `'J'` | 32 |
| `AddQuoteShortMessage` | `messages.application` | `'j'` | 24 |
| `AuctionNotificationMessage` | `messages.application` | `'I'` | 30 |
| `BaseReferenceMessage` | `messages.application` | `'L'` | 12 |
| `BlockDeleteMessage` | `messages.application` | `'Z'` | 10 |
| `BrokenTradeOrderExecutedMessage` | `messages.application` | `'B'` | 12 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `EndOfReplaySequenceMessage` | `messages.application` | `'M'` | 20 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `NonAuctionOptionsTradeMessage` | `messages.application` | `'P'` | 25 |
| `OptionDirectoryMessage` | `messages.application` | `'R'` | 39 |
| `OptionsCrossTradeMessage` | `messages.application` | `'Q'` | 25 |
| `OrderReplaceLongMessage` | `messages.application` | `'V'` | 24 |
| `OrderReplaceShortMessage` | `messages.application` | `'v'` | 20 |
| `QuoteDeleteMessage` | `messages.application` | `'Y'` | 12 |
| `QuoteReplaceLongMessage` | `messages.application` | `'K'` | 36 |
| `QuoteReplaceShortMessage` | `messages.application` | `'k'` | 28 |
| `SecondsMessage` | `messages.application` | `'T'` | 4 |
| `SecurityOpenMessage` | `messages.application` | `'O'` | 9 |
| `SingleSideCancelMessage` | `messages.application` | `'X'` | 12 |
| `SingleSideDeleteMessage` | `messages.application` | `'D'` | 8 |
| `SingleSideExecutedMessage` | `messages.application` | `'E'` | 20 |
| `SingleSideExecutedWithPriceMessage` | `messages.application` | `'C'` | 25 |
| `SingleSideReplaceLongMessage` | `messages.application` | `'U'` | 20 |
| `SingleSideReplaceShortMessage` | `messages.application` | `'u'` | 16 |
| `SingleSideUpdateMessage` | `messages.application` | `'G'` | 17 |
| `SystemEventMessage` | `messages.application` | `'S'` | 5 |
| `TradingActionMessage` | `messages.application` | `'H'` | 9 |
| `UnsequencedDataPacket` | `messages.session` | `'U'` | 1+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-phlxoptions-depthofmarket-itch-v1-7:build
```

