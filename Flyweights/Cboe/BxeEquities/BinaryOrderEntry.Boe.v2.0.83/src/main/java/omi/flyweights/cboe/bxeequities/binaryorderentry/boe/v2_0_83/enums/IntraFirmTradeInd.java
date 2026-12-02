package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums;

/**
 * Defines the IntraFirmTradeInd values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IntraFirmTradeInd {

    /**
     * Not an intra-group transaction (default)
     */
    NOT_AN_INTRAGROUP_TRANSACTION('N'),

    /**
     * Is an intra-group transaction
     */
    IS_AN_INTRAGROUP_TRANSACTION('Y');

    private static final IntraFirmTradeInd[] BY_WIRE = new IntraFirmTradeInd[256];

    static {
        for (IntraFirmTradeInd value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IntraFirmTradeInd(char wire) {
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
    public static IntraFirmTradeInd get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
