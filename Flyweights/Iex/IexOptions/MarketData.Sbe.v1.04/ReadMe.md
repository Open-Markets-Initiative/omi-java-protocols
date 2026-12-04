# Investors Exchange Market Data Sbe v1.04

Generated Java Flyweights parser for Iex Market Data Sbe v1.04.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [IEX Options](..).

## Usage

Gradle project `:flyweights-iex-iexoptions-marketdata-sbe-v1-04` builds package `omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderCustomerMessage` | `messages.application` |  | 34 |
| `AddOrderNonCustomerMessage` | `messages.application` |  | 33 |
| `DeepTradeBreakMessage` | `messages.application` |  | 20 |
| `DeleteOrderMessage` | `messages.application` |  | 20 |
| `HeartbeatMessage` | `messages.application` |  | 12 |
| `InstrumentClearMessage` | `messages.application` |  | 12 |
| `LiquidityEventCancelMessage` | `messages.application` |  | 16 |
| `LiquidityEventExecutionMessage` | `messages.application` |  | 36 |
| `LiquidityEventNotificationMessage` | `messages.application` |  | 39 |
| `ModifyOrderMessage` | `messages.application` |  | 33 |
| `OptionsAuctionSummaryMessage` | `messages.application` |  | 25 |
| `OptionsAuctionWidthUpdateMessage` | `messages.application` |  | 13 |
| `OrderExecutionMessage` | `messages.application` |  | 45 |
| `QuoteUpdateCustomerInterestMessage` | `messages.application` |  | 45 |
| `QuoteUpdateNoCustomerInterestMessage` | `messages.application` |  | 37 |
| `RetransmissionRequestMessage` | `messages.application` |  | 41 |
| `RetransmissionResponseMessage` | `messages.application` |  | 26 |
| `SequenceNumberResetMessage` | `messages.application` |  | 20 |
| `SessionShutdownMessage` | `messages.application` |  | 12 |
| `SnapshotHeaderMessage` | `messages.application` |  | 20 |
| `TopsTradeBreakMessage` | `messages.application` |  | 21 |
| `TradeCorrectionMessage` | `messages.application` |  | 41 |
| `TradeMessage` | `messages.application` |  | 33 |
| `TradingStatusMessage` | `messages.application` |  | 13 |
| `UnderlyingRefDataMessage` | `messages.application` |  | 31 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Sequenced Packet Message: its layout is not one the Classes target can lay out either
- Symbol Mapping Message: 'Maturity Date' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-iex-iexoptions-marketdata-sbe-v1-04:build
```

