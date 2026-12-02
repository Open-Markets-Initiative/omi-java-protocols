# Texas Stock Exchange Session Enabled Entry Daemon Rake v1.0

Generated Java Flyweights parser for Txse Session Enabled Entry Daemon Rake v1.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Txse Equities](..).

## Usage

Gradle project `:flyweights-txse-txseequities-seed-rake-v1-0` builds package `omi.flyweights.txse.txseequities.seed.rake.v1_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrderMessage` | `messages.application` | `'C'` | 8 |
| `CancelRejectedMessage` | `messages.application` | `'W'` | 17 |
| `MassCancelResultMessage` | `messages.application` | `'Q'` | 28 |
| `OrderCanceledMessage` | `messages.application` | `'X'` | 25 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Define Symbol Message: 'Listing Market' is not a field of fixed width and position, which is all Flyweights reads yet
- Limit Order Accepted Message: 'Limit Order Accepted Self Match Scope' is not a field of fixed width and position, which is all Flyweights reads yet
- Limit Order Message: 'Limit Order Self Match Scope' is not a field of fixed width and position, which is all Flyweights reads yet
- Limit Order Rejected Message: 'Limit Order Rejected Self Match Scope' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Order Accepted Message: 'Market Order Accepted Self Match Scope' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Order Message: 'Market Order Self Match Scope' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Order Rejected Message: 'Market Order Rejected Self Match Scope' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Cancel Accepted Message: 'Mass Cancel Accepted Mpid' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Cancel Message: 'Mass Cancel Mpid' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Cancel Rejected Message: 'Mass Cancel Rejected Mpid' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Message: 'Modify Order Order Qty' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Rejected Message: 'Modify Rejected Order Qty' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Executed Message: 'Liquidity Indicator' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Modified Message: 'Order Modified Order Qty' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Replaced Message: 'Order Replaced Price' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Restated Message: 'Order Restated Rank Price' is not a field of fixed width and position, which is all Flyweights reads yet
- Replace Order Message: 'Replace Order Price' is not a field of fixed width and position, which is all Flyweights reads yet
- Replace Rejected Message: 'Replace Rejected Price' is not a field of fixed width and position, which is all Flyweights reads yet
- Self Match Prevented Message: 'Liquidity Indicator' is not a field of fixed width and position, which is all Flyweights reads yet
- Symbol Status Message: 'Symbol Status Operational Halt Reason' is not a field of fixed width and position, which is all Flyweights reads yet
- Trading Session Status Message: 'Trading Session Status Operational Halt Reason' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-txse-txseequities-seed-rake-v1-0:build
```

