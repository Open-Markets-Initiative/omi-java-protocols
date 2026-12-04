package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * If UnderlyingOrSeries is set to CancelAllOnSeries then OptionsSecurityID must be provided to denote the specific option series (root, put/call, expiration, and strike price) to cancel orders on. This option must be a series of the provided underlying symbol. If UnderlyingOrSeries is set to CancelAllOnUnderlying then all orders on that underlying that match the rest of the filter will be canceled.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UnderlyingOrSeriesOptional {

    /**
     * CancelAllOnUnderlying
     */
    CANCEL_ALL_ON_UNDERLYING((short) 0),

    /**
     * CancelAllOnSeries
     */
    CANCEL_ALL_ON_SERIES((short) 1),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255),

    /**
     * UnderlyingOrSeries
     */
    NO_VALUE((short) 255);

    private static final UnderlyingOrSeriesOptional[] BY_WIRE = new UnderlyingOrSeriesOptional[256];

    static {
        for (UnderlyingOrSeriesOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    UnderlyingOrSeriesOptional(short wire) {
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
    public static UnderlyingOrSeriesOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
