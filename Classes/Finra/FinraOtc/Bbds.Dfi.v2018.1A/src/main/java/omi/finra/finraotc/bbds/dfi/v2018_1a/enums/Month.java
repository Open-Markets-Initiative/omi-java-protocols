package omi.finra.finraotc.bbds.dfi.v2018_1a.enums;

import java.util.Optional;

/**
 * The month the transaction occurred
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Month {

    /**
     * Month 1, sent as '1' (0x31)
     */
    MONTH_1((short) 49, "Month 1, sent as '1' (0x31)"),

    /**
     * Month 2, sent as '2' (0x32)
     */
    MONTH_2((short) 50, "Month 2, sent as '2' (0x32)"),

    /**
     * Month 3, sent as '3' (0x33)
     */
    MONTH_3((short) 51, "Month 3, sent as '3' (0x33)"),

    /**
     * Month 4, sent as '4' (0x34)
     */
    MONTH_4((short) 52, "Month 4, sent as '4' (0x34)"),

    /**
     * Month 5, sent as '5' (0x35)
     */
    MONTH_5((short) 53, "Month 5, sent as '5' (0x35)"),

    /**
     * Month 6, sent as '6' (0x36)
     */
    MONTH_6((short) 54, "Month 6, sent as '6' (0x36)"),

    /**
     * Month 7, sent as '7' (0x37)
     */
    MONTH_7((short) 55, "Month 7, sent as '7' (0x37)"),

    /**
     * Month 8, sent as '8' (0x38)
     */
    MONTH_8((short) 56, "Month 8, sent as '8' (0x38)"),

    /**
     * Month 9, sent as '9' (0x39)
     */
    MONTH_9((short) 57, "Month 9, sent as '9' (0x39)"),

    /**
     * Month 10, sent as ':' (0x3A)
     */
    MONTH_10((short) 58, "Month 10, sent as ':' (0x3A)"),

    /**
     * Month 11, sent as ';' (0x3B)
     */
    MONTH_11((short) 59, "Month 11, sent as ';' (0x3B)"),

    /**
     * Month 12, sent as '&lt;' (0x3C)
     */
    MONTH_12((short) 60, "Month 12, sent as '<' (0x3C)");

    private final short wire;

    private final String description;

    Month(short wire, String description) {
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
    public static Optional<Month> fromWire(short wire) {
        return switch (wire) {
            case 49 -> Optional.of(MONTH_1);
            case 50 -> Optional.of(MONTH_2);
            case 51 -> Optional.of(MONTH_3);
            case 52 -> Optional.of(MONTH_4);
            case 53 -> Optional.of(MONTH_5);
            case 54 -> Optional.of(MONTH_6);
            case 55 -> Optional.of(MONTH_7);
            case 56 -> Optional.of(MONTH_8);
            case 57 -> Optional.of(MONTH_9);
            case 58 -> Optional.of(MONTH_10);
            case 59 -> Optional.of(MONTH_11);
            case 60 -> Optional.of(MONTH_12);
            default -> Optional.empty();
        };
    }
}
