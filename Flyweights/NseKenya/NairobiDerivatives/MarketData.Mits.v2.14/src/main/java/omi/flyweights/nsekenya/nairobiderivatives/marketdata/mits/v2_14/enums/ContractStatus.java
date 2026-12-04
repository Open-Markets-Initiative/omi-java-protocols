package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

/**
 * Please see table below for descriptions.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ContractStatus {

    /**
     * Bid Or Offer Activity With No Change To Best Bid Or Offer
     */
    BID_OR_OFFER_ACTIVITY_WITH_NO_CHANGE_TO_BEST_BID_OR_OFFER((short) 0),

    /**
     * Bid Activity Which Has Changed The Best Bid On This Contract
     */
    BID_ACTIVITY_WHICH_HAS_CHANGED_THE_BEST_BID_ON_THIS_CONTRACT((short) 1),

    /**
     * Offer Activity Which Has Changed The Best Offer On This Contract
     */
    OFFER_ACTIVITY_WHICH_HAS_CHANGED_THE_BEST_OFFER_ON_THIS_CONTRACT((short) 2),

    /**
     * Bid Or Offer Activity Which Has Changed Both The Best Bid And Offer On This Contract
     */
    BID_OR_OFFER_ACTIVITY_WHICH_HAS_CHANGED_BOTH_THE_BEST_BID_AND_OFFER_ON_THIS_CONTRACT((short) 3),

    /**
     * Trade Activity Has Been Recorded On This Contract With No Change To The Best Bid Or Offer Indicates That The Close Price Has Updated
     */
    TRADE_ACTIVITY_HAS_BEEN_RECORDED_ON_THIS_CONTRACT_WITH_NO_CHANGE_TO_THE_BEST_BID_OR_OFFER_INDICATES_THAT_THE_CLOSE_PRICE_HAS_UPDATED((short) 4),

    /**
     * Trade Activity Which Has Changed The Best Bid On This Contract
     */
    TRADE_ACTIVITY_WHICH_HAS_CHANGED_THE_BEST_BID_ON_THIS_CONTRACT((short) 5),

    /**
     * Trade Activity Which Has Changed The Best Offer On This Contract
     */
    TRADE_ACTIVITY_WHICH_HAS_CHANGED_THE_BEST_OFFER_ON_THIS_CONTRACT((short) 6),

    /**
     * Trade Activity Which Has Changed The Best Bid And Offer On This Contract
     */
    TRADE_ACTIVITY_WHICH_HAS_CHANGED_THE_BEST_BID_AND_OFFER_ON_THIS_CONTRACT((short) 7);

    private static final ContractStatus[] BY_WIRE = new ContractStatus[256];

    static {
        for (ContractStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ContractStatus(short wire) {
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
    public static ContractStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
