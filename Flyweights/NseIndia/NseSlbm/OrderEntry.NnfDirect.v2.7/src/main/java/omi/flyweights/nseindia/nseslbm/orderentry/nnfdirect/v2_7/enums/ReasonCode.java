package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

/**
 * Reason code for an order request rejection or an order being frozen
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReasonCode {

    /**
     * Set to zero while sending the request to the host
     */
    NOT_SET((short) 0),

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
     * Counter party
     */
    COUNTER_PARTY((short) 10),

    /**
     * Order number
     */
    ORDER_NUMBER((short) 11),

    /**
     * Auction number
     */
    AUCTION_NUMBER((short) 15),

    /**
     * Price freeze
     */
    PRICE_FREEZE((short) 17),

    /**
     * Quantity freeze
     */
    QUANTITY_FREEZE((short) 18);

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
