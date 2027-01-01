package omi.flyweights.nasdaq.nsmequities.totalviewplus.glimpse.v1_0.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * The system event message type is used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Add Order - No MPID Attribution Message.
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * Add Order - No MPID Attribution Message.
     */
    ADD_ORDER_MPID_ATTRIBUTION_MESSAGE('F'),

    /**
     * Stock Directory Message
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * Stock Trading Action Message.
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * Reg SHO Short Sale Price Test Restricted Indicator
     */
    REG_SHO_RESTRICTION_MESSAGE('Y'),

    /**
     * Retail Interest message
     */
    RETAIL_INTEREST_MESSAGE('N'),

    /**
     * Reflects the end of the snapshot messaging related to a specific market center or session. This message does not increment the sequence number.
     */
    END_OF_MARKET_CENTER_SNAPSHOT_MESSAGE('M'),

    /**
     * End of Snapshot message
     */
    END_OF_SNAPSHOT_MESSAGE('G'),

    /**
     * Operational Halt
     */
    OPERATIONAL_HALT_MESSAGE('h');

    private static final SequencedMessageType[] BY_WIRE = new SequencedMessageType[256];

    static {
        for (SequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SequencedMessageType(char wire) {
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
    public static SequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
