# National Association of Securities Dealers Automated Quotations (Nasdaq) TotalView Itch AsciiItch v3.2

Generated Java Flyweights parser for Nasdaq TotalView Itch AsciiItch v3.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-totalview-asciiitch-v3-2` builds package `omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2.dispatch.PacketDecoder;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2.types.Message;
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
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `MarketParticipantPositionMessage` | `messages.application` | `'L'` | 15 |
| `RegShoShortSalePriceTestRestrictedIndicatorMessage` | `messages.application` | `'Y'` | 9 |
| `RetailPriceImprovementIndicatorMessage` | `messages.application` | `'N'` | 9 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 14 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Add Order Message: 'Order Reference Number' is a TextInteger field, which Flyweights does not read yet
- Add Order With Mpid Message: 'Order Reference Number' is a TextInteger field, which Flyweights does not read yet
- Broken Trade Message: 'Match Number' is a TextInteger field, which Flyweights does not read yet
- Cross Trade Message: 'Cross Shares' is a TextInteger field, which Flyweights does not read yet
- Debug Packet: 'Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Accepted Packet: 'Accepted Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Request Packet: 'Requested Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Milliseconds Message: 'Millisecond' is a TextInteger field, which Flyweights does not read yet
- Net Order Imbalance Indicator Message: 'Paired Shares' is a TextInteger field, which Flyweights does not read yet
- Order Cancel Message: 'Order Reference Number' is a TextInteger field, which Flyweights does not read yet
- Order Delete Message: 'Order Reference Number' is a TextInteger field, which Flyweights does not read yet
- Order Executed Message: 'Order Reference Number' is a TextInteger field, which Flyweights does not read yet
- Order Executed With Price Message: 'Order Reference Number' is a TextInteger field, which Flyweights does not read yet
- Order Replace Message: 'Original Order Reference Number' is a TextInteger field, which Flyweights does not read yet
- Seconds Message: 'Second' is a TextInteger field, which Flyweights does not read yet
- Stock Directory Message: 'Round Lot Size' is a TextInteger field, which Flyweights does not read yet
- Trade Message: 'Order Reference Number' is a TextInteger field, which Flyweights does not read yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-totalview-asciiitch-v3-2:build
```

