# National Association of Securities Dealers Automated Quotations (Nasdaq) Output Utp v3.0.Hft

Generated Java parser for Nasdaq Output Utp v3.0.Hft.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Nasdaq UTP Trade Data Feed](..).

## Usage

Gradle project `:nasdaq-utdf-output-utp-v3-0-hft` builds package `omi.nasdaq.utdf.output.utp.v3_0_hft`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nasdaq.utdf.output.utp.v3_0_hft.messages.application.AuctionCollarMessage;

AuctionCollarMessage message = new AuctionCollarMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionCollarMessage` | `messages.application` |  | 40 |
| `ClosingTradeSummaryReportMessage` | `messages.application` |  | 47 |
| `CrossSroTradingActionMessage` | `messages.application` |  | 30 |
| `FractionalAsOfTradeMessage` | `messages.application` |  | 59 |
| `FractionalTradeCancelErrorMessage` | `messages.application` |  | 117 |
| `FractionalTradeCorrectionMessage` | `messages.application` |  | 147 |
| `FractionalTradeReportMessageLongFormMessage` | `messages.application` |  | 52 |
| `FractionalTradeReportMessageShortFormMessage` | `messages.application` |  | 38 |
| `GeneralAdministrativeMessage` | `messages.application` |  | 2 |
| `IssueSymbolDirectoryMessage` | `messages.application` |  | 61 |
| `LimitUpLimitDownPriceBandMessage` | `messages.application` |  | 36 |
| `MarketCenterTradingActionMessage` | `messages.application` |  | 21 |
| `MarketWideCircuitBreakerDeclineLevelMessage` | `messages.application` |  | 24 |
| `MarketWideCircuitBreakerStatusMessage` | `messages.application` |  | 1 |
| `PriorDayAsOfTradeMessage` | `messages.application` |  | 55 |
| `RegShoShortSalePriceTestRestrictedIndicatorMessage` | `messages.application` |  | 12 |
| `TotalConsolidatedAndMarketCenterVolumeMessage` | `messages.application` |  | 10 |
| `TradeCancelErrorMessage` | `messages.application` |  | 113 |
| `TradeCorrectionMessage` | `messages.application` |  | 139 |
| `TradeReportMessageLongFormMessage` | `messages.application` |  | 48 |
| `TradeReportMessageShortFormMessage` | `messages.application` |  | 32 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nasdaq-utdf-output-utp-v3-0-hft:build
```

Run the round trip alone:

```
gradle :nasdaq-utdf-output-utp-v3-0-hft:roundTrip
```

