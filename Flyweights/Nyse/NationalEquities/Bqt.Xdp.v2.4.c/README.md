# New York Stock Exchange Best Quote And Trade Xdp v2.4.c

Generated Java Flyweights parser for Nyse Best Quote And Trade Xdp v2.4.c.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nyse National Equities](..).

## Usage

Gradle project `:flyweights-nyse-nationalequities-bqt-xdp-v2-4-c` builds package `omi.flyweights.nyse.nationalequities.bqt.xdp.v2_4_c`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.nyse.nationalequities.bqt.xdp.v2_4_c.dispatch.PacketDecoder;
import omi.flyweights.nyse.nationalequities.bqt.xdp.v2_4_c.types.Message;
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
| `BestQuotesMessage` | `messages.application` |  | 31 |
| `ConsolidatedFractionalStockSummaryMessage` | `messages.application` |  | 62 |
| `ConsolidatedFractionalVolumeMessage` | `messages.application` |  | 18 |
| `ConsolidatedSingleSidedQuoteMessage` | `messages.application` |  | 21 |
| `ConsolidatedTradeCancelMessage` | `messages.application` |  | 22 |
| `ConsolidatedTradeCorrectionMessage` | `messages.application` |  | 38 |
| `ConsolidatedTradeMessage` | `messages.application` |  | 34 |
| `HeartbeatResponseMessage` | `messages.application` |  | 10 |
| `MessageUnavailableMessage` | `messages.application` |  | 10 |
| `RefreshRequestMessage` | `messages.application` |  | 16 |
| `RequestResponseMessage` | `messages.application` |  | 25 |
| `RetransmissionRequestMessage` | `messages.application` |  | 20 |
| `SecurityStatusMessage` | `messages.application` |  | 42 |
| `SequenceNumberResetMessage` | `messages.application` |  | 10 |
| `SourceTimeReferenceMessage` | `messages.application` |  | 12 |
| `SymbolClearMessage` | `messages.application` |  | 18 |
| `SymbolIndexMappingMessage` | `messages.application` |  | 40 |
| `SymbolIndexMappingRequestMessage` | `messages.application` |  | 17 |
| `TrfFractionalPriorDayTradeCancelMessage` | `messages.application` |  | 40 |
| `TrfFractionalPriorDayTradeMessage` | `messages.application` |  | 44 |
| `TrfFractionalTradeCorrectionMessage` | `messages.application` |  | 50 |
| `TrfFractionalTradeMessage` | `messages.application` |  | 46 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Refresh Header Message: 'Full Refresh Header' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nyse-nationalequities-bqt-xdp-v2-4-c:build
```

