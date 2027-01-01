# Bolsa Mexicana de Valores Bmv Market Data Snapshot Intra v1.1

Generated Java parser for Bmv Bmv Market Data Snapshot Intra v1.1.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Bolsa Mexicana de Valores Market Data](..).

## Usage

Gradle project `:bmv-bmvmarketdata-snapshot-intra-v1-1` builds package `omi.bmv.bmvmarketdata.snapshot.intra.v1_1`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.BenchmarkMessage;

BenchmarkMessage message = new BenchmarkMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `PacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.dispatch.PacketStream;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;

PacketStream stream = new PacketStream();
for (PacketStream.Record record : stream.append(bytes, 0, bytes.length)) {
    for (Message message : record.decoded().messages()) {
        System.out.println(message);
    }
}
```

Each side of the connection has its own stream: `PacketStream`, `ClientPacketStream`. A record stating a length that is not valid fails the stream, which then reads nothing more.

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BenchmarkMessage` | `messages.application` |  | 149 |
| `BestOfferMessage` | `messages.application` |  | 18 |
| `CancellationsOfOrdersMessage` | `messages.application` |  | 21 |
| `CapitalMarketMultiplesMessage` | `messages.application` |  | 130 |
| `CapitalTradesMessage` | `messages.application` |  | 51 |
| `CapitalizationRulesMessage` | `messages.application` |  | 39 |
| `CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage` | `messages.application` |  | 66 |
| `CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage` | `messages.application` |  | 73 |
| `CatalogSentForInstrumentsBelongingToCapitalTracsMessage` | `messages.application` |  | 82 |
| `CatalogSentForInstrumentsBelongingToMutualFundsMessage` | `messages.application` |  | 78 |
| `CatalogueOfDebtAndMetalsInstrumentsMessage` | `messages.application` |  | 103 |
| `ChangesInStatusMessage` | `messages.application` |  | 7 |
| `ClosingPriceOriginMessage` | `messages.application` |  | 13 |
| `ConsolidatedExecutionOfOrdersMessage` | `messages.application` |  | 52 |
| `ConsolidatedInavMessage` | `messages.application` |  | 13 |
| `ConsolidatedTradeCancellationMessage` | `messages.application` |  | 13 |
| `ContinuousAuctionsBeginningMessage` | `messages.application` |  | 20 |
| `DepthMessage` | `messages.application` |  | 6 |
| `DerivativesMarketTradesMessage` | `messages.application` |  | 43 |
| `DollarBuySellMessage` | `messages.application` |  | 38 |
| `EquitiesMarketTradesMessage` | `messages.application` |  | 61 |
| `EventsSystemMessage` | `messages.application` |  | 22 |
| `ExecutionOfOrdersMessage` | `messages.application` |  | 32 |
| `ExistenceOfBidsAtMidPriceMessage` | `messages.application` |  | 6 |
| `GeneralIndicesMessage` | `messages.application` |  | 33 |
| `InavMessage` | `messages.application` |  | 12 |
| `IndicesComponentsMessage` | `messages.application` |  | 57 |
| `LastQuoteMessage` | `messages.application` |  | 23 |
| `LoginMessage` | `messages.application` |  | 17 |
| `LoginResponseMessage` | `messages.application` |  | 1 |
| `MiddlePriceExistingQuotesMessage` | `messages.application` |  | 5 |
| `MutualFundTradesMessage` | `messages.application` |  | 52 |
| `MutualFundsTradesMessage` | `messages.application` |  | 53 |
| `OpenInterestMessage` | `messages.application` |  | 8 |
| `OpeningOfContinuousAuctionsMessage` | `messages.application` |  | 21 |
| `OrderAdditionMessage` | `messages.application` |  | 34 |
| `OrderCancellationMessage` | `messages.application` |  | 16 |
| `OrderChangeMessage` | `messages.application` |  | 41 |
| `PricevolumeIndicatorMessage` | `messages.application` |  | 38 |
| `ProbableAllocationPriceMessage` | `messages.application` |  | 16 |
| `ProbablePriceOfAllocationMessage` | `messages.application` |  | 21 |
| `PublicOfferingsMessage` | `messages.application` |  | 66 |
| `ReferencePriceMessage` | `messages.application` |  | 14 |
| `RegistrationOfOrderMessage` | `messages.application` |  | 43 |
| `RegistryOperationsMessage` | `messages.application` |  | 61 |
| `RelationBetweenBmvbivaInstrumentsMessage` | `messages.application` |  | 9 |
| `ReplayRequestMessage` | `messages.application` |  | 7 |
| `ReplayResponseMessage` | `messages.application` |  | 8 |
| `ShortSalesBalancesPerInstrumentMessage` | `messages.application` |  | 44 |
| `SnapshotCompleteMessage` | `messages.application` |  | 6 |
| `SnapshotConsolidatedFeedRequestMessage` | `messages.application` |  | 7 |
| `SnapshotIndicesRequestMessage` | `messages.application` |  | 11 |
| `SnapshotRequestMessage` | `messages.application` |  | 6 |
| `SnapshotResponseMessage` | `messages.application` |  | 6 |
| `StatisticsOfInstrumentsMessage` | `messages.application` |  | 44 |
| `StatusChangesMessage` | `messages.application` |  | 5 |
| `SystemEventsMessage` | `messages.application` |  | 31 |
| `TradabilityMessage` | `messages.application` |  | 64 |
| `TradeCancellationMessage` | `messages.application` |  | 8 |
| `VirtualTradesMessage` | `messages.application` |  | 25 |
| `WeightedAveragePriceMessage` | `messages.application` |  | 21 |
| `WeightedAveragePriceSettlementPricesMessage` | `messages.application` |  | 20 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :bmv-bmvmarketdata-snapshot-intra-v1-1:build
```

Run the round trip alone:

```
gradle :bmv-bmvmarketdata-snapshot-intra-v1-1:roundTrip
```

