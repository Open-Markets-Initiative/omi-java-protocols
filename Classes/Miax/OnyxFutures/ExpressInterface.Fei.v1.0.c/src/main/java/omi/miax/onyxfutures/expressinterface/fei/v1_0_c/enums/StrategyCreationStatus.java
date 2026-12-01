package omi.miax.onyxfutures.expressinterface.fei.v1_0_c.enums;

import java.util.Optional;

/**
 * Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StrategyCreationStatus {

    /**
     * Successful
     */
    SUCCESSFUL(' ', "Successful"),

    /**
     * Invalid Number Of Legs
     */
    INVALID_NUMBER_OF_LEGS('A', "Invalid Number Of Legs"),

    /**
     * Invalid Not Allowed Strategy
     */
    INVALID_NOT_ALLOWED_STRATEGY('B', "Invalid Not Allowed Strategy"),

    /**
     * Invalid Leg Ratio
     */
    INVALID_LEG_RATIO('C', "Invalid Leg Ratio"),

    /**
     * Legs From Different Products
     */
    LEGS_FROM_DIFFERENT_PRODUCTS('D', "Legs From Different Products"),

    /**
     * Repeating Instrument
     */
    REPEATING_INSTRUMENT('E', "Repeating Instrument"),

    /**
     * No More Strategies Can Be Created
     */
    NO_MORE_STRATEGIES_CAN_BE_CREATED('F', "No More Strategies Can Be Created"),

    /**
     * Not In Live Order Window
     */
    NOT_IN_LIVE_ORDER_WINDOW('G', "Not In Live Order Window"),

    /**
     * Invalid Leg Instrument
     */
    INVALID_LEG_INSTRUMENT('H', "Invalid Leg Instrument"),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('I', "Invalid Mpid"),

    /**
     * Invalid Client Order Id
     */
    INVALID_CLIENT_ORDER_ID('O', "Invalid Client Order Id"),

    /**
     * Undefined
     */
    UNDEFINED('Z', "Undefined"),

    /**
     * Invalid Operator Id
     */
    INVALID_OPERATOR_ID('g', "Invalid Operator Id"),

    /**
     * Invalid Operator Location
     */
    INVALID_OPERATOR_LOCATION('h', "Invalid Operator Location"),

    /**
     * Downgraded For Older Version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "Downgraded For Older Version");

    private final char wire;

    private final String description;

    StrategyCreationStatus(char wire, String description) {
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
    public static Optional<StrategyCreationStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(SUCCESSFUL);
            case 'A' -> Optional.of(INVALID_NUMBER_OF_LEGS);
            case 'B' -> Optional.of(INVALID_NOT_ALLOWED_STRATEGY);
            case 'C' -> Optional.of(INVALID_LEG_RATIO);
            case 'D' -> Optional.of(LEGS_FROM_DIFFERENT_PRODUCTS);
            case 'E' -> Optional.of(REPEATING_INSTRUMENT);
            case 'F' -> Optional.of(NO_MORE_STRATEGIES_CAN_BE_CREATED);
            case 'G' -> Optional.of(NOT_IN_LIVE_ORDER_WINDOW);
            case 'H' -> Optional.of(INVALID_LEG_INSTRUMENT);
            case 'I' -> Optional.of(INVALID_MPID);
            case 'O' -> Optional.of(INVALID_CLIENT_ORDER_ID);
            case 'Z' -> Optional.of(UNDEFINED);
            case 'g' -> Optional.of(INVALID_OPERATOR_ID);
            case 'h' -> Optional.of(INVALID_OPERATOR_LOCATION);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
