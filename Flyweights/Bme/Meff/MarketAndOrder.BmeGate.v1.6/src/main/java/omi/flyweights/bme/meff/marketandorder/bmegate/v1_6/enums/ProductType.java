package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums;

/**
 * Derivative type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ProductType {

    /**
     * Strategy
     */
    STRATEGY('E'),

    /**
     * Future
     */
    FUTURE('F'),

    /**
     * Option
     */
    OPTION('O'),

    /**
     * Roll-over
     */
    ROLL_OVER('R'),

    /**
     * ? Not specified
     */
    NOT_SPECIFIED('?');

    private static final ProductType[] BY_WIRE = new ProductType[256];

    static {
        for (ProductType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ProductType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ProductType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
