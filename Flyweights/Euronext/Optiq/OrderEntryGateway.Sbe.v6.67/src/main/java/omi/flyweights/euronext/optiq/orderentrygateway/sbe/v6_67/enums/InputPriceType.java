package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_67.enums;

/**
 * inputPriceType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InputPriceType {

    /**
     * Valuation_Price
     */
    VALUATION_PRICE((short) 1),

    /**
     * Alternative_Indicative_Price_AIP
     */
    ALTERNATIVE_INDICATIVE_PRICE_AIP((short) 2);

    private static final InputPriceType[] BY_WIRE = new InputPriceType[256];

    static {
        for (InputPriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    InputPriceType(short wire) {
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
    public static InputPriceType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
