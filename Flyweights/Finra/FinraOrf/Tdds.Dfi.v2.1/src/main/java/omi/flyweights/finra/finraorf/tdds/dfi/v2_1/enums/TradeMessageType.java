package omi.flyweights.finra.finraorf.tdds.dfi.v2_1.enums;

/**
 * Trade message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeMessageType {

    /**
     * Economized trade report
     */
    TRADE_REPORT_SHORT_FORM_MESSAGE('5'),

    /**
     * Complete trade report
     */
    TRADE_REPORT_LONG_FORM_MESSAGE('6'),

    /**
     * This message is used to notify TDDS customers if a trade report entered during the current business day, or up to the past three business days, has been canceled
     */
    TRADE_CANCEL_ERROR_MESSAGE('7'),

    /**
     * Used to notify TDDS customers if a trade report entered during the current business day, or up to the past three business days, has been modified
     */
    TRADE_CORRECTION_MESSAGE('8');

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
