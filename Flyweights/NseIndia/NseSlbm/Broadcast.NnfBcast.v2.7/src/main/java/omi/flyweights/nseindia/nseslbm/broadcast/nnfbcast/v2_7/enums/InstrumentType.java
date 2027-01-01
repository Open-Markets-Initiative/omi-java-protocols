package omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

/**
 * Instrument type of the security
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentType {

    /**
     * Equities
     */
    EQUITIES((short) 0),

    /**
     * Preference shares
     */
    PREFERENCE_SHARES((short) 1),

    /**
     * Debentures
     */
    DEBENTURES((short) 2),

    /**
     * Warrants
     */
    WARRANTS((short) 3),

    /**
     * Miscellaneous
     */
    MISCELLANEOUS((short) 4);

    private static final InstrumentType[] VALUES = values();

    private final short wire;

    InstrumentType(short wire) {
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
    public static InstrumentType get(short wire) {
        for (InstrumentType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
