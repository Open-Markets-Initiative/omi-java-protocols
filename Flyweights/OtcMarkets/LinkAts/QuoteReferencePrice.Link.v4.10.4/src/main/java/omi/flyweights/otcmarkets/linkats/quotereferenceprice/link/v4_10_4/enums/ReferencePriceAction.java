package omi.flyweights.otcmarkets.linkats.quotereferenceprice.link.v4_10_4.enums;

/**
 * Action applied to the reference price. See ReferencePriceAction definition.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReferencePriceAction {

    /**
     * Add reference price
     */
    ADD((short) 2),

    /**
     * Delete reference price
     */
    DELETE((short) 3),

    /**
     * Spin refresh
     */
    SPIN((short) 4);

    private static final ReferencePriceAction[] BY_WIRE = new ReferencePriceAction[256];

    static {
        for (ReferencePriceAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ReferencePriceAction(short wire) {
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
    public static ReferencePriceAction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
