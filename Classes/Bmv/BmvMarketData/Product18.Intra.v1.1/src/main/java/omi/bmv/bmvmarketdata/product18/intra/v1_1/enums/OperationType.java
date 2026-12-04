package omi.bmv.bmvmarketdata.product18.intra.v1_1.enums;

import java.util.Optional;

/**
 * See the table of Type of Operation Catalog on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OperationType {

    /**
     * Cash
     */
    CASH('C', "Cash"),

    /**
     * Public Offering
     */
    PUBLIC_OFFERING('O', "Public Offering"),

    /**
     * Registration Operation
     */
    REGISTRATION_OPERATION('R', "Registration Operation"),

    /**
     * Overallocation
     */
    OVERALLOCATION('A', "Overallocation"),

    /**
     * Reciprocal Subscription
     */
    RECIPROCAL_SUBSCRIPTION('S', "Reciprocal Subscription"),

    /**
     * Public Buy Offering
     */
    PUBLIC_BUY_OFFERING('F', "Public Buy Offering"),

    /**
     * Trades At Closing
     */
    TRADES_AT_CLOSING('H', "Trades At Closing"),

    /**
     * Medium Price
     */
    MEDIUM_PRICE('M', "Medium Price"),

    /**
     * Operation By Exception
     */
    OPERATION_BY_EXCEPTION('X', "Operation By Exception"),

    /**
     * Average For The Day
     */
    AVERAGE_FOR_THE_DAY('P', "Average For The Day"),

    /**
     * After Closing
     */
    AFTER_CLOSING('D', "After Closing"),

    /**
     * Inav Trading
     */
    INAV_TRADING('N', "Inav Trading");

    private final char wire;

    private final String description;

    OperationType(char wire, String description) {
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
    public static Optional<OperationType> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(CASH);
            case 'O' -> Optional.of(PUBLIC_OFFERING);
            case 'R' -> Optional.of(REGISTRATION_OPERATION);
            case 'A' -> Optional.of(OVERALLOCATION);
            case 'S' -> Optional.of(RECIPROCAL_SUBSCRIPTION);
            case 'F' -> Optional.of(PUBLIC_BUY_OFFERING);
            case 'H' -> Optional.of(TRADES_AT_CLOSING);
            case 'M' -> Optional.of(MEDIUM_PRICE);
            case 'X' -> Optional.of(OPERATION_BY_EXCEPTION);
            case 'P' -> Optional.of(AVERAGE_FOR_THE_DAY);
            case 'D' -> Optional.of(AFTER_CLOSING);
            case 'N' -> Optional.of(INAV_TRADING);
            default -> Optional.empty();
        };
    }
}
