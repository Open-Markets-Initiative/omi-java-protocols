package omi.asx.asxsecurities.trade.ouch.v2_0.enums;

import java.util.Optional;

/**
 * OUCH order type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OuchOrderType {

    /**
     * Limit order
     */
    LIMIT_ORDER('Y', "Limit order"),

    /**
     * Centre Point order (mid-point only)
     */
    CENTRE_POINT_ORDER_MID_POINT_ONLY('N', "Centre Point order (mid-point only)"),

    /**
     * Centre Point order (dark limit order)
     */
    CENTRE_POINT_ORDER_DARK_LIMIT_ORDER('D', "Centre Point order (dark limit order)"),

    /**
     * Sweep order (can be dual-posted if entered price is at half-tick)
     */
    SWEEP_ORDER('S', "Sweep order (can be dual-posted if entered price is at half-tick)"),

    /**
     * Dual-posted Sweep order (mid-tick flag enabled)
     */
    DUAL_POSTED_SWEEP_ORDER('P', "Dual-posted Sweep order (mid-tick flag enabled)"),

    /**
     * Centre Point Block order (mid-point only) with single fill MAQ
     */
    CENTRE_POINT_BLOCK_ORDER_WITH_SINGLE_FILL_MAQ('B', "Centre Point Block order (mid-point only) with single fill MAQ"),

    /**
     * Centre Point order (dark limit order) with single fill MAQ
     */
    CENTRE_POINT_ORDER_WITH_SINGLE_FILL_MAQ('F', "Centre Point order (dark limit order) with single fill MAQ"),

    /**
     * Limit Sweep order (can be dual-posted if entered price is at half-tick) with single fill MAQ
     */
    LIMIT_SWEEP_ORDER_WITH_SINGLE_FILL_MAQ('T', "Limit Sweep order (can be dual-posted if entered price is at half-tick) with single fill MAQ"),

    /**
     * Any Price Block order
     */
    ANY_PRICE_BLOCK_ORDER('C', "Any Price Block order"),

    /**
     * Any Price Block order with single fill MAQ.
     */
    ANY_PRICE_BLOCK_ORDER_WITH_SINGLE_FILL_MAQ('E', "Any Price Block order with single fill MAQ.");

    private final char wire;

    private final String description;

    OuchOrderType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<OuchOrderType> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(LIMIT_ORDER);
            case 'N' -> Optional.of(CENTRE_POINT_ORDER_MID_POINT_ONLY);
            case 'D' -> Optional.of(CENTRE_POINT_ORDER_DARK_LIMIT_ORDER);
            case 'S' -> Optional.of(SWEEP_ORDER);
            case 'P' -> Optional.of(DUAL_POSTED_SWEEP_ORDER);
            case 'B' -> Optional.of(CENTRE_POINT_BLOCK_ORDER_WITH_SINGLE_FILL_MAQ);
            case 'F' -> Optional.of(CENTRE_POINT_ORDER_WITH_SINGLE_FILL_MAQ);
            case 'T' -> Optional.of(LIMIT_SWEEP_ORDER_WITH_SINGLE_FILL_MAQ);
            case 'C' -> Optional.of(ANY_PRICE_BLOCK_ORDER);
            case 'E' -> Optional.of(ANY_PRICE_BLOCK_ORDER_WITH_SINGLE_FILL_MAQ);
            default -> Optional.empty();
        };
    }
}
