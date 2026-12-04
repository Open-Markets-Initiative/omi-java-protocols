package omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Trading type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingType {

    /**
     * Matching Trade
     */
    MATCHING_TRADE((short) 1, "Matching Trade"),

    /**
     * Click Trade
     */
    CLICK_TRADE((short) 2, "Click Trade"),

    /**
     * Negotiated Trade
     */
    NEGOTIATED_TRADE((short) 3, "Negotiated Trade"),

    /**
     * Inquiry Trade
     */
    INQUIRY_TRADE((short) 4, "Inquiry Trade"),

    /**
     * Bidding Trade
     */
    BIDDING_TRADE((short) 5, "Bidding Trade");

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
            case 1 -> Optional.of(MATCHING_TRADE);
            case 2 -> Optional.of(CLICK_TRADE);
            case 3 -> Optional.of(NEGOTIATED_TRADE);
            case 4 -> Optional.of(INQUIRY_TRADE);
            case 5 -> Optional.of(BIDDING_TRADE);
            default -> Optional.empty();
        };
    }
}
