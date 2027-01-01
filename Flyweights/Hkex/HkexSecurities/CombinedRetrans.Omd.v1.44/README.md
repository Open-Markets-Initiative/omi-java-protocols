# Hong Kong Exchanges and Clearing Orion Market Data Cash Combined Retransmission Omd v1.44

Generated Java Flyweights parser for Hkex Orion Market Data Cash Combined Retransmission Omd v1.44.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Hkex Securities Market](..).

## Usage

Gradle project `:flyweights-hkex-hkexsecurities-combinedretrans-omd-v1-44` builds package `omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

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
| `LogonMessage` | `messages.application` |  | 12 |
| `LogonResponseMessage` | `messages.application` |  | 4 |
| `MarketDefinitionMessage` | `messages.application` |  | 36 |
| `MarketTurnoverMessage` | `messages.application` |  | 16 |
| `ModifyOrderMessage` | `messages.application` |  | 24 |
| `NominalPriceMessage` | `messages.application` |  | 8 |
| `OrderImbalanceMessage` | `messages.application` |  | 16 |
| `ReferencePriceMessage` | `messages.application` |  | 16 |
| `RefreshCompleteMessage` | `messages.application` |  | 4 |
| `RetransmissionRequestMessage` | `messages.application` |  | 12 |
| `RetransmissionResponseMessage` | `messages.application` |  | 12 |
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
gradle :flyweights-hkex-hkexsecurities-combinedretrans-omd-v1-44:build
```

