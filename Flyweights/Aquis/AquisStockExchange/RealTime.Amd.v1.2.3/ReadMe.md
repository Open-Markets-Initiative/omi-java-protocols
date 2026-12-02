# Aquis Exchange Real Time Market Data Feed Amd v1.2.3

Generated Java Flyweights parser for Aquis Real Time Market Data Feed Amd v1.2.3.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Aquis Stock Exchange](..).

## Usage

Gradle project `:flyweights-aquis-aquisstockexchange-realtime-amd-v1-2-3` builds package `omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.dispatch.PacketDecoder;
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Message;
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
| `AodUpdateMessage` | `messages.application` | `'\u0011'` | 22 |
| `OrderAddMessage` | `messages.application` | `'\u0002'` | 27 |
| `OrderCancelMessage` | `messages.application` | `'\u0003'` | 14 |
| `OrderModifyMessage` | `messages.application` | `'\u0004'` | 26 |
| `QuoteAddReplaceMessage` | `messages.application` | `'\u0014'` | 36 |
| `QuoteCancelMessage` | `messages.application` | `'\u0015'` | 12 |
| `SecurityDefinitionMessage` | `messages.application` | `'\b'` | 28 |
| `SecurityStatisticsMessage` | `messages.application` | `'\u0016'` | 19 |
| `SecurityStatusMessage` | `messages.application` | `'\t'` | 12 |
| `TickTableDataMessage` | `messages.application` | `'\u0007'` | 27 |
| `TradeBustMessage` | `messages.application` | `'\u0006'` | 30 |
| `TradeMessage` | `messages.application` | `'\u0005'` | 35 |
| `TradeReportCancelMessage` | `messages.application` | `'\u001B'` | 59 |
| `TradeReportMessage` | `messages.application` | `'\u0019'` | 39 |
| `TradeReportModifyMessage` | `messages.application` | `'\u001A'` | 51 |
| `TraderDefinitionMessage` | `messages.application` | `'\u0017'` | 18 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-aquis-aquisstockexchange-realtime-amd-v1-2-3:build
```

