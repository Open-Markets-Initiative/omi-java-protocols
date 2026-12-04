package omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.enums;

/**
 * Trade Cancel Flag.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeCancelFlag {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1);

    private static final TradeCancelFlag[] BY_WIRE = new TradeCancelFlag[256];

    static {
        for (TradeCancelFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeCancelFlag(short wire) {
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
    public static TradeCancelFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
