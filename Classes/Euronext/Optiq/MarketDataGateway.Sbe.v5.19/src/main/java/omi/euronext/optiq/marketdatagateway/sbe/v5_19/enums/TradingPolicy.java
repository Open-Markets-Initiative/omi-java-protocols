package omi.euronext.optiq.marketdatagateway.sbe.v5_19.enums;

import java.util.Optional;

/**
 * tradingPolicy
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingPolicy {

    /**
     * Price_Explicit_Time
     */
    PRICE_EXPLICIT_TIME((short) 1, "Price_Explicit_Time"),

    /**
     * Price_Pro_Rata
     */
    PRICE_PRO_RATA((short) 2, "Price_Pro_Rata"),

    /**
     * tradingPolicy
     */
    NO_VALUE((short) 255, "tradingPolicy");

    private final short wire;

    private final String description;

    TradingPolicy(short wire, String description) {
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
    public static Optional<TradingPolicy> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(PRICE_EXPLICIT_TIME);
            case 2 -> Optional.of(PRICE_PRO_RATA);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
