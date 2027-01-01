# National Association of Securities Dealers Automated Quotations (Nasdaq) Genium INET Auxiliary Market Data GeniumAmd v2.28.7

Generated Java Flyweights parser for Nasdaq Genium INET Auxiliary Market Data GeniumAmd v2.28.7.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Nordic Derivatives](..).

## Usage

Gradle project `:flyweights-nasdaq-nordicderivatives-marketdata-geniumamd-v2-28-7` builds package `omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.dispatch.PacketDecoder;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Message;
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
| `BrokenTradeMessage` | `messages.application` | `'B'` | 12 |
| `CombinationOrderBookLegDirectory` | `messages.application` | `'M'` | 17 |
| `MarketByLevelMessage` | `messages.application` | `'W'` | 27 |
| `MarketDirectory` | `messages.application` | `'V'` | 38 |
| `OpenInterestMesssage` | `messages.application` | `'o'` | 20 |
| `OrderBookDirectory` | `messages.application` | `'R'` | 153 |
| `PriceMessage` | `messages.application` | `'p'` | 14 |
| `QuoteRequestMessage` | `messages.application` | `'q'` | 30 |
| `ReportedTrade` | `messages.application` | `'r'` | 72 |
| `SecondsMessage` | `messages.application` | `'T'` | 4 |
| `SystemEventMessage` | `messages.application` | `'S'` | 5 |
| `TickSizeTableEntry` | `messages.application` | `'L'` | 24 |
| `UnderlyingPriceMessage` | `messages.application` | `'U'` | 60 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nordicderivatives-marketdata-geniumamd-v2-28-7:build
```

