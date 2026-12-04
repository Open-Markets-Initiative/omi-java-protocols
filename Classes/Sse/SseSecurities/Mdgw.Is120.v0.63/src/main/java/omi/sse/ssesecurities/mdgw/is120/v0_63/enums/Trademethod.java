package omi.sse.ssesecurities.mdgw.is120.v0_63.enums;

import java.util.Optional;

/**
 * Trade method
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Trademethod {

    /**
     * Matched trade (reserved)
     */
    MATCHED_TRADE_RESERVED((short) 0, "Matched trade (reserved)"),

    /**
     * Firm quote click trade
     */
    FIRM_QUOTE_CLICK_TRADE((short) 1, "Firm quote click trade"),

    /**
     * Indicative quote click trade
     */
    INDICATIVE_QUOTE_CLICK_TRADE((short) 2, "Indicative quote click trade"),

    /**
     * Inquiry trade
     */
    INQUIRY_TRADE((short) 3, "Inquiry trade"),

    /**
     * Negotiated trade (including merged declarations)
     */
    NEGOTIATED_TRADE_INCLUDING_MERGED_DECLARATIONS((short) 6, "Negotiated trade (including merged declarations)"),

    /**
     * Competitive bidding single-entity trade
     */
    COMPETITIVE_BIDDING_SINGLEENTITY_TRADE((short) 7, "Competitive bidding single-entity trade"),

    /**
     * Competitive bidding multi-entity single-price trade
     */
    COMPETITIVE_BIDDING_MULTIENTITY_SINGLEPRICE_TRADE((short) 10, "Competitive bidding multi-entity single-price trade"),

    /**
     * Competitive bidding multi-entity multiple-price trade
     */
    COMPETITIVE_BIDDING_MULTIENTITY_MULTIPLEPRICE_TRADE((short) 11, "Competitive bidding multi-entity multiple-price trade");

    private final short wire;

    private final String description;

    Trademethod(short wire, String description) {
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
    public static Optional<Trademethod> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(MATCHED_TRADE_RESERVED);
            case 1 -> Optional.of(FIRM_QUOTE_CLICK_TRADE);
            case 2 -> Optional.of(INDICATIVE_QUOTE_CLICK_TRADE);
            case 3 -> Optional.of(INQUIRY_TRADE);
            case 6 -> Optional.of(NEGOTIATED_TRADE_INCLUDING_MERGED_DECLARATIONS);
            case 7 -> Optional.of(COMPETITIVE_BIDDING_SINGLEENTITY_TRADE);
            case 10 -> Optional.of(COMPETITIVE_BIDDING_MULTIENTITY_SINGLEPRICE_TRADE);
            case 11 -> Optional.of(COMPETITIVE_BIDDING_MULTIENTITY_MULTIPLEPRICE_TRADE);
            default -> Optional.empty();
        };
    }
}
