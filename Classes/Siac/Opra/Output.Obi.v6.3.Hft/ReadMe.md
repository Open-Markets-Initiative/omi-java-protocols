# The Securities Industry Automation Corporation Output Obi v6.3.Hft

Generated Java parser for Siac Output Obi v6.3.Hft.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Options Price Reporting Authority](..).

## Usage

Gradle project `:siac-opra-output-obi-v6-3-hft` builds package `omi.siac.opra.output.obi.v6_3_hft`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.siac.opra.output.obi.v6_3_hft.messages.application.AdministrativeMessage;

AdministrativeMessage message = new AdministrativeMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AdministrativeMessage` | `messages.application` |  | 11 |
| `ControlMessage` | `messages.application` |  | 9 |
| `EquityAndIndexEndOfDaySummaryMessage` | `messages.application` |  | 69 |
| `EquityAndIndexLastSaleMessage` | `messages.application` |  | 40 |
| `LongEquityAndIndexQuoteMessage` | `messages.application` |  | 40 |
| `OpenInterestMessage` | `messages.application` |  | 27 |
| `SeriesMappingMessage` | `messages.application` |  | 152 |
| `ShortEquityAndIndexQuoteMessage` | `messages.application` |  | 26 |
| `UnderlyingValueBidAndOfferMessage` | `messages.application` |  | 24 |
| `UnderlyingValueLastSaleMessage` | `messages.application` |  | 24 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :siac-opra-output-obi-v6-3-hft:build
```

Run the round trip alone:

```
gradle :siac-opra-output-obi-v6-3-hft:roundTrip
```

