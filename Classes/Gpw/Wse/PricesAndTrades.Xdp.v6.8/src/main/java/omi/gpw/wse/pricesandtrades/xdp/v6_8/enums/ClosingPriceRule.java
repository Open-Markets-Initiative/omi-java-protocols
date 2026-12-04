package omi.gpw.wse.pricesandtrades.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Indicates the Closing Price calculation rule
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ClosingPriceRule {

    /**
     * Ltp Last Traded Price
     */
    LTP_LAST_TRADED_PRICE(1, "Ltp Last Traded Price"),

    /**
     * Vwap Volume Weighted Average Price Not Provided For Derivatives
     */
    VWAP_VOLUME_WEIGHTED_AVERAGE_PRICE_NOT_PROVIDED_FOR_DERIVATIVES(2, "Vwap Volume Weighted Average Price Not Provided For Derivatives");

    private final int wire;

    private final String description;

    ClosingPriceRule(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<ClosingPriceRule> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(LTP_LAST_TRADED_PRICE);
            case 2 -> Optional.of(VWAP_VOLUME_WEIGHTED_AVERAGE_PRICE_NOT_PROVIDED_FOR_DERIVATIVES);
            default -> Optional.empty();
        };
    }
}
