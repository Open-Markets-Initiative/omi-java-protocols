# National Association of Securities Dealers Automated Quotations (Nasdaq) Output Utp v3.0.Hft

Generated Java parser for Nasdaq Output Utp v3.0.Hft.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Nasdaq UTP Quote Data Feed](..).

## Usage

Gradle project `:nasdaq-uqdf-output-utp-v3-0-hft` builds package `omi.nasdaq.uqdf.output.utp.v3_0_hft`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nasdaq.uqdf.output.utp.v3_0_hft.messages.application.AuctionCollarMessage;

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
| `CrossSroTradingActionMessage` | `messages.application` |  | 30 |
| `FinraAdfMarketParticipantQuotationMessage` | `messages.application` |  | 48 |
| `GeneralAdministrativeMessage` | `messages.application` |  | 2 |
| `IssueSymbolDirectoryMessage` | `messages.application` |  | 61 |
| `LimitUpLimitDownPriceBandMessage` | `messages.application` |  | 36 |
| `MarketCenterTradingActionMessage` | `messages.application` |  | 21 |
| `MarketWideCircuitBreakerDeclineLevelMessage` | `messages.application` |  | 24 |
| `MarketWideCircuitBreakerStatusMessage` | `messages.application` |  | 1 |
| `RegShoShortSalePriceTestRestrictedIndicatorMessage` | `messages.application` |  | 12 |
| `SessionCloseRecapMessage` | `messages.application` |  | 48 |
| `UtpQuoteLongFormMessage` | `messages.application` |  | 50 |
| `UtpQuoteShortFormMessage` | `messages.application` |  | 19 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nasdaq-uqdf-output-utp-v3-0-hft:build
```

Run the round trip alone:

```
gradle :nasdaq-uqdf-output-utp-v3-0-hft:roundTrip
```

