# National Association of Securities Dealers Automated Quotations (Nasdaq) Ise Depth Combo Market Data Feed Itch v1.0

Generated Java Flyweights parser for Nasdaq Ise Depth Combo Market Data Feed Itch v1.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq ISE](..).

## Usage

Gradle project `:flyweights-nasdaq-iseoptions-depthcombofeed-itch-v1-0` builds package `omi.flyweights.nasdaq.iseoptions.depthcombofeed.itch.v1_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.nasdaq.iseoptions.depthcombofeed.itch.v1_0.dispatch.PacketDecoder;
import omi.flyweights.nasdaq.iseoptions.depthcombofeed.itch.v1_0.types.Message;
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
| `ComplexStrategyDirectoryMessage` | `messages.application` | `'R'` | 26+ |
| `ComplexStrategyTickerMessage` | `messages.application` | `'t'` | 51 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `StrategyOpenClosedMessage` | `messages.application` | `'O'` | 11 |
| `StrategyTradingActionMessage` | `messages.application` | `'H'` | 11 |
| `SystemEventMessage` | `messages.application` | `'S'` | 13 |
| `UnsequencedDataPacket` | `messages.session` | `'U'` | 1+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Strategy Depth Incremental Message: an entry of 'Depth Incrementals' holds a member Flyweights does not read: 'Price' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-iseoptions-depthcombofeed-itch-v1-0:build
```

