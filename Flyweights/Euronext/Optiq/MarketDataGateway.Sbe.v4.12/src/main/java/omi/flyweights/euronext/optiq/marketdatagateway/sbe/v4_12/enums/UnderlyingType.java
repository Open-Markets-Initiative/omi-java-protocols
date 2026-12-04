package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_12.enums;

/**
 * underlyingType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnderlyingType {

    /**
     * Commodity
     */
    COMMODITY('C'),

    /**
     * Future
     */
    FUTURE('F'),

    /**
     * Index
     */
    INDEX('I'),

    /**
     * Stock
     */
    STOCK('S'),

    /**
     * Exchange_Rate
     */
    EXCHANGE_RATE('X');

    private static final UnderlyingType[] BY_WIRE = new UnderlyingType[256];

    static {
        for (UnderlyingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnderlyingType(char wire) {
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
    public static UnderlyingType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
