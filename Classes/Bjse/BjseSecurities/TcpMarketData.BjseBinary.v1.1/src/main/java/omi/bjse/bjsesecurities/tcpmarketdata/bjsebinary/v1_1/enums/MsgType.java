package omi.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Type of a message
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * The first message the Vendor Supplied System sends to the market quotation gateway, which confirms a successful logon with a Logon of its own, so both sides transmit this message type.
     */
    LOGON_MESSAGE(0x1L, "The first message the Vendor Supplied System sends to the market quotation gateway, which confirms a successful logon with a Logon of its own, so both sides transmit this message type."),

    /**
     * Sent by the gateway to refuse a logon request it does not accept; the Vendor Supplied System may also send it to end the connection, so both sides transmit this message type.
     */
    LOGOUT_MESSAGE(0x2L, "Sent by the gateway to refuse a logon request it does not accept; the Vendor Supplied System may also send it to end the connection, so both sides transmit this message type."),

    /**
     * Sent by either side when it is idle so that the other can check the Tcp connection, so both sides transmit this message type. BodyLength is 0 and the message carries no body.
     */
    HEARTBEAT_MESSAGE(0x3L, "Sent by either side when it is idle so that the other can check the Tcp connection, so both sides transmit this message type. BodyLength is 0 and the message carries no body."),

    /**
     * Sent on a market data channel every 3 seconds, carrying the sequence number of the last tick message on the channel.
     */
    CHANNEL_HEARTBEAT_MESSAGE(0x497C8L, "Sent on a market data channel every 3 seconds, carrying the sequence number of the last tick message on the channel."),

    /**
     * Sent by the Vendor Supplied System to request tick data or announcements again; the gateway returns the data and then the same message type to mark the retransmission complete or report why it failed, so both sides transmit this message type.
     */
    RETRANSMISSION_MESSAGE(0x49BB0L, "Sent by the Vendor Supplied System to request tick data or announcements again; the gateway returns the data and then the same message type to mark the retransmission complete or report why it failed, so both sides transmit this message type."),

    /**
     * Sent by each snapshot channel every 15 seconds.
     */
    SNAPSHOT_CHANNEL_STATISTICS_MESSAGE(0x49F98L, "Sent by each snapshot channel every 15 seconds."),

    /**
     * Rejects an application message that satisfies the session layer rules but not the business layer rules, mainly an invalid retransmission request.
     */
    BUSINESS_REJECT_MESSAGE(0x8L, "Rejects an application message that satisfies the session layer rules but not the business layer rules, mainly an invalid retransmission request."),

    /**
     * Real time status of a security, published every 10 minutes; the switch types are not yet enabled.
     */
    SECURITY_REAL_TIME_STATUS_MESSAGE(0x4A380L, "Real time status of a security, published every 10 minutes; the switch types are not yet enabled."),

    /**
     * Carries an announcement file; an empty NewsID marks the announcement summary, a text list of NewsNo, NewsID, Headline, RawDataLength, OrigTime and NewsType for every announcement issued. Under the multicast distribution protocol with announcement landing enabled, each announcement is sent as a summary that carries no content and has RawDataLength fixed to 0, its content being stored as a file.
     */
    ANNOUNCEMENT_MESSAGE(0x4A768L, "Carries an announcement file; an empty NewsID marks the announcement summary, a text list of NewsNo, NewsID, Headline, RawDataLength, OrigTime and NewsType for every announcement issued. Under the multicast distribution protocol with announcement landing enabled, each announcement is sent as a summary that carries no content and has RawDataLength fixed to 0, its content being stored as a file."),

    /**
     * Snapshot of spot bond trading, market data category 010, published every 3 seconds.
     */
    BOND_SPOT_TRADING_SNAPSHOT_MESSAGE(0x4AB51L, "Snapshot of spot bond trading, market data category 010, published every 3 seconds."),

    /**
     * Snapshot of centralized auction trading of stocks, convertible bonds and other cash products, market data category 020, published every 3 seconds; not yet enabled.
     */
    AUCTION_TRADING_SNAPSHOT_MESSAGE(0x4AB52L, "Snapshot of centralized auction trading of stocks, convertible bonds and other cash products, market data category 020, published every 3 seconds; not yet enabled."),

    /**
     * Snapshot of Beijing Stock Exchange indices and volume statistics, market data category 030, published every 3 seconds; not yet enabled.
     */
    INDEX_SNAPSHOT_MESSAGE(0x4AB53L, "Snapshot of Beijing Stock Exchange indices and volume statistics, market data category 030, published every 3 seconds; not yet enabled."),

    /**
     * Order tick of large lot matching in spot bond trading, market data category 011, published in real time.
     */
    BOND_SPOT_MATCHING_LARGE_ORDER_TICK_MESSAGE(0x4AF43L, "Order tick of large lot matching in spot bond trading, market data category 011, published in real time."),

    /**
     * Order tick of agreement trading on the trading support platform, market data category 021, published in real time; not yet enabled.
     */
    AGREEMENT_TRADING_ORDER_TICK_MESSAGE(0x4AF4DL, "Order tick of agreement trading on the trading support platform, market data category 021, published in real time; not yet enabled."),

    /**
     * Order tick of refinancing securities lending, market data category 023, published in real time; not yet enabled.
     */
    SECURITIES_LENDING_ORDER_TICK_MESSAGE(0x4AF4FL, "Order tick of refinancing securities lending, market data category 023, published in real time; not yet enabled."),

    /**
     * Trade tick of large lot matching in spot bond trading, market data category 011, published in real time.
     */
    BOND_SPOT_MATCHING_LARGE_TRADE_TICK_MESSAGE(0x4B32BL, "Trade tick of large lot matching in spot bond trading, market data category 011, published in real time."),

    /**
     * Trade tick of negotiated trading in spot bond trading, market data category 012, published in real time.
     */
    BOND_SPOT_NEGOTIATED_TRADE_TICK_MESSAGE(0x4B32CL, "Trade tick of negotiated trading in spot bond trading, market data category 012, published in real time."),

    /**
     * Trade tick of refinancing securities lending, market data category 023, published in real time; it has no extension fields and is not yet enabled.
     */
    SECURITIES_LENDING_TRADE_TICK_MESSAGE(0x4B337L, "Trade tick of refinancing securities lending, market data category 023, published in real time; it has no extension fields and is not yet enabled.");

    private final long wire;

    private final String description;

    MsgType(long wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<MsgType> fromWire(long wire) {
        if (wire == 1L) {
            return Optional.of(LOGON_MESSAGE);
        }
        if (wire == 2L) {
            return Optional.of(LOGOUT_MESSAGE);
        }
        if (wire == 3L) {
            return Optional.of(HEARTBEAT_MESSAGE);
        }
        if (wire == 301000L) {
            return Optional.of(CHANNEL_HEARTBEAT_MESSAGE);
        }
        if (wire == 302000L) {
            return Optional.of(RETRANSMISSION_MESSAGE);
        }
        if (wire == 303000L) {
            return Optional.of(SNAPSHOT_CHANNEL_STATISTICS_MESSAGE);
        }
        if (wire == 8L) {
            return Optional.of(BUSINESS_REJECT_MESSAGE);
        }
        if (wire == 304000L) {
            return Optional.of(SECURITY_REAL_TIME_STATUS_MESSAGE);
        }
        if (wire == 305000L) {
            return Optional.of(ANNOUNCEMENT_MESSAGE);
        }
        if (wire == 306001L) {
            return Optional.of(BOND_SPOT_TRADING_SNAPSHOT_MESSAGE);
        }
        if (wire == 306002L) {
            return Optional.of(AUCTION_TRADING_SNAPSHOT_MESSAGE);
        }
        if (wire == 306003L) {
            return Optional.of(INDEX_SNAPSHOT_MESSAGE);
        }
        if (wire == 307011L) {
            return Optional.of(BOND_SPOT_MATCHING_LARGE_ORDER_TICK_MESSAGE);
        }
        if (wire == 307021L) {
            return Optional.of(AGREEMENT_TRADING_ORDER_TICK_MESSAGE);
        }
        if (wire == 307023L) {
            return Optional.of(SECURITIES_LENDING_ORDER_TICK_MESSAGE);
        }
        if (wire == 308011L) {
            return Optional.of(BOND_SPOT_MATCHING_LARGE_TRADE_TICK_MESSAGE);
        }
        if (wire == 308012L) {
            return Optional.of(BOND_SPOT_NEGOTIATED_TRADE_TICK_MESSAGE);
        }
        if (wire == 308023L) {
            return Optional.of(SECURITIES_LENDING_TRADE_TICK_MESSAGE);
        }
        return Optional.empty();
    }
}
