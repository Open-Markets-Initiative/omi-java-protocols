# New York Stock Exchange Binary Gateway PillarStream v3.27

Generated Java Flyweights parser for Nyse Binary Gateway PillarStream v3.27.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nyse Amex Options](..).

## Usage

Gradle project `:flyweights-nyse-amexoptions-binarygateway-pillarstream-v3-27` builds package `omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ApplicationLayerRejectMessage` | `messages.application` |  | 41 |
| `BulkCancelRequestType223Message` | `messages.application` |  | 61 |
| `BulkCancelRequestType224Message` | `messages.application` |  | 62 |
| `BulkQuoteAcknowledgmentMessage` | `messages.application` |  | 41+ |
| `BulkQuoteAcknowledgmentType294Message` | `messages.application` |  | 41+ |
| `Close` | `messages.session` |  | 12 |
| `CloseResponse` | `messages.session` |  | 13 |
| `ComplexSeriesRequestAcknowledgementMessage` | `messages.application` |  | 24+ |
| `Heartbeat` | `messages.session` |  | 4 |
| `LoginMessage` | `messages.session` |  | 76 |
| `LoginResponse` | `messages.session` |  | 21 |
| `MinimumPriceVariantClassReferenceDataMessage` | `messages.application` |  | 46 |
| `MpidConfigurationMessage` | `messages.application` |  | 79 |
| `Open` | `messages.session` |  | 30 |
| `OpenResponse` | `messages.session` |  | 14 |
| `OptionsMarketMakerSymbolAppointmentReferenceDataMessage` | `messages.application` |  | 102 |
| `OrderCancelRequestMessage` | `messages.application` |  | 24 |
| `OrderModifyRequestMessage` | `messages.application` |  | 30 |
| `OrderPriorityUpdateAcknowledgmentMessage` | `messages.application` |  | 60 |
| `OrderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage` | `messages.application` |  | 108 |
| `RiskActionRequestMessage` | `messages.application` |  | 246 |
| `RiskControlAcknowledgementMessage` | `messages.application` |  | 310 |
| `RiskControlAlertMessage` | `messages.application` |  | 301 |
| `RiskLimitUpdateRequestMessage` | `messages.application` |  | 268 |
| `SeriesReferenceDataMessage` | `messages.application` |  | 63 |
| `SessionConfigurationAcknowledgementMessage` | `messages.application` |  | 94 |
| `SessionConfigurationRequestMessage` | `messages.application` |  | 70 |
| `StreamAvail` | `messages.session` |  | 21 |
| `TradeBustCorrectMessage` | `messages.application` |  | 81 |
| `UnderlyingSymbolReferenceDataMessage` | `messages.application` |  | 54 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Client Seq Msg: 'Client Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Message: 'Optional Order Add On' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet
- Minimum Price Variant Level Reference Data Message: 'Mpv Level Definition' is not a field of fixed width and position, which is all Flyweights reads yet
- New Bulk Quote Type 243 Message: 'Quote Request Group' is not a field of fixed width and position, which is all Flyweights reads yet
- New Bulk Quote Type 259 Message: 'Quote Request Group' is not a field of fixed width and position, which is all Flyweights reads yet
- New Complex Series Request Message: 'Complex Series Leg Group' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Cross Message: 'Bitfield Order Instructions' is a Bitfield field, which Flyweights does not read yet
- New Order Message: 'Bitfield Order Instructions' is a Bitfield field, which Flyweights does not read yet
- Order And Cancel Replace Acknowledgement Message: 'Bitfield Order Instructions' is a Bitfield field, which Flyweights does not read yet
- Server Seq Msg: 'Server Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nyse-amexoptions-binarygateway-pillarstream-v3-27:build
```

