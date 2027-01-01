# National Association of Securities Dealers Automated Quotations (Nasdaq) Last Sale Plus Itch v3.0

Generated Java Flyweights parser for Nasdaq Last Sale Plus Itch v3.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-nlsplus-itch-v3-0` builds package `omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.dispatch.PacketDecoder;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.Message;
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
| `AdjustedClosingPriceMessage` | `messages.application` | `'G'` | 13 |
| `EndOfDayTradeSummaryMessage` | `messages.application` | `'J'` | 33 |
| `IpoInformationMessage` | `messages.application` | `'I'` | 14 |
| `IpoQuotingPeriodUpdateMessage` | `messages.application` | `'K'` | 17 |
| `LongFormAdjustedClosingPriceMessage` | `messages.application` | `'g'` | 17 |
| `LongFormEndOfDayTradeSummaryMessage` | `messages.application` | `'j'` | 49 |
| `LongFormTradeCancelErrorMessage` | `messages.application` | `'x'` | 44 |
| `LongFormTradeCorrectionMessage` | `messages.application` | `'c'` | 70 |
| `LongFormTradeReportMessage` | `messages.application` | `'t'` | 44 |
| `MwcbDeclineLevelMessage` | `messages.application` | `'V'` | 24 |
| `MwcbStatusMessage` | `messages.application` | `'W'` | 1 |
| `NextSharesEndOfDayTradeSummaryMessage` | `messages.application` | `'N'` | 49 |
| `NextSharesTradeCancelErrorMessage` | `messages.application` | `'O'` | 44 |
| `NextSharesTradeCorrectionMessage` | `messages.application` | `'Z'` | 70 |
| `NextSharesTradeReportMessage` | `messages.application` | `'M'` | 44 |
| `OperationalHaltMessage` | `messages.application` | `'h'` | 10 |
| `RegShoShortSalePriceTestRestrictedIndicatorMessage` | `messages.application` | `'Y'` | 9 |
| `StockDirectoryMessage` | `messages.application` | `'R'` | 40 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 15 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |
| `TradeCancelErrorMessage` | `messages.application` | `'X'` | 40 |
| `TradeCorrectionMessage` | `messages.application` | `'C'` | 62 |
| `TradeReportMessage` | `messages.application` | `'T'` | 40 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-nlsplus-itch-v3-0:build
```

