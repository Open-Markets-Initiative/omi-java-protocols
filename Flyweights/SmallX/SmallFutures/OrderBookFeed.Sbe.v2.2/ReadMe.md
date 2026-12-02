# The Small Exchange Order Book Feed Sbe v2.2

Generated Java Flyweights parser for SmallX Order Book Feed Sbe v2.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Small Exchange](..).

## Usage

Gradle project `:flyweights-smallx-smallfutures-orderbookfeed-sbe-v2-2` builds package `omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.dispatch.PacketDecoder;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Message;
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
| `IndexValueSnapshotMessage` | `messages.application` |  | 80 |
| `InstrumentTradingStatusIncrementalMessage` | `messages.application` |  | 25 |
| `MarketSummaryIncrementalMessage` | `messages.application` |  | 75 |
| `MarketSummarySnapshotMessage` | `messages.application` |  | 119 |
| `SingleInstrumentDefinitionIncrementalV2Message` | `messages.application` |  | 262 |
| `SingleInstrumentDefinitionSnapshotV2Message` | `messages.application` |  | 273 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Multileg Definition Incremental V 2 Message: 'Legs Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Multileg Definition Snapshot V 2 Message: 'Legs Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Book Incremental Message: 'Incremental Orders Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Book Snapshot Message: 'Snapshot Orders Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Bust Message: 'Trade Bust Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Correct Message: 'Trade Correct Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Trades Incremental Message: 'Incremental Trade Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-smallx-smallfutures-orderbookfeed-sbe-v2-2:build
```

