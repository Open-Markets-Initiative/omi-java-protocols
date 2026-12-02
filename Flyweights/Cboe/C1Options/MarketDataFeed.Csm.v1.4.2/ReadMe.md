# Chicago Board Options Exchange Market Data Feed Csm v1.4.2

Generated Java Flyweights parser for Cboe Market Data Feed Csm v1.4.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe C1 Options](..).

## Usage

Gradle project `:flyweights-cboe-c1options-marketdatafeed-csm-v1-4-2` builds package `omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.dispatch.PacketDecoder;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Message;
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
| `MarketDataControlMessage` | `messages.application` | `'\u0019'` | 1 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Current Market Refresh Message: an entry of 'Md Entry' holds a member Flyweights does not read: 'Md Entry Px' is not a field of fixed width and position, which is all Flyweights reads yet
- Current Market Update Message: an entry of 'Md Entry' holds a member Flyweights does not read: 'Md Entry Px' is not a field of fixed width and position, which is all Flyweights reads yet
- Expected Opening Price And Size Message: 'Eop' is not a field of fixed width and position, which is all Flyweights reads yet
- Index Value Message: 'Symbol' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Data Refresh Message: 'Prev Close Px' is not a field of fixed width and position, which is all Flyweights reads yet
- Recap Update Message: 'Prev Close Px' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Definition Message: 'Security Type' is not a field of fixed width and position, which is all Flyweights reads yet
- Settlement Value Message: an entry of 'Settlement Value Md Entry' holds a member Flyweights does not read: 'Md Entry Px' is not a field of fixed width and position, which is all Flyweights reads yet
- Summary Message: 'Net Chg Prev Day' is not a field of fixed width and position, which is all Flyweights reads yet
- Ticker Message: an entry of 'Ticker Md Entry' holds a member Flyweights does not read: 'Md Entry Px' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-c1options-marketdatafeed-csm-v1-4-2:build
```

