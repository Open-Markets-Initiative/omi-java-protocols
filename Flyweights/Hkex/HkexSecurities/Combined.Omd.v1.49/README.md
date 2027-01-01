# Hong Kong Exchanges and Clearing Orion Market Data Cash Combined Omd v1.49

Generated Java Flyweights parser for Hkex Orion Market Data Cash Combined Omd v1.49.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Hkex Securities Market](..).

## Usage

Gradle project `:flyweights-hkex-hkexsecurities-combined-omd-v1-49` builds package `omi.flyweights.hkex.hkexsecurities.combined.omd.v1_49`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.hkex.hkexsecurities.combined.omd.v1_49.dispatch.PacketDecoder;
import omi.flyweights.hkex.hkexsecurities.combined.omd.v1_49.types.Message;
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
| `AddOddLotOrderMessage` | `messages.application` |  | 24 |
| `AddOrderMessage` | `messages.application` |  | 28 |
| `AggregateOrderBookUpdateMessage` | `messages.application` |  | 8+ |
| `BrokerQueueMessage` | `messages.application` |  | 8+ |
| `ClosingPriceMessage` | `messages.application` |  | 12 |
| `CurrencyRateMessage` | `messages.application` |  | 12 |
| `DeleteOddLotOrderMessage` | `messages.application` |  | 16 |
| `DeleteOrderMessage` | `messages.application` |  | 16 |
| `DisasterRecoverySignalMessage` | `messages.application` |  | 4 |
| `IndexDataMessage` | `messages.application` |  | 108 |
| `IndexDefinitionMessage` | `messages.application` |  | 16 |
| `IndicativeEquilibriumPriceMessage` | `messages.application` |  | 16 |
| `LiquidityProviderMessage` | `messages.application` |  | 6+ |
| `MarketDefinitionMessage` | `messages.application` |  | 36 |
| `MarketTurnoverMessage` | `messages.application` |  | 16 |
| `ModifyOrderMessage` | `messages.application` |  | 24 |
| `NominalPriceMessage` | `messages.application` |  | 8 |
| `OrderImbalanceMessage` | `messages.application` |  | 16 |
| `ReferencePriceMessage` | `messages.application` |  | 16 |
| `RefreshCompleteMessage` | `messages.application` |  | 4 |
| `SecurityDefinitionMessage` | `messages.application` |  | 540+ |
| `SecurityStatusMessage` | `messages.application` |  | 8 |
| `SequenceResetMessage` | `messages.application` |  | 4 |
| `StatisticsMessage` | `messages.application` |  | 48 |
| `StockConnectDailyQuotaBalanceMessage` | `messages.application` |  | 20 |
| `StockConnectMarketTurnoverMessage` | `messages.application` |  | 28 |
| `TradeCancelMessage` | `messages.application` |  | 8 |
| `TradeMessage` | `messages.application` |  | 28 |
| `TradeTickerMessage` | `messages.application` |  | 32 |
| `TradingSessionStatusMessage` | `messages.application` |  | 28 |
| `VcmTriggerMessage` | `messages.application` |  | 32 |
| `YieldMessage` | `messages.application` |  | 8 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- News Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-hkex-hkexsecurities-combined-omd-v1-49:build
```

