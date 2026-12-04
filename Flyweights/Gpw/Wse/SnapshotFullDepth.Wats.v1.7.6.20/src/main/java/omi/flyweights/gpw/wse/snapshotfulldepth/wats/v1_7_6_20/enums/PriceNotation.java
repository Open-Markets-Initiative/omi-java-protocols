package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Indication as to whether the price is expressed in monetary value, in percentage or in yield
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceNotation {

    /**
     * Not applicable
     */
    NOT_APPLICABLE((short) 3),

    /**
     * Price expressed as absolute value
     */
    PRICE((short) 1),

    /**
     * Price expressed as percentage
     */
    PERCENTAGE((short) 2);

    private static final PriceNotation[] BY_WIRE = new PriceNotation[256];

    static {
        for (PriceNotation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceNotation(short wire) {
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
    public static PriceNotation get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
