package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums;

/**
 * Reason the give up was rejected
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReasonCode {

    /**
     * Exercise
     */
    EXERCISE((short) 2),

    /**
     * Position Liquidation
     */
    POSITION_LIQUIDATION((short) 3),

    /**
     * Security
     */
    SECURITY((short) 5),

    /**
     * Broker
     */
    BROKER((short) 6),

    /**
     * Branch
     */
    BRANCH((short) 7),

    /**
     * User
     */
    USER((short) 8),

    /**
     * Participant
     */
    PARTICIPANT((short) 9),

    /**
     * Counter Party
     */
    COUNTER_PARTY((short) 10),

    /**
     * Order Number
     */
    ORDER_NUMBER((short) 11),

    /**
     * Market Status
     */
    MARKET_STATUS((short) 12),

    /**
     * Auction Number
     */
    AUCTION_NUMBER((short) 15),

    /**
     * Order Type
     */
    ORDER_TYPE((short) 16),

    /**
     * Price Freeze
     */
    PRICE_FREEZE((short) 17),

    /**
     * Quantity Freeze
     */
    QUANTITY_FREEZE((short) 18),

    /**
     * Contract
     */
    CONTRACT((short) 20),

    /**
     * Exercise Mode Mismatch
     */
    EXERCISE_MODE_MISMATCH((short) 30),

    /**
     * No Value
     */
    NO_VALUE((short) 0);

    private static final ReasonCode[] VALUES = values();

    private final short wire;

    ReasonCode(short wire) {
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
    public static ReasonCode get(short wire) {
        for (ReasonCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
