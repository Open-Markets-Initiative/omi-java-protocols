# New York Stock Exchange Binary Gateway PillarStream v5.17

Generated Java Flyweights parser for Nyse Binary Gateway PillarStream v5.17.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nyse National Equities](..).

## Usage

Gradle project `:flyweights-nyse-nationalequities-binarygateway-pillarstream-v5-17` builds package `omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ApplicationLayerRejectMessage` | `messages.application` |  | 39 |
| `AuctionPriceDataMessage` | `messages.application` |  | 42 |
| `AuctionRequestMessage` | `messages.application` |  | 21 |
| `BulkCancelRequestMessage` | `messages.application` |  | 27 |
| `Close` | `messages.session` |  | 12 |
| `CloseResponse` | `messages.session` |  | 13 |
| `DmmSymbolReferenceDataMessage` | `messages.application` |  | 125 |
| `EquitiesSymbolReferenceDataMessage` | `messages.application` |  | 52 |
| `GtBeginMessage` | `messages.application` |  | 8 |
| `GtEndMessage` | `messages.application` |  | 8 |
| `Heartbeat` | `messages.session` |  | 4 |
| `LoginMessage` | `messages.session` |  | 76 |
| `LoginResponse` | `messages.session` |  | 21 |
| `ManualActionRequestMessage` | `messages.application` |  | 91 |
| `ManualActionResponseMessage` | `messages.application` |  | 65 |
| `MinimumPriceVariantClassReferenceDataMessage` | `messages.application` |  | 46 |
| `MmidConfigurationMessage` | `messages.application` |  | 138 |
| `MpidConfigurationMessage` | `messages.application` |  | 79 |
| `Open` | `messages.session` |  | 30 |
| `OpenResponse` | `messages.session` |  | 14 |
| `OrderCancelRequestMessage` | `messages.application` |  | 24 |
| `OrderModifyCancelRequestAcknowledgmentAndUroutMessage` | `messages.application` |  | 70 |
| `OrderModifyRequestMessage` | `messages.application` |  | 30 |
| `OrderPriorityUpdateAcknowledgmentMessage` | `messages.application` |  | 58 |
| `RiskActionRequestMessage` | `messages.application` |  | 246 |
| `RiskControlAcknowledgementMessage` | `messages.application` |  | 310 |
| `RiskControlAlertMessage` | `messages.application` |  | 301 |
| `RiskLimitUpdateRequestMessage` | `messages.application` |  | 268 |
| `SessionConfigurationAcknowledgementMessage` | `messages.application` |  | 94 |
| `SessionConfigurationRequestMessage` | `messages.application` |  | 70 |
| `StreamAvail` | `messages.session` |  | 21 |
| `SymbolSubscriptionAcknowledgementMessage` | `messages.application` |  | 29 |
| `SymbolSubscriptionRequestMessage` | `messages.application` |  | 20 |
| `TradeBustCorrectMessage` | `messages.application` |  | 78 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Client Seq Msg: 'Client Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Message: 'Optional Settlement Type Add On' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet
- Minimum Price Variant Level Reference Data Message: 'Mpv Level Definition' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Single And Cancel Replace Request Message: 'Optional Order Add On' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet
- Order And Cancel Replace Acknowledgement Message: 'Optional Order Add On' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet
- Server Seq Msg: 'Server Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nyse-nationalequities-binarygateway-pillarstream-v5-17:build
```

