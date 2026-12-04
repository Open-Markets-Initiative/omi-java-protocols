package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums;

import java.util.Optional;

/**
 * Trading type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingType {

    /**
     * Matching Deal
     */
    MATCHING_DEAL((short) 1, "Matching Deal"),

    /**
     * Negotiated Deal
     */
    NEGOTIATED_DEAL((short) 2, "Negotiated Deal"),

    /**
     * Click Deal
     */
    CLICK_DEAL((short) 3, "Click Deal"),

    /**
     * Inquiry Deal
     */
    INQUIRY_DEAL((short) 4, "Inquiry Deal"),

    /**
     * Bidding Deal
     */
    BIDDING_DEAL((short) 5, "Bidding Deal");

    private final short wire;

    private final String description;

    TradingType(short wire, String description) {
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
    public static Optional<TradingType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(MATCHING_DEAL);
            case 2 -> Optional.of(NEGOTIATED_DEAL);
            case 3 -> Optional.of(CLICK_DEAL);
            case 4 -> Optional.of(INQUIRY_DEAL);
            case 5 -> Optional.of(BIDDING_DEAL);
            default -> Optional.empty();
        };
    }
}
