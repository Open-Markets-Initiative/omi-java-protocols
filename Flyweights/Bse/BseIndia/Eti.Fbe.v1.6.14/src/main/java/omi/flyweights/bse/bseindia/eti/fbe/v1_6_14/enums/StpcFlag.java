package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the StpcFlag values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StpcFlag {

    /**
     * Passive
     */
    PASSIVE((short) 0),

    /**
     * Active
     */
    ACTIVE((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final StpcFlag[] BY_WIRE = new StpcFlag[256];

    static {
        for (StpcFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    StpcFlag(short wire) {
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
    public static StpcFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
