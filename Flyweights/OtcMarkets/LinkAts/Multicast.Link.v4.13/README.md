# OTC Markets Group OTC Markets Multicast Link v4.13

Generated Java Flyweights parser for OtcMarkets OTC Markets Multicast Link v4.13.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [OTC Link ATS](..).

## Usage

Gradle project `:flyweights-otcmarkets-linkats-multicast-link-v4-13` builds package `omi.flyweights.otcmarkets.linkats.multicast.link.v4_13`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.dispatch.PacketDecoder;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_13.types.Message;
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
| `EndOfSpinMessage` | `messages.application` | `'\f'` | 21 |
| `ExtendedSecurityMessage` | `messages.application` | `'\u000F'` | 162+ |
| `ExtendedSecurityNoCusipMessage` | `messages.application` | `'\u0010'` | 153+ |
| `ExtendedTradeMessage` | `messages.application` | `'\u0012'` | 51 |
| `FractionalExtendedSecurityMessage` | `messages.application` | `'\u0018'` | 170+ |
| `FractionalExtendedSecurityNoCusipMessage` | `messages.application` | `'\u0019'` | 161+ |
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

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-otcmarkets-linkats-multicast-link-v4-13:build
```

