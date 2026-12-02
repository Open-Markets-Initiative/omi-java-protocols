package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Indicates the settlement period
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SettlementType {

    /**
     * Cash
     */
    CASH((short) 1),

    /**
     * Future
     */
    FUTURE((short) 6),

    /**
     * Non Net
     */
    NON_NET((short) 11);

    private static final SettlementType[] BY_WIRE = new SettlementType[256];

    static {
        for (SettlementType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SettlementType(short wire) {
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
    public static SettlementType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
