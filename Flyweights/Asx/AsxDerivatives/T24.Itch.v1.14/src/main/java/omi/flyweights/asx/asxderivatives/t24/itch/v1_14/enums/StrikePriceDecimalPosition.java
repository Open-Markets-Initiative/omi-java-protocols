package omi.flyweights.asx.asxderivatives.t24.itch.v1_14.enums;

/**
 * Position of the decimal point in the price.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StrikePriceDecimalPosition {

    /**
     * Zero Decimals
     */
    ZERO_DECIMALS((short) 0),

    /**
     * One Decimals
     */
    ONE_DECIMALS((short) 1),

    /**
     * Two Decimals
     */
    TWO_DECIMALS((short) 2),

    /**
     * Three Decimals
     */
    THREE_DECIMALS((short) 3),

    /**
     * Four Decimals
     */
    FOUR_DECIMALS((short) 4),

    /**
     * Five Decimals
     */
    FIVE_DECIMALS((short) 5),

    /**
     * Six Decimals
     */
    SIX_DECIMALS((short) 6),

    /**
     * Seven Decimals
     */
    SEVEN_DECIMALS((short) 7);

    private static final StrikePriceDecimalPosition[] BY_WIRE = new StrikePriceDecimalPosition[256];

    static {
        for (StrikePriceDecimalPosition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    StrikePriceDecimalPosition(short wire) {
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
    public static StrikePriceDecimalPosition get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
