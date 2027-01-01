package omi.euronext.optiq.dropcopygateway.sbe.v6_70.enums;

import java.util.Optional;

/**
 * timeInForce
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForceOptional {

    /**
     * Day
     */
    DAY((short) 0, "Day"),

    /**
     * Good_Till_Cancel
     */
    GOOD_TILL_CANCEL((short) 1, "Good_Till_Cancel"),

    /**
     * Valid_for_Uncrossing
     */
    VALID_FOR_UNCROSSING((short) 2, "Valid_for_Uncrossing"),

    /**
     * Immediate_or_Cancel
     */
    IMMEDIATE_OR_CANCEL((short) 3, "Immediate_or_Cancel"),

    /**
     * Fill_or_Kill
     */
    FILL_OR_KILL((short) 4, "Fill_or_Kill"),

    /**
     * Good_till_Time
     */
    GOOD_TILL_TIME((short) 5, "Good_till_Time"),

    /**
     * Good_till_Date
     */
    GOOD_TILL_DATE((short) 6, "Good_till_Date"),

    /**
     * Valid_for_Closing_Uncrossing
     */
    VALID_FOR_CLOSING_UNCROSSING((short) 7, "Valid_for_Closing_Uncrossing"),

    /**
     * Valid_for_Session
     */
    VALID_FOR_SESSION((short) 8, "Valid_for_Session"),

    /**
     * Good_Till_Month__GTM_
     */
    GOOD_TILL_MONTH_GTM((short) 10, "Good_Till_Month__GTM_"),

    /**
     * timeInForce
     */
    NO_VALUE((short) 255, "timeInForce");

    private final short wire;

    private final String description;

    TimeInForceOptional(short wire, String description) {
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
    public static Optional<TimeInForceOptional> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(DAY);
            case 1 -> Optional.of(GOOD_TILL_CANCEL);
            case 2 -> Optional.of(VALID_FOR_UNCROSSING);
            case 3 -> Optional.of(IMMEDIATE_OR_CANCEL);
            case 4 -> Optional.of(FILL_OR_KILL);
            case 5 -> Optional.of(GOOD_TILL_TIME);
            case 6 -> Optional.of(GOOD_TILL_DATE);
            case 7 -> Optional.of(VALID_FOR_CLOSING_UNCROSSING);
            case 8 -> Optional.of(VALID_FOR_SESSION);
            case 10 -> Optional.of(GOOD_TILL_MONTH_GTM);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
