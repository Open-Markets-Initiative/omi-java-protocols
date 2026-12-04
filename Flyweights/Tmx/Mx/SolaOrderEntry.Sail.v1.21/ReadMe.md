# TMX Group Sola Order Entry Sail v1.21

Generated Java Flyweights parser for Tmx Sola Order Entry Sail v1.21.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Montreal Exchange](..).

## Usage

Gradle project `:flyweights-tmx-mx-solaorderentry-sail-v1-21` builds package `omi.flyweights.tmx.mx.solaorderentry.sail.v1_21`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `UserDisconnection` | `messages.application` |  | 12 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Bulk Command Acknowledgement: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Acknowledgement: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Data: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Data Acknowledgement: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Participant Bqp Protection Subscription: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Price 10 Quantity 2: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Price 10 Quantity 4: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Price 10 Quantity 6: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Price 4 Quantity 2: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Price 4 Quantity 4: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Price 4 Quantity 6: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Price 4 Quantity 8: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Price 6 Quantity 2: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Price 6 Quantity 4: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Price 6 Quantity 6: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Price 6 Quantity 8: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Price 8 Quantity 2: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Price 8 Quantity 4: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Price 8 Quantity 6: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Bulk Quote Price 8 Quantity 8: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Cancellation Of All Quotes Notice: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Connection Acknowledgement: 'Last User Sequence Id Received' is a TextInteger field, which Flyweights does not read yet
- Cross Entry: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Disconnection Acknowledgement: 'Last User Sequence Id Received' is a TextInteger field, which Flyweights does not read yet
- Disconnection Instruction: 'Number Of Instructions Present In The Message' is a TextInteger field, which Flyweights does not read yet
- Disconnection Instruction Acknowledgement: 'Last User Sequence Id Received' is a TextInteger field, which Flyweights does not read yet
- End Of Transmission: 'Last User Sequence Id Received If No Business Message Has Been Received On This Connection This Field Is Equal To Zeroes' is a TextInteger field, which Flyweights does not read yet
- Error Notice: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Excluded Instrument Notice: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Execution Cancellation Notice: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Execution Notice: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Firm Risk Config: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Global Cancellation: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Global Cancellation Confirmation: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Group State Change: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Heartbeat Question: 'User Sequence Id First User Sequence Id For Nextcurrent Heartbeat Period' is a TextInteger field, which Flyweights does not read yet
- Heartbeat Response: 'User Sequence Id First User Sequence Id For Nextcurrent Heartbeat Period' is a TextInteger field, which Flyweights does not read yet
- Instrument State Change: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Leg Execution Cancellation Notice: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Leg Execution Notice: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- New Strategy Instrument: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- New Strategy Instrument Acknowledgement: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Order Acknowledgement: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Order Cancellation: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Order Cancellation Acknowledgement: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Order Cancellation Notice By Mod Or System: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Order Entry: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Order Modification: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Order Modification Acknowledgement: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Order Reply: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Order Request: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Out Of Sequence: 'Received User Sequence Id' is a TextInteger field, which Flyweights does not read yet
- Overstepped Order Or Quote Notice: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Request For Quote: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Request For Quote With Side Acknowledgement: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Risk Limits Usage: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Sail Request For Quote With Side: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Set Global Risk Limits: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Set Group Risk Limits: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Standard Acknowledgement: 'Trading Engine Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- Technical Error Notice: 'Preceding User Sequence Id Received Zeroes If None' is a TextInteger field, which Flyweights does not read yet
- User Connection: 'User Message Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet
- User Global Cancellation: 'User Timestamp Local Hhmmss' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tmx-mx-solaorderentry-sail-v1-21:build
```

