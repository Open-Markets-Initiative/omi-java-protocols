package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.enums;

/**
 * marginTradingFlag
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarginTradingFlag {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * marginTradingFlag
     */
    NO_VALUE((short) 255);

    private static final MarginTradingFlag[] BY_WIRE = new MarginTradingFlag[256];

    static {
        for (MarginTradingFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MarginTradingFlag(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MarginTradingFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
