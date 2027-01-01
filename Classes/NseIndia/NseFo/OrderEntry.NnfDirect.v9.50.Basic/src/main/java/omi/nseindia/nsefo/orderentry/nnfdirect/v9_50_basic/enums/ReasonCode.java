package omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums;

import java.util.Optional;

/**
 * Reason the give up was rejected
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReasonCode {

    /**
     * Exercise
     */
    EXERCISE((short) 2, "Exercise"),

    /**
     * Position Liquidation
     */
    POSITION_LIQUIDATION((short) 3, "Position Liquidation"),

    /**
     * Security
     */
    SECURITY((short) 5, "Security"),

    /**
     * Broker
     */
    BROKER((short) 6, "Broker"),

    /**
     * Branch
     */
    BRANCH((short) 7, "Branch"),

    /**
     * User
     */
    USER((short) 8, "User"),

    /**
     * Participant
     */
    PARTICIPANT((short) 9, "Participant"),

    /**
     * Counter Party
     */
    COUNTER_PARTY((short) 10, "Counter Party"),

    /**
     * Order Number
     */
    ORDER_NUMBER((short) 11, "Order Number"),

    /**
     * Market Status
     */
    MARKET_STATUS((short) 12, "Market Status"),

    /**
     * Auction Number
     */
    AUCTION_NUMBER((short) 15, "Auction Number"),

    /**
     * Order Type
     */
    ORDER_TYPE((short) 16, "Order Type"),

    /**
     * Price Freeze
     */
    PRICE_FREEZE((short) 17, "Price Freeze"),

    /**
     * Quantity Freeze
     */
    QUANTITY_FREEZE((short) 18, "Quantity Freeze"),

    /**
     * Contract
     */
    CONTRACT((short) 20, "Contract"),

    /**
     * Exercise Mode Mismatch
     */
    EXERCISE_MODE_MISMATCH((short) 30, "Exercise Mode Mismatch"),

    /**
     * No Value
     */
    NO_VALUE((short) 0, "No Value");

    private final short wire;

    private final String description;

    ReasonCode(short wire, String description) {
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
    public static Optional<ReasonCode> fromWire(short wire) {
        return switch (wire) {
            case 2 -> Optional.of(EXERCISE);
            case 3 -> Optional.of(POSITION_LIQUIDATION);
            case 5 -> Optional.of(SECURITY);
            case 6 -> Optional.of(BROKER);
            case 7 -> Optional.of(BRANCH);
            case 8 -> Optional.of(USER);
            case 9 -> Optional.of(PARTICIPANT);
            case 10 -> Optional.of(COUNTER_PARTY);
            case 11 -> Optional.of(ORDER_NUMBER);
            case 12 -> Optional.of(MARKET_STATUS);
            case 15 -> Optional.of(AUCTION_NUMBER);
            case 16 -> Optional.of(ORDER_TYPE);
            case 17 -> Optional.of(PRICE_FREEZE);
            case 18 -> Optional.of(QUANTITY_FREEZE);
            case 20 -> Optional.of(CONTRACT);
            case 30 -> Optional.of(EXERCISE_MODE_MISMATCH);
            case 0 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
