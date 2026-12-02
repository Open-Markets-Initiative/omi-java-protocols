package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_9.enums;

/**
 * priceType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceTypeOptional {

    /**
     * Percentage.
     */
    PERCENTAGE((short) 1),

    /**
     * Per unit (i.e., per share or contract).
     */
    PU((short) 2),

    /**
     * Fixed amount (absolute value).
     */
    FIXED_AMOUNT((short) 3),

    /**
     * priceType
     */
    NO_VALUE((short) 0);

    private static final PriceTypeOptional[] BY_WIRE = new PriceTypeOptional[256];

    static {
        for (PriceTypeOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceTypeOptional(short wire) {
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
    public static PriceTypeOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
