package omi.flyweights.cme.globex.derived.sbe.v12_0.enums;

/**
 * Previous day elements, Global or Regional, will contain the value 4 - entry from previous business date
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OpenCloseSettlFlag {

    /**
     * Current day entry
     */
    CURRENT_DAY((short) 0),

    /**
     * Element entry from previous business day
     */
    PREVIOUS_DAY((short) 4);

    private static final OpenCloseSettlFlag[] BY_WIRE = new OpenCloseSettlFlag[256];

    static {
        for (OpenCloseSettlFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OpenCloseSettlFlag(short wire) {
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
    public static OpenCloseSettlFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
