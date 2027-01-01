package omi.euronext.optiq.marketdatagateway.sbe.v6_64.enums;

import java.util.Optional;

/**
 * tradingCurrencyIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingCurrencyIndicator {

    /**
     * Change_rate_not_applied_to_the_traded_price
     */
    CHANGE_RATE_NOT_APPLIED_TO_THE_TRADED_PRICE((short) 0, "Change_rate_not_applied_to_the_traded_price"),

    /**
     * Change_rate_applied_to_the_traded_price
     */
    CHANGE_RATE_APPLIED_TO_THE_TRADED_PRICE((short) 1, "Change_rate_applied_to_the_traded_price"),

    /**
     * tradingCurrencyIndicator
     */
    NO_VALUE((short) 255, "tradingCurrencyIndicator");

    private final short wire;

    private final String description;

    TradingCurrencyIndicator(short wire, String description) {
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
    public static Optional<TradingCurrencyIndicator> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(CHANGE_RATE_NOT_APPLIED_TO_THE_TRADED_PRICE);
            case 1 -> Optional.of(CHANGE_RATE_APPLIED_TO_THE_TRADED_PRICE);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
