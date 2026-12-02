package omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.enums;

/**
 * Number of decimals in strike price is set
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum NumberOfDecimalsInStrikePrice {

    /**
     * Zero Decimals
     */
    ZERO_DECIMALS(0),

    /**
     * One Decimals
     */
    ONE_DECIMALS(1),

    /**
     * Two Decimals
     */
    TWO_DECIMALS(2),

    /**
     * Three Decimals
     */
    THREE_DECIMALS(3),

    /**
     * Four Decimals
     */
    FOUR_DECIMALS(4),

    /**
     * Five Decimals
     */
    FIVE_DECIMALS(5),

    /**
     * Six Decimals
     */
    SIX_DECIMALS(6),

    /**
     * Seven Decimals
     */
    SEVEN_DECIMALS(7),

    /**
     * Eight Decimals
     */
    EIGHT_DECIMALS(8),

    /**
     * Nine Decimals
     */
    NINE_DECIMALS(9);

    private static final NumberOfDecimalsInStrikePrice[] VALUES = values();

    private final int wire;

    NumberOfDecimalsInStrikePrice(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static NumberOfDecimalsInStrikePrice get(int wire) {
        for (NumberOfDecimalsInStrikePrice value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
