# Imperative Execution Depth Of Book Aspen v1.13

Generated Java Flyweights parser for Imperative Depth Of Book Aspen v1.13.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Intelligent Cross](..).

## Usage

Gradle project `:flyweights-imperative-intelligentcross-depthofbook-aspen-v1-13` builds package `omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.dispatch.PacketDecoder;
import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.types.Message;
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
| `MarketEventMessage` | `messages.application` | `'A'` | 11 |
| `NewOrderAddMessage` | `messages.application` | `'D'` | 46 |
| `OrderCancelAllMessage` | `messages.application` | `'G'` | 18 |
| `OrderExecutedMessage` | `messages.application` | `'J'` | 39 |
| `OrderPartialCancelMessage` | `messages.application` | `'F'` | 22 |
| `OrderUpdatedMessage` | `messages.application` | `'H'` | 30 |
| `SymbolInformationMessage` | `messages.application` | `'B'` | 27 |
| `SymbolStateMessage` | `messages.application` | `'C'` | 27 |
| `TradeBreakMessage` | `messages.application` | `'M'` | 18 |
| `TradeMessage` | `messages.application` | `'K'` | 50 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-imperative-intelligentcross-depthofbook-aspen-v1-13:build
```

