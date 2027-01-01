# Bolsa Mexicana de Valores Bmv Market Data Snapshot Intra v1.1

Generated Java Flyweights parser for Bmv Bmv Market Data Snapshot Intra v1.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Bolsa Mexicana de Valores Market Data](..).

## Usage

Gradle project `:flyweights-bmv-bmvmarketdata-snapshot-intra-v1-1` builds package `omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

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
| `DepthMessage` | `messages.application` |  | 6+ |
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

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-bmv-bmvmarketdata-snapshot-intra-v1-1:build
```

