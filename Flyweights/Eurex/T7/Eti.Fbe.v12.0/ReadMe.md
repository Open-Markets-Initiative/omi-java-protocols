# Eurex Exchange Enhanced Trading Interface Fbe v12.0

Generated Java Flyweights parser for Eurex Enhanced Trading Interface Fbe v12.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [T7](..).

## Usage

Gradle project `:flyweights-eurex-t7-eti-fbe-v12-0` builds package `omi.flyweights.eurex.t7.eti.fbe.v12_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `Heartbeat` | `messages.application` |  | 10 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Add Complex Instrument Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Add Complex Instrument Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Add Flexible Instrument Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Add Flexible Instrument Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Add Scaled Simple Instrument Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Add Scaled Simple Instrument Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Amend Basket Trade Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Approve Basket Trade Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Approve Reverse Tes Trade Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Approve Tes Trade Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Basket Approve Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Basket Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Basket Delete Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Basket Execution Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Basket Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Broadcast Error Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Clip Deletion Notification: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Clip Execution Notification: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Clip Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Cross Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Cross Request Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Order Broadcast: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Order Nr Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Order Quote Event Broadcast: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Order Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Order Response: 'Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Quote Broadcast: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Quote Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Quote Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete Basket Trade Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete Clip Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete Order Broadcast: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete Order Complex Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete Order Nr Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete Order Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete Order Response: 'Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete Order Single Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete Tes Trade Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Enter Basket Trade Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Enter Clip Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Enter Tes Trade Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Forced Logout Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Forced User Logout Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Heartbeat Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire Enrichment Rule Id List Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire Enrichment Rule Id List Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire Margin Based Risk Limit Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire Margin Based Risk Limit Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire Mm Parameter Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire Mm Parameter Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire Pre Trade Risk Limits Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire Session List Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire Session List Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire User Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire User Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Legal Notification Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logon Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logon Request Encrypted: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logon Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logout Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logout Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Order: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Order Ack: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Quote Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Quote Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Mm Parameter Definition Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Mm Parameter Definition Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Basket Trade Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Complex Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Complex Short Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Nr Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Response: 'Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Short Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Single Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Single Short Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Tes Trade Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Complex Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Complex Short Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Nr Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Response: 'Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Short Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Single Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Single Short Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- News Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Exec Notification: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Exec Report Broadcast: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Exec Response: 'Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Party Action Report: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Party Entitlements Update Report: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Ping Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Ping Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Pre Trade Risk Limit Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Pre Trade Risk Limits Definition Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Activation Notification: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Activation Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Activation Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Execution Report: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Reject: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Retransmit Me Message Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Retransmit Me Message Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Retransmit Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Retransmit Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Reverse Tes Trade Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Rfq Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Rfq Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Risk Notification Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Service Availability Broadcast: 'Nrbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Service Availability Market Broadcast: 'Nrbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Create Deal Notification: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Deal Notification: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Deal Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Enter Quote Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Hit Quote Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Inquire Smart Respondent Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Inquire Smart Respondent Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Negotiation Notification: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Negotiation Requester Notification: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Negotiation Status Notification: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Open Negotiation Notification: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Open Negotiation Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Open Negotiation Requester Notification: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Quote Notification: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Quote Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Quote Snapshot Notification: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Quote Snapshot Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Quoting Status Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Status Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Update Deal Status Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Srqs Update Negotiation Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Status Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Subscribe Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Subscribe Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Tes Approve Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Tes Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Tes Compression Run Status Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Tes Compression Run Status Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Tes Compression Run Status Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Tes Delete Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Tes Execution Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Tes Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Tes Reversal Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Tes Trade Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Tes Trading Session Status Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Tes Upload Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Throttle Update Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Tm Trading Session Status Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Trading Session Status Broadcast: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsubscribe Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsubscribe Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Update Remaining Risk Allowance Base Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Update Remaining Risk Allowance Base Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Upload Tes Trade Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- User Login Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- User Login Request Encrypted: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- User Login Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- User Logout Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- User Logout Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-eurex-t7-eti-fbe-v12-0:build
```

