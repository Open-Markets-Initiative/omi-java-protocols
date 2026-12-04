package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * This message is sent every second for which at least one NASDAQ GLIMPSE 3.2 / NASDAQ TotalView-ITCH 3.2 message is being generated.
     */
    SECONDS_MESSAGE('T'),

    /**
     * This message is sent every millisecond for which at least one NASDAQ GLIMPSE 3.2 / NASDAQ TotalView-ITCH 3.2 message is being generated.
     */
    MILLISECONDS_MESSAGE('M'),

    /**
     * NASDAQ GLIMPSE product is designed to support the same system event messages as the NASDAQ TotalView-ITCH feed. On GLIMPSE, NASDAQ will send out system event messages for those events that occurred up to the time of the GLIMPSE snapshot request.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Add Order - No MPID Attribution Message. This message will be generated for unattributed orders accepted by the NASDAQ system.
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * Add Order - MPID Attribution Message. This message will be generated for attributed orders and quotations accepted by the NASDAQ system.
     */
    ADD_ORDER_MPID_ATTRIBUTION_MESSAGE('F'),

    /**
     * At the start of each GLIMPSE transmission, NASDAQ will disseminate stock directory messages for all symbols in NASDAQ execution system for the current trading day. Please note that the Symbol Directory spin may include halted issues. Firms must process the Trading Action message for current trading state information.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * NASDAQ uses this administrative message to indicate the current trading status of a security to the trading community. In the GLIMPSE transmission, NASDAQ will send out a Stock Trading Action message for only those issues that were eligible for trading during the current trading session.
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * Reg SHO Short Sale Price Test Restricted Indicator. NASDAQ will process orders based on the most Reg SHO Restriction status value.
     */
    REG_SHO_RESTRICTION_MESSAGE('Y'),

    /**
     * Identifies a retail interest indication of the Bid, Ask or both the Bid and Ask for NASDAQ-listed securities.
     */
    RETAIL_PRICE_IMPROVEMENT_INDICATOR_MESSAGE('N'),

    /**
     * The Snapshot message reflects the NASDAQ TotalView-ITCH 3.2 sequence number at the time that the GLIMPSE 3.2 spin was requested.
     */
    END_OF_SNAPSHOT_MESSAGE('G');

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
