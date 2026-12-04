package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * The field contains the direction of the percentage change in the instrument closing price from the current session in relation to the reference price
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarkerPriceChange {

    /**
     * Increase
     */
    INCREASE((short) 1),

    /**
     * Decrease
     */
    DECREASE((short) 2),

    /**
     * No change
     */
    NO_CHANGE((short) 3),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 4);

    private static final MarkerPriceChange[] BY_WIRE = new MarkerPriceChange[256];

    static {
        for (MarkerPriceChange value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MarkerPriceChange(short wire) {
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
    public static MarkerPriceChange get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
