package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Trade Condition.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeCondition {

    /**
     * No Condition
     */
    NO_CONDITION((short) 0, "No Condition"),

    /**
     * Internal Trade/Crossing
     */
    INTERNAL_TRADE_CROSSING((short) 2, "Internal Trade/Crossing"),

    /**
     * Buy Write (Equity/Derivative Combination)
     */
    BUY_WRITE((short) 8, "Buy Write (Equity/Derivative Combination)"),

    /**
     * Buy Write (Equity/Derivative Combination) which is an Internal Trade/Crossing
     */
    BUY_WRITE_INTERNAL_TRADE_CROSSING((short) 10, "Buy Write (Equity/Derivative Combination) which is an Internal Trade/Crossing");

    private final short wire;

    private final String description;

    TradeCondition(short wire, String description) {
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
    public static Optional<TradeCondition> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NO_CONDITION);
            case 2 -> Optional.of(INTERNAL_TRADE_CROSSING);
            case 8 -> Optional.of(BUY_WRITE);
            case 10 -> Optional.of(BUY_WRITE_INTERNAL_TRADE_CROSSING);
            default -> Optional.empty();
        };
    }
}
