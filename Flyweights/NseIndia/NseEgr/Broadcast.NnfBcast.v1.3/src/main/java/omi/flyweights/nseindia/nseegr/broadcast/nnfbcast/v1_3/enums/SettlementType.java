package omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.enums;

/**
 * Settlement type.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SettlementType {

    /**
     * T Plus Zero Settlement
     */
    T_PLUS_ZERO_SETTLEMENT((short) 0),

    /**
     * T Plus One Settlement
     */
    T_PLUS_ONE_SETTLEMENT((short) 1);

    private static final SettlementType[] VALUES = values();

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
        for (SettlementType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
