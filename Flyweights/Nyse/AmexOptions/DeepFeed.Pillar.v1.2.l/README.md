# New York Stock Exchange Deep Feed Pillar v1.2.l

Generated Java Flyweights parser for Nyse Deep Feed Pillar v1.2.l.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nyse Amex Options](..).

## Usage

Gradle project `:flyweights-nyse-amexoptions-deepfeed-pillar-v1-2-l` builds package `omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_l`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_l.dispatch.PacketDecoder;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_l.types.Message;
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
| `ComplexSeriesIndexMappingMessage` | `messages.application` |  | 9+ |
| `HeartbeatResponseMessage` | `messages.application` |  | 10 |
| `MessageUnavailableMessage` | `messages.application` |  | 10 |
| `OptionsAddOrderMessage` | `messages.application` |  | 36 |
| `OptionsAddOrderRefreshMessage` | `messages.application` |  | 40 |
| `OptionsCrossTradeMessage` | `messages.application` |  | 25 |
| `OptionsDeleteOrderMessage` | `messages.application` |  | 21 |
| `OptionsImbalanceMessage` | `messages.application` |  | 61 |
| `OptionsModifyOrderMessage` | `messages.application` |  | 31 |
| `OptionsNonDisplayedTradeMessage` | `messages.application` |  | 30 |
| `OptionsOrderExecutionMessage` | `messages.application` |  | 38 |
| `OptionsOutrightSeriesSummaryMessage` | `messages.application` |  | 32 |
| `OptionsReplaceOrderMessage` | `messages.application` |  | 39 |
| `OptionsSeriesRfqMessage` | `messages.application` |  | 40 |
| `OptionsStatusMessage` | `messages.application` |  | 19 |
| `OptionsTradeCancelMessage` | `messages.application` |  | 16 |
| `OutrightSeriesIndexMappingMessage` | `messages.application` |  | 51 |
| `RefreshRequestMessage` | `messages.application` |  | 16 |
| `RequestResponseMessage` | `messages.application` |  | 25 |
| `RetransmissionRequestMessage` | `messages.application` |  | 20 |
| `SecurityStatusMessage` | `messages.application` |  | 42 |
| `SequenceNumberResetMessage` | `messages.application` |  | 10 |
| `SourceTimeReferenceMessage` | `messages.application` |  | 12 |
| `SymbolClearMessage` | `messages.application` |  | 16 |
| `SymbolIndexMappingMessage` | `messages.application` |  | 40 |
| `SymbolIndexMappingRequestMessage` | `messages.application` |  | 17 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Refresh Header Message: 'Full Refresh Header' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nyse-amexoptions-deepfeed-pillar-v1-2-l:build
```

