package omi.flyweights.cme.globex.mdp3.sbe.v1_5.enums;

/**
 * Flag describing IOP and Open Price entries
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OpenCloseSettlFlag {

    /**
     * Flag describing IOP and Open Price entries
     */
    NO_VALUE((short) 255),

    /**
     * Daily Open Price
     */
    DAILY_OPEN_PRICE((short) 0),

    /**
     * Indicative Opening Price
     */
    INDICATIVE_OPENING_PRICE((short) 5);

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
