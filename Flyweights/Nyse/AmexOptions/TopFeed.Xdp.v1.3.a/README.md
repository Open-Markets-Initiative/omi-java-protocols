# New York Stock Exchange Top Feed Xdp v1.3.a

Generated Java Flyweights parser for Nyse Top Feed Xdp v1.3.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nyse Amex Options](..).

## Usage

Gradle project `:flyweights-nyse-amexoptions-topfeed-xdp-v1-3-a` builds package `omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.dispatch.PacketDecoder;
import omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.types.Message;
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
| `OutrightBoldRfqMessage` | `messages.application` |  | 28 |
| `OutrightCrossingRfqMessage` | `messages.application` |  | 24 |
| `OutrightImbalanceMessage` | `messages.application` |  | 32 |
| `OutrightQuoteMessage` | `messages.application` |  | 36 |
| `OutrightSeriesStatusMessage` | `messages.application` |  | 20 |
| `OutrightSummaryMessage` | `messages.application` |  | 36 |
| `OutrightTradeCancelMessage` | `messages.application` |  | 20 |
| `OutrightTradeCorrectionMessage` | `messages.application` |  | 36 |
| `OutrightTradeMessage` | `messages.application` |  | 32 |
| `RefreshOutrightImbalanceMessage` | `messages.application` |  | 32 |
| `RefreshOutrightQuoteMessage` | `messages.application` |  | 36 |
| `RefreshOutrightTradeMessage` | `messages.application` |  | 32 |
| `SequenceNumberResetMessage` | `messages.application` |  | 12 |
| `SeriesIndexMappingMessage` | `messages.application` |  | 56 |
| `StreamIdMessage` | `messages.application` |  | 4 |
| `UnderlyingIndexMappingMessage` | `messages.application` |  | 24 |
| `UnderlyingStatusMessage` | `messages.application` |  | 20 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nyse-amexoptions-topfeed-xdp-v1-3-a:build
```

