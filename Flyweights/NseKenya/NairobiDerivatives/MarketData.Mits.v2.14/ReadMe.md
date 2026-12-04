# Nairobi Securities Exchange Nairobi Derivatives Market Data Mits v2.14

Generated Java Flyweights parser for NseKenya Nairobi Derivatives Market Data Mits v2.14.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nairobi Securities Exchange Derivatives](..).

## Usage

Gradle project `:flyweights-nsekenya-nairobiderivatives-marketdata-mits-v2-14` builds package `omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessMessageRejectMessage` | `messages.application` | `'\u0084'` | 257 |
| `ExchangeAnnouncementsMessage` | `messages.application` | `'}'` | 263 |
| `NotificationOfFailureMessage` | `messages.application` | `'\u007F'` | 12 |
| `ReRequestMessage` | `messages.application` | `'\u0003'` | 12 |
| `RequestDataRetrievalMessage` | `messages.application` | `'$'` | 24 |
| `SubscribingToIndicesServiceMessage` | `messages.application` | `'b'` | 1 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Completed Trade Message: 'Identifier Prefix B 4' is a Struct field, which Flyweights does not read yet
- Daily Trend Reply Message: its layout is not one the Classes target can lay out either
- Data Update Message: its layout is not one the Classes target can lay out either
- Display Update Message: its layout is not one the Classes target can lay out either
- Download Data Response Message: its layout is not one the Classes target can lay out either
- Future Contract Subscription Message: 'Contracts Requested For Display' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Indices Message: 'Opening Price' is a Float field, which Flyweights does not read yet
- Log In Message: 'Encrypted Password' is a Struct field, which Flyweights does not read yet
- Option Contract Subscription Message: 'Strike' is a Float field, which Flyweights does not read yet
- Option Statistics Request Message: 'Strike' is a Float field, which Flyweights does not read yet
- Price Update Message: its layout is not one the Classes target can lay out either
- Request Daily Trend Message: 'Strike' is a Float field, which Flyweights does not read yet
- Session Key Challenge Message: 'Challenge' is a Struct field, which Flyweights does not read yet
- Successful Log In Response Message: 'Pair Member Codes With Unique Number' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Unsubscribe Contract Message: 'Contracts To Unsubscribe' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nsekenya-nairobiderivatives-marketdata-mits-v2-14:build
```

