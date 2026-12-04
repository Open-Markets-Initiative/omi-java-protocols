package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * Defines the RelatedPriceType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RelatedPriceType {

    /**
     * Basis
     */
    BASIS((short) 1),

    /**
     * Custom Underlying Price
     */
    CUSTOM_UNDERLYING_PRICE((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final RelatedPriceType[] BY_WIRE = new RelatedPriceType[256];

    static {
        for (RelatedPriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RelatedPriceType(short wire) {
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
    public static RelatedPriceType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
