package omi.flyweights.finra.trace.spds.dfi.v3_1.enums;

/**
 * Trade message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeMessageType {

    /**
     * Used to transmit trade transaction information for Tba, Abs and certain Cmo transactions
     */
    TRADE_REPORT_MESSAGE('M'),

    /**
     * Used to transmit trade transaction information for Mbs transactions
     */
    MBS_TRADE_REPORT_MESSAGE('P'),

    /**
     * Notifies subscribers that a trade report entered during the past 20 business days has been cancelled
     */
    TRADE_CANCEL_MESSAGE('N'),

    /**
     * Notifies subscribers that a trade report for an Mbs entered during the past 20 business days has been cancelled
     */
    MBS_TRADE_CANCEL_MESSAGE('Q'),

    /**
     * Notifies subscribers that a trade report entered during the past 20 business days has been corrected
     */
    TRADE_CORRECTION_MESSAGE('O'),

    /**
     * Notifies subscribers that a trade report for an Mbs entered during the past 20 business days has been corrected
     */
    MBS_TRADE_CORRECTION_MESSAGE('R');

    private static final TradeMessageType[] BY_WIRE = new TradeMessageType[256];

    static {
        for (TradeMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeMessageType(char wire) {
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
    public static TradeMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
