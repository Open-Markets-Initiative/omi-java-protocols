package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * Defines the OrdType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrdType {

    /**
     * Market Order
     */
    MARKET((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final OrdType[] BY_WIRE = new OrdType[256];

    static {
        for (OrdType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrdType(short wire) {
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
    public static OrdType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
