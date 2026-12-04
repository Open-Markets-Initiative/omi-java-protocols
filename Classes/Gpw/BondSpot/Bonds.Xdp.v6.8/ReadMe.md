# Giełda Papierów Wartościowych w Warszawie BondSpot Bonds Xdp v6.8

Generated Java parser for Gpw BondSpot Bonds Xdp v6.8.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [BondSpot](..).

## Usage

Gradle project `:gpw-bondspot-bonds-xdp-v6-8` builds package `omi.gpw.bondspot.bonds.xdp.v6_8`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.gpw.bondspot.bonds.xdp.v6_8.messages.application.AccruedInterestMessage;

AccruedInterestMessage message = new AccruedInterestMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AccruedInterestMessage` | `messages.application` |  | 272 |
| `InterestForSettlementDayMessage` | `messages.application` |  | 40 |
| `YieldToMaturityMessage` | `messages.application` |  | 44 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :gpw-bondspot-bonds-xdp-v6-8:build
```

Run the round trip alone:

```
gradle :gpw-bondspot-bonds-xdp-v6-8:roundTrip
```

