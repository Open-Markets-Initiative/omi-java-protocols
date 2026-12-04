package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

import java.util.Optional;

/**
 * Please see table below for descriptions.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ContractStatus {

    /**
     * Bid Or Offer Activity With No Change To Best Bid Or Offer
     */
    BID_OR_OFFER_ACTIVITY_WITH_NO_CHANGE_TO_BEST_BID_OR_OFFER((short) 0, "Bid Or Offer Activity With No Change To Best Bid Or Offer"),

    /**
     * Bid Activity Which Has Changed The Best Bid On This Contract
     */
    BID_ACTIVITY_WHICH_HAS_CHANGED_THE_BEST_BID_ON_THIS_CONTRACT((short) 1, "Bid Activity Which Has Changed The Best Bid On This Contract"),

    /**
     * Offer Activity Which Has Changed The Best Offer On This Contract
     */
    OFFER_ACTIVITY_WHICH_HAS_CHANGED_THE_BEST_OFFER_ON_THIS_CONTRACT((short) 2, "Offer Activity Which Has Changed The Best Offer On This Contract"),

    /**
     * Bid Or Offer Activity Which Has Changed Both The Best Bid And Offer On This Contract
     */
    BID_OR_OFFER_ACTIVITY_WHICH_HAS_CHANGED_BOTH_THE_BEST_BID_AND_OFFER_ON_THIS_CONTRACT((short) 3, "Bid Or Offer Activity Which Has Changed Both The Best Bid And Offer On This Contract"),

    /**
     * Trade Activity Has Been Recorded On This Contract With No Change To The Best Bid Or Offer Indicates That The Close Price Has Updated
     */
    TRADE_ACTIVITY_HAS_BEEN_RECORDED_ON_THIS_CONTRACT_WITH_NO_CHANGE_TO_THE_BEST_BID_OR_OFFER_INDICATES_THAT_THE_CLOSE_PRICE_HAS_UPDATED((short) 4, "Trade Activity Has Been Recorded On This Contract With No Change To The Best Bid Or Offer Indicates That The Close Price Has Updated"),

    /**
     * Trade Activity Which Has Changed The Best Bid On This Contract
     */
    TRADE_ACTIVITY_WHICH_HAS_CHANGED_THE_BEST_BID_ON_THIS_CONTRACT((short) 5, "Trade Activity Which Has Changed The Best Bid On This Contract"),

    /**
     * Trade Activity Which Has Changed The Best Offer On This Contract
     */
    TRADE_ACTIVITY_WHICH_HAS_CHANGED_THE_BEST_OFFER_ON_THIS_CONTRACT((short) 6, "Trade Activity Which Has Changed The Best Offer On This Contract"),

    /**
     * Trade Activity Which Has Changed The Best Bid And Offer On This Contract
     */
    TRADE_ACTIVITY_WHICH_HAS_CHANGED_THE_BEST_BID_AND_OFFER_ON_THIS_CONTRACT((short) 7, "Trade Activity Which Has Changed The Best Bid And Offer On This Contract");

    private final short wire;

    private final String description;

    ContractStatus(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<ContractStatus> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(BID_OR_OFFER_ACTIVITY_WITH_NO_CHANGE_TO_BEST_BID_OR_OFFER);
            case 1 -> Optional.of(BID_ACTIVITY_WHICH_HAS_CHANGED_THE_BEST_BID_ON_THIS_CONTRACT);
            case 2 -> Optional.of(OFFER_ACTIVITY_WHICH_HAS_CHANGED_THE_BEST_OFFER_ON_THIS_CONTRACT);
            case 3 -> Optional.of(BID_OR_OFFER_ACTIVITY_WHICH_HAS_CHANGED_BOTH_THE_BEST_BID_AND_OFFER_ON_THIS_CONTRACT);
            case 4 -> Optional.of(TRADE_ACTIVITY_HAS_BEEN_RECORDED_ON_THIS_CONTRACT_WITH_NO_CHANGE_TO_THE_BEST_BID_OR_OFFER_INDICATES_THAT_THE_CLOSE_PRICE_HAS_UPDATED);
            case 5 -> Optional.of(TRADE_ACTIVITY_WHICH_HAS_CHANGED_THE_BEST_BID_ON_THIS_CONTRACT);
            case 6 -> Optional.of(TRADE_ACTIVITY_WHICH_HAS_CHANGED_THE_BEST_OFFER_ON_THIS_CONTRACT);
            case 7 -> Optional.of(TRADE_ACTIVITY_WHICH_HAS_CHANGED_THE_BEST_BID_AND_OFFER_ON_THIS_CONTRACT);
            default -> Optional.empty();
        };
    }
}
