package omi.flyweights.bse.bseindia.eobi.fbe.v1_4.enums;

/**
 * Indicates that an implied market to be created for either the legs of a multi-leg instrument or for the multi-leg instrument based on the existence of the legs.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ImpliedMarketIndicator {

    /**
     * Not Implied
     */
    NOT_IMPLIED((short) 0),

    /**
     * Implied In Out
     */
    IMPLIED_IN_OUT((short) 3);

    private static final ImpliedMarketIndicator[] BY_WIRE = new ImpliedMarketIndicator[256];

    static {
        for (ImpliedMarketIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ImpliedMarketIndicator(short wire) {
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
    public static ImpliedMarketIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
