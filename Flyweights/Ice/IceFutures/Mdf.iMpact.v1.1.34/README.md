# Intercontinental Exchange Multicast Data Feed iMpact v1.1.34

Generated Java Flyweights parser for Ice Multicast Data Feed iMpact v1.1.34.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Intercontinental Exchange Futures](..).

## Usage

Gradle project `:flyweights-ice-icefutures-mdf-impact-v1-1-34` builds package `omi.flyweights.ice.icefutures.mdf.impact.v1_1_34`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.dispatch.PacketDecoder;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Message;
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
| `AddOrModifyOrderMessage` | `messages.application` | `'E'` | 50 |
| `AddPriceLevelMessage` | `messages.application` | `'t'` | 34 |
| `CancelledTradeMessage` | `messages.application` | `'I'` | 36 |
| `ChangePriceLevelMessage` | `messages.application` | `'s'` | 34 |
| `ClosePriceMessage` | `messages.application` | `'c'` | 20 |
| `DeleteOrderMessage` | `messages.application` | `'F'` | 24 |
| `DeletePriceLevelMessage` | `messages.application` | `'r'` | 14 |
| `EndOfDayMarketSummaryMessage` | `messages.application` | `'u'` | 80 |
| `FixingIndicativePriceMessageMessage` | `messages.application` | `'0'` | 25 |
| `FixingLockdownMessage` | `messages.application` | `'4'` | 78 |
| `FixingTransitionMessage` | `messages.application` | `'3'` | 25 |
| `IndexPricesMessage` | `messages.application` | `'z'` | 65 |
| `IntervalPriceLimitNotificationMessage` | `messages.application` | `'V'` | 34 |
| `InvestigatedTradeMessage` | `messages.application` | `'H'` | 37 |
| `MarketEventMessage` | `messages.application` | `'f'` | 13 |
| `MarketSnapshotMessage` | `messages.application` | `'C'` | 133 |
| `MarketSnapshotOrderMessage` | `messages.application` | `'D'` | 41 |
| `MarketSnapshotPriceLevelMessage` | `messages.application` | `'m'` | 26 |
| `MarketStateChangeMessage` | `messages.application` | `'K'` | 13 |
| `MarketStatisticsMessage` | `messages.application` | `'J'` | 52 |
| `MessageBundleMarker` | `messages.application` | `'T'` | 10 |
| `NewExpiryMessage` | `messages.application` | `'R'` | 509 |
| `NewFuturesStrategyDefinitionMessage` | `messages.application` | `'9'` | 510+ |
| `NewOptionsMarketDefinitionMessage` | `messages.application` | `'l'` | 329 |
| `NewOptionsStrategyDefinitionMessage` | `messages.application` | `'U'` | 123+ |
| `OldStyleOptionsTradeAndMarketStatsMessage` | `messages.application` | `'W'` | 83 |
| `OpenInterestMessage` | `messages.application` | `'M'` | 30 |
| `OpenPriceMessage` | `messages.application` | `'N'` | 20 |
| `OptionOpenInterestMessage` | `messages.application` | `'v'` | 26 |
| `OptionSettlementPriceMessage` | `messages.application` | `'w'` | 53 |
| `PreOpenPriceIndicatorMessage` | `messages.application` | `'g'` | 25 |
| `RfqMessage` | `messages.application` | `'k'` | 31 |
| `SettlementPriceMessage` | `messages.application` | `'O'` | 37 |
| `SpotMarketTradeMessage` | `messages.application` | `'Y'` | 50 |
| `StripInfoMessage` | `messages.application` | `'i'` | 88 |
| `SystemTextMessage` | `messages.application` | `'L'` | 1008 |
| `TradeMessage` | `messages.application` | `'G'` | 46 |
| `TransactionEndMarkerForEmptyLastBundleMessage` | `messages.application` | `'e'` | 8 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Special Field Message: an entry of 'Special Field' holds a member Flyweights does not read: 'Variable Field' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-ice-icefutures-mdf-impact-v1-1-34:build
```

