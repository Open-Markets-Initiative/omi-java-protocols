package omi.euronext.optiq.marketdatagateway.sbe.v6_61.enums;

import java.util.Optional;

/**
 * quoteUpdateType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteUpdateType {

    /**
     * Best_Bid
     */
    BEST_BID((short) 1, "Best_Bid"),

    /**
     * Best_Offer
     */
    BEST_OFFER((short) 2, "Best_Offer"),

    /**
     * Cancel_Bid
     */
    CANCEL_BID((short) 5, "Cancel_Bid"),

    /**
     * Cancel_Offer
     */
    CANCEL_OFFER((short) 6, "Cancel_Offer");

    private final short wire;

    private final String description;

    QuoteUpdateType(short wire, String description) {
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
    public static Optional<QuoteUpdateType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(BEST_BID);
            case 2 -> Optional.of(BEST_OFFER);
            case 5 -> Optional.of(CANCEL_BID);
            case 6 -> Optional.of(CANCEL_OFFER);
            default -> Optional.empty();
        };
    }
}
