package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums;

/**
 * Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Exectype {

    /**
     * For tick-by-tick orders
     */
    NEW_ORDER('0'),

    /**
     * For tick-by-tick orders
     */
    DELETE_ORDER('4'),

    /**
     * For tick-by-tick trades
     */
    TRADE('F');

    private static final Exectype[] BY_WIRE = new Exectype[256];

    static {
        for (Exectype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Exectype(char wire) {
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
    public static Exectype get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
