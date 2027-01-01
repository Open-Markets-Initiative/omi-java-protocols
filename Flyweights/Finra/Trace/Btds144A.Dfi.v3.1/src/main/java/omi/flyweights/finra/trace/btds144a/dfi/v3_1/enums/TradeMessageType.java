package omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums;

/**
 * Trade message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeMessageType {

    /**
     * Used to transmit corporate bond, church bond and equity-linked note trade transaction information
     */
    TRADE_REPORT_MESSAGE('M'),

    /**
     * Used to notify subscribers that a trade report entered during the current business day, or up to the past 19 business days, has been cancelled
     */
    TRADE_CANCEL_MESSAGE('N'),

    /**
     * Used to transmit trade correction data from a transaction that was entered either earlier in the day or within the past 19 business days
     */
    TRADE_CORRECTION_MESSAGE('O');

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
