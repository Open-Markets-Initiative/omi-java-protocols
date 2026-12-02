# National Association of Securities Dealers Automated Quotations (Nasdaq) Orders Ouch v5.0

Generated Java Flyweights parser for Nasdaq Orders Ouch v5.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-orders-ouch-v5-0` builds package `omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `SystemEventMessage` | `messages.application` | `'S'` | 9 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Account Query Message: 'Appendage Length' is not a field of fixed width and position, which is all Flyweights reads yet
- Account Query Response Message: 'Appendage Length' is not a field of fixed width and position, which is all Flyweights reads yet
- Aiq Canceled Message: 'Appendage Length' is not a field of fixed width and position, which is all Flyweights reads yet
- Broken Trade Message: 'Appendage Length' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Order Message: 'Appendage Length' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Pending Message: 'Appendage Length' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Reject Message: 'Appendage Length' is not a field of fixed width and position, which is all Flyweights reads yet
- Canceled Message: 'Appendage Length' is not a field of fixed width and position, which is all Flyweights reads yet
- Debug Packet: 'Debug Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Disable Order Entry Request Message: 'Disable Order Entry Request Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Disable Order Entry Response Message: 'Disable Order Entry Response Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Enable Order Entry Request Message: 'Enable Order Entry Request Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Enable Order Entry Response Message: 'Enable Order Entry Response Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Enter Order Message: 'Enter Order Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Accepted Packet: 'Accepted Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Request Packet: 'Requested Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Mass Cancel Request Message: 'Mass Cancel Request Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Cancel Response Message: 'Mass Cancel Response Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Message: 'Appendage Length' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Accepted Message: 'Order Accepted Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Executed Message: 'Order Executed Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Modified Message: 'Appendage Length' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Priority Update Message: 'Appendage Length' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Restated Message: 'Order Restated Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Rejected Order Message: 'Appendage Length' is not a field of fixed width and position, which is all Flyweights reads yet
- Replace Order Message: 'Replace Order Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Replaced Message: 'Replaced Message Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-orders-ouch-v5-0:build
```

