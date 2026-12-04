package omi.euronext.optiq.streampro.sbe.v6_65.enums;

import java.util.Optional;

/**
 * marketModel
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketModel {

    /**
     * Order_Driven
     */
    ORDER_DRIVEN((short) 1, "Order_Driven"),

    /**
     * Quote_Driven
     */
    QUOTE_DRIVEN((short) 2, "Quote_Driven"),

    /**
     * IPO
     */
    IPO((short) 3, "IPO"),

    /**
     * Primary_Market
     */
    PRIMARY_MARKET((short) 4, "Primary_Market"),

    /**
     * RFQ
     */
    RFQ((short) 5, "RFQ"),

    /**
     * Conditional_Uncrossing
     */
    CONDITIONAL_UNCROSSING((short) 6, "Conditional_Uncrossing"),

    /**
     * Order_Driven_Auction
     */
    ORDER_DRIVEN_AUCTION((short) 8, "Order_Driven_Auction"),

    /**
     * marketModel
     */
    NO_VALUE((short) 255, "marketModel");

    private final short wire;

    private final String description;

    MarketModel(short wire, String description) {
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
    public static Optional<MarketModel> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(ORDER_DRIVEN);
            case 2 -> Optional.of(QUOTE_DRIVEN);
            case 3 -> Optional.of(IPO);
            case 4 -> Optional.of(PRIMARY_MARKET);
            case 5 -> Optional.of(RFQ);
            case 6 -> Optional.of(CONDITIONAL_UNCROSSING);
            case 8 -> Optional.of(ORDER_DRIVEN_AUCTION);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
