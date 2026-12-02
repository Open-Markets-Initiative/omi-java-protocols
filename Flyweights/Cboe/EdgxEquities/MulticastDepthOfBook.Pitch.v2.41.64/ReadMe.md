# Chicago Board Options Exchange Multicast Depth Of Book Pitch v2.41.64

Generated Java Flyweights parser for Cboe Multicast Depth Of Book Pitch v2.41.64.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Edgx Equities](..).

## Usage

Gradle project `:flyweights-cboe-edgxequities-multicastdepthofbook-pitch-v2-41-64` builds package `omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.dispatch.PacketDecoder;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.types.Message;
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
| `EqAddOrderExpandedMessage` | `messages.application` |  | 39 |
| `EqAddOrderLongMessage` | `messages.application` |  | 32 |
| `EqAddOrderShortMessage` | `messages.application` |  | 24 |
| `EqAuctionSummaryMessage` | `messages.application` |  | 25 |
| `EqAuctionUpdateMessage` | `messages.application` |  | 45 |
| `EqDeleteOrderMessage` | `messages.application` |  | 12 |
| `EqEndOfSession` | `messages.application` |  | 4 |
| `EqModifyOrderLongMessage` | `messages.application` |  | 25 |
| `EqModifyOrderShortMessage` | `messages.application` |  | 17 |
| `EqOrderExecutedAtPriceSizeMessage` | `messages.application` |  | 36 |
| `EqOrderExecutedMessage` | `messages.application` |  | 24 |
| `EqReduceSizeLongMessage` | `messages.application` |  | 16 |
| `EqReduceSizeShortMessage` | `messages.application` |  | 14 |
| `EqRetailPriceImprovementMessage` | `messages.application` |  | 13 |
| `EqTimeMessage` | `messages.application` |  | 4 |
| `EqTradeBreakMessage` | `messages.application` |  | 12 |
| `EqTradeExpandedMessage` | `messages.application` |  | 41 |
| `EqTradeLongMessage` | `messages.application` |  | 39 |
| `EqTradeShortMessage` | `messages.application` |  | 31 |
| `EqTradingStatusMessage` | `messages.application` |  | 16 |
| `EqUnitClearMessage` | `messages.application` |  | 4 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-edgxequities-multicastdepthofbook-pitch-v2-41-64:build
```

