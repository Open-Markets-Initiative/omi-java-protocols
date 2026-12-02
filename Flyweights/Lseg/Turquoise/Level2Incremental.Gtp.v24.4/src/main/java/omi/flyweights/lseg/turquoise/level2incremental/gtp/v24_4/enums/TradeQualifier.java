package omi.flyweights.lseg.turquoise.level2incremental.gtp.v24_4.enums;

/**
 * Qualifier of the trade.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeQualifier {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * Trade At Last
     */
    TRADE_AT_LAST('T');

    private static final TradeQualifier[] BY_WIRE = new TradeQualifier[256];

    static {
        for (TradeQualifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeQualifier(char wire) {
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
    public static TradeQualifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
