package omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.enums;

/**
 * Decimals to apply to the CB Limit Up % and CB Limit Down % values.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum CbLimitDecimals {

    /**
     * Zero Decimals
     */
    ZERO_DECIMALS(0x0L),

    /**
     * One Decimals
     */
    ONE_DECIMALS(0x1L),

    /**
     * Two Decimals
     */
    TWO_DECIMALS(0x2L),

    /**
     * Three Decimals
     */
    THREE_DECIMALS(0x3L),

    /**
     * Four Decimals
     */
    FOUR_DECIMALS(0x4L),

    /**
     * Five Decimals
     */
    FIVE_DECIMALS(0x5L),

    /**
     * Six Decimals
     */
    SIX_DECIMALS(0x6L),

    /**
     * Seven Decimals
     */
    SEVEN_DECIMALS(0x7L),

    /**
     * Eight Decimals
     */
    EIGHT_DECIMALS(0x8L),

    /**
     * Nine Decimals
     */
    NINE_DECIMALS(0x9L);

    private static final CbLimitDecimals[] VALUES = values();

    private final long wire;

    CbLimitDecimals(long wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static CbLimitDecimals get(long wire) {
        for (CbLimitDecimals value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
