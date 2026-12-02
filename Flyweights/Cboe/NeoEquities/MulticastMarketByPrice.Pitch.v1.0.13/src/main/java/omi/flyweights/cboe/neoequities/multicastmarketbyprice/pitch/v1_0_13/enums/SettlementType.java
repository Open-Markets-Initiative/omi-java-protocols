package omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.enums;

/**
 * Settlement terms of the order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SettlementType {

    /**
     * No Special Settlement Terms Specified
     */
    NO_SPECIAL_SETTLEMENT_TERMS_SPECIFIED((short) 0),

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
