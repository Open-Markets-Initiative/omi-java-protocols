# Chicago Board Options Exchange Europe Derivatives Multicast Depth Of Book Pitch v1.11

Generated Java Flyweights parser for Cboe Europe Derivatives Multicast Depth Of Book Pitch v1.11.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Europe Derivatives](..).

## Usage

Gradle project `:flyweights-cboe-cedxderivatives-multicastdepthofbook-pitch-v1-11` builds package `omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.dispatch.PacketDecoder;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.Message;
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

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderLongMessage` | `messages.application` |  | 33 |
| `AddOrderShortMessage` | `messages.application` |  | 23 |
| `AuctionCancelMessage` | `messages.application` |  | 12 |
| `AuctionLiquidityMessage` | `messages.application` |  | 13+ |
| `AuctionNotificationMessage` | `messages.application` |  | 41 |
| `AuctionSummaryMessage` | `messages.application` |  | 25 |
| `ComplexInstrumentDefinitionMessage` | `messages.application` |  | 19+ |
| `DeleteOrderMessage` | `messages.application` |  | 12 |
| `EndOfDaySummaryMessage` | `messages.application` |  | 63 |
| `EndOfSession` | `messages.application` |  | 4 |
| `FastStatusMessage` | `messages.application` |  | 11 |
| `FuturesInstrumentDefinitionMessage` | `messages.application` |  | 33 |
| `ModifyOrderLongMessage` | `messages.application` |  | 24 |
| `ModifyOrderShortMessage` | `messages.application` |  | 16 |
| `OpeningAuctionUpdateMessage` | `messages.application` |  | 62 |
| `OptionsInstrumentDefinitionMessage` | `messages.application` |  | 42 |
| `ReduceSizeLongMessage` | `messages.application` |  | 16 |
| `ReduceSizeShortMessage` | `messages.application` |  | 14 |
| `SettlementMessage` | `messages.application` |  | 23 |
| `TimeMessage` | `messages.application` |  | 4 |
| `TradeBreakMessage` | `messages.application` |  | 12 |
| `TradingStatusMessage` | `messages.application` |  | 16 |
| `TransactionBeginMessage` | `messages.application` |  | 4 |
| `TransactionEndMessage` | `messages.application` |  | 4 |
| `UnitClearMessage` | `messages.application` |  | 4 |
| `WidthUpdateMessage` | `messages.application` |  | 17 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Auction Trade Message: 'Execution Flags' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Executed At Price Size Message: 'Execution Flags' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Executed Message: 'Execution Flags' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Extended Message: 'Extended Trade Flags' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Long Message: 'Trade Flags' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Short Message: 'Trade Flags' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-cedxderivatives-multicastdepthofbook-pitch-v1-11:build
```

