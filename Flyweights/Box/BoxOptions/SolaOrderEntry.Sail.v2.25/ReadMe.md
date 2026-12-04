# Box Options Market Sola Order Entry Sail v2.25

Generated Java Flyweights parser for Box Sola Order Entry Sail v2.25.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BOX Options Exchange](..).

## Usage

Gradle project `:flyweights-box-boxoptions-solaorderentry-sail-v2-25` builds package `omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BulkQuoteDataAcknowledgement` | `messages.application` |  | 18 |
| `CancellationOfAllQuotesNotices` | `messages.application` |  | 15 |
| `GlobalCancellation` | `messages.application` |  | 11 |
| `GlobalCancellationConfirmation` | `messages.application` |  | 11 |
| `GroupStateChange` | `messages.application` |  | 3 |
| `ImprovementOrderCancellation` | `messages.application` |  | 14 |
| `MarketMakerProtectionSubscription` | `messages.application` |  | 3 |
| `OrderCancellation` | `messages.application` |  | 14 |
| `StandardAcknowledgement` | `messages.application` |  | 10 |
| `TraderStatus` | `messages.application` |  | 10 |
| `UserDisconnection` | `messages.application` |  | 12 |
| `UserGlobalCancellation` | `messages.application` |  | 23 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Auction Entry: 'Quantity' is a TextInteger field, which Flyweights does not read yet
- Auction Or Improvement Cancellation Acknowledgement: 'Quantity' is a TextInteger field, which Flyweights does not read yet
- Bulk Quote: 'Number Of Quotes' is a TextInteger field, which Flyweights does not read yet
- Bulk Quote Acknowledgement: 'Number Of Quotes In Error' is a TextInteger field, which Flyweights does not read yet
- Bulk Quote Data: 'Calculation Time Interval' is a TextInteger field, which Flyweights does not read yet
- Complex Order Auction Acknowledgement: 'Quantity' is a TextInteger field, which Flyweights does not read yet
- Complex Order Auction Entry: 'Quantity' is a TextInteger field, which Flyweights does not read yet
- Connection Acknowledgement: 'Last User Sequence Id Received' is a TextInteger field, which Flyweights does not read yet
- Directed Order Acceptation: 'Additional Quantity' is a TextInteger field, which Flyweights does not read yet
- Directed Order Cancellation Notice: 'Quantity' is a TextInteger field, which Flyweights does not read yet
- Directed Order Notice: 'Quantity' is a TextInteger field, which Flyweights does not read yet
- Directed Routed Order Rejection And Quote: 'Rejection Code' is a TextInteger field, which Flyweights does not read yet
- Disconnection Acknowledgement: 'Last User Sequence Id Received' is a TextInteger field, which Flyweights does not read yet
- Disconnection Instruction: 'Number Of Instructions Present In The Message' is a TextInteger field, which Flyweights does not read yet
- Disconnection Instruction Acknowledgement: 'Last User Sequence Id Received' is a TextInteger field, which Flyweights does not read yet
- End Of Transmission: 'Last User Sequence Id Received' is a TextInteger field, which Flyweights does not read yet
- Error Notice: 'Error Code' is a TextInteger field, which Flyweights does not read yet
- Excluded Instrument Notice: 'Nb Of Instruments' is a TextInteger field, which Flyweights does not read yet
- Execution Cancellation Notice: 'Quantity Traded' is a TextInteger field, which Flyweights does not read yet
- Execution Notice: 'Quantity Traded' is a TextInteger field, which Flyweights does not read yet
- Heartbeat Question: 'First User Sequence ID' is a TextInteger field, which Flyweights does not read yet
- Heartbeat Response: 'First User Sequence ID' is a TextInteger field, which Flyweights does not read yet
- Improvement Order Acknowlegment: 'Quantity' is a TextInteger field, which Flyweights does not read yet
- Improvement Order Entry: 'Quantity' is a TextInteger field, which Flyweights does not read yet
- Leg Execution Cancellation Notice: 'Quantity Traded' is a TextInteger field, which Flyweights does not read yet
- Leg Execution Notice: 'Quantity Traded' is a TextInteger field, which Flyweights does not read yet
- New Complex Order Instrument: 'Number Of Legs' is a TextInteger field, which Flyweights does not read yet
- New Complex Order Instrument Acknowledgement: 'Number Of Legs' is a TextInteger field, which Flyweights does not read yet
- Order Acknowledgement: 'Quantity' is a TextInteger field, which Flyweights does not read yet
- Order Cancellation Acknowledgement: 'Quantity' is a TextInteger field, which Flyweights does not read yet
- Order Cancellation Notice By System: 'Quantity' is a TextInteger field, which Flyweights does not read yet
- Order Entry: 'Quantity' is a TextInteger field, which Flyweights does not read yet
- Order Modification: 'Quantity' is a TextInteger field, which Flyweights does not read yet
- Order Modification Acknowledgement: 'Quantity' is a TextInteger field, which Flyweights does not read yet
- Out Of Sequence: 'Received User Sequence Id' is a TextInteger field, which Flyweights does not read yet
- Quality Market Maker Notification: 'Auction ID Optional' is a TextInteger field, which Flyweights does not read yet
- Quote Notice: 'New Quantity' is a TextInteger field, which Flyweights does not read yet
- Request For Quote: 'Quantity 1' is a TextInteger field, which Flyweights does not read yet
- Technical Error Notice: 'Preceding User Sequence ID Received' is a TextInteger field, which Flyweights does not read yet
- User Connection: 'Time Hhmmss' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-box-boxoptions-solaorderentry-sail-v2-25:build
```

