package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_28.enums;

/**
 * Decimal scale applied to USD-based limits
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceScale {

    /**
     * Value interpreted as integer
     */
    NO_DECIMALS((short) 0),

    /**
     * Value interpreted with two decimal places
     */
    TWO_DECIMALS((short) 2);

    private static final PriceScale[] BY_WIRE = new PriceScale[256];

    static {
        for (PriceScale value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceScale(short wire) {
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
    public static PriceScale get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
