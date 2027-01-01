# National Association of Securities Dealers Automated Quotations (Nasdaq) Orders Ouch v5.0

Generated Java Flyweights parser for Nasdaq Orders Ouch v5.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-orders-ouch-v5-0` builds package `omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `SystemEventMessage` | `messages.application` | `'S'` | 9 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Account Query Message: 'Account Query Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Account Query Response Message: 'Account Query Response Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Aiq Canceled Message: 'Aiq Canceled Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Broken Trade Message: 'Broken Trade Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Order Message: 'Cancel Order Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Pending Message: 'Cancel Pending Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Reject Message: 'Cancel Reject Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Canceled Message: 'Canceled Message Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Disable Order Entry Request Message: 'Disable Order Entry Request Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Disable Order Entry Response Message: 'Disable Order Entry Response Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Enable Order Entry Request Message: 'Enable Order Entry Request Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Enable Order Entry Response Message: 'Enable Order Entry Response Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Enter Order Message: 'Enter Order Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Cancel Request Message: 'Mass Cancel Request Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Cancel Response Message: 'Mass Cancel Response Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Message: 'Modify Order Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Accepted Message: 'Order Accepted Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Executed Message: 'Order Executed Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Modified Message: 'Order Modified Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Priority Update Message: 'Order Priority Update Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Restated Message: 'Order Restated Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Rejected Order Message: 'Rejected Order Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Replace Order Message: 'Replace Order Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Replaced Message: 'Replaced Message Appendage' is not a field of fixed width and position, which is all Flyweights reads yet
- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-orders-ouch-v5-0:build
```

