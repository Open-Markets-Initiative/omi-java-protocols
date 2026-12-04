package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums;

/**
 * Bid transaction method
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum BidExecInstType {

    /**
     * Single Subject Winning The Bid
     */
    SINGLE_SUBJECT_WINNING_THE_BID(1),

    /**
     * Multiple Subjects Single Price Winning The Bid
     */
    MULTIPLE_SUBJECTS_SINGLE_PRICE_WINNING_THE_BID(2),

    /**
     * Multiple Subjects Multiple Price Winning The Bid
     */
    MULTIPLE_SUBJECTS_MULTIPLE_PRICE_WINNING_THE_BID(3);

    private static final BidExecInstType[] VALUES = values();

    private final int wire;

    BidExecInstType(int wire) {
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
    public static BidExecInstType get(int wire) {
        for (BidExecInstType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
