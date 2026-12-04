package omi.finra.finraotc.bbds.dfi.v2018_1a.enums;

import java.util.Optional;

/**
 * The day of the month the transaction occurred
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Day {

    /**
     * Day 1, sent as '1' (0x31)
     */
    DAY_1((short) 49, "Day 1, sent as '1' (0x31)"),

    /**
     * Day 2, sent as '2' (0x32)
     */
    DAY_2((short) 50, "Day 2, sent as '2' (0x32)"),

    /**
     * Day 3, sent as '3' (0x33)
     */
    DAY_3((short) 51, "Day 3, sent as '3' (0x33)"),

    /**
     * Day 4, sent as '4' (0x34)
     */
    DAY_4((short) 52, "Day 4, sent as '4' (0x34)"),

    /**
     * Day 5, sent as '5' (0x35)
     */
    DAY_5((short) 53, "Day 5, sent as '5' (0x35)"),

    /**
     * Day 6, sent as '6' (0x36)
     */
    DAY_6((short) 54, "Day 6, sent as '6' (0x36)"),

    /**
     * Day 7, sent as '7' (0x37)
     */
    DAY_7((short) 55, "Day 7, sent as '7' (0x37)"),

    /**
     * Day 8, sent as '8' (0x38)
     */
    DAY_8((short) 56, "Day 8, sent as '8' (0x38)"),

    /**
     * Day 9, sent as '9' (0x39)
     */
    DAY_9((short) 57, "Day 9, sent as '9' (0x39)"),

    /**
     * Day 10, sent as ':' (0x3A)
     */
    DAY_10((short) 58, "Day 10, sent as ':' (0x3A)"),

    /**
     * Day 11, sent as ';' (0x3B)
     */
    DAY_11((short) 59, "Day 11, sent as ';' (0x3B)"),

    /**
     * Day 12, sent as '&lt;' (0x3C)
     */
    DAY_12((short) 60, "Day 12, sent as '<' (0x3C)"),

    /**
     * Day 13, sent as '=' (0x3D)
     */
    DAY_13((short) 61, "Day 13, sent as '=' (0x3D)"),

    /**
     * Day 14, sent as '&gt;' (0x3E)
     */
    DAY_14((short) 62, "Day 14, sent as '>' (0x3E)"),

    /**
     * Day 15, sent as '?' (0x3F)
     */
    DAY_15((short) 63, "Day 15, sent as '?' (0x3F)"),

    /**
     * Day 16, sent as '@' (0x40)
     */
    DAY_16((short) 64, "Day 16, sent as '@' (0x40)"),

    /**
     * Day 17, sent as 'A' (0x41)
     */
    DAY_17((short) 65, "Day 17, sent as 'A' (0x41)"),

    /**
     * Day 18, sent as 'B' (0x42)
     */
    DAY_18((short) 66, "Day 18, sent as 'B' (0x42)"),

    /**
     * Day 19, sent as 'C' (0x43)
     */
    DAY_19((short) 67, "Day 19, sent as 'C' (0x43)"),

    /**
     * Day 20, sent as 'D' (0x44)
     */
    DAY_20((short) 68, "Day 20, sent as 'D' (0x44)"),

    /**
     * Day 21, sent as 'E' (0x45)
     */
    DAY_21((short) 69, "Day 21, sent as 'E' (0x45)"),

    /**
     * Day 22, sent as 'F' (0x46)
     */
    DAY_22((short) 70, "Day 22, sent as 'F' (0x46)"),

    /**
     * Day 23, sent as 'G' (0x47)
     */
    DAY_23((short) 71, "Day 23, sent as 'G' (0x47)"),

    /**
     * Day 24, sent as 'H' (0x48)
     */
    DAY_24((short) 72, "Day 24, sent as 'H' (0x48)"),

    /**
     * Day 25, sent as 'I' (0x49)
     */
    DAY_25((short) 73, "Day 25, sent as 'I' (0x49)"),

    /**
     * Day 26, sent as 'J' (0x4A)
     */
    DAY_26((short) 74, "Day 26, sent as 'J' (0x4A)"),

    /**
     * Day 27, sent as 'K' (0x4B)
     */
    DAY_27((short) 75, "Day 27, sent as 'K' (0x4B)"),

    /**
     * Day 28, sent as 'L' (0x4C)
     */
    DAY_28((short) 76, "Day 28, sent as 'L' (0x4C)"),

    /**
     * Day 29, sent as 'M' (0x4D)
     */
    DAY_29((short) 77, "Day 29, sent as 'M' (0x4D)"),

    /**
     * Day 30, sent as 'N' (0x4E)
     */
    DAY_30((short) 78, "Day 30, sent as 'N' (0x4E)"),

    /**
     * Day 31, sent as 'O' (0x4F)
     */
    DAY_31((short) 79, "Day 31, sent as 'O' (0x4F)");

    private final short wire;

    private final String description;

    Day(short wire, String description) {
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
    public static Optional<Day> fromWire(short wire) {
        return switch (wire) {
            case 49 -> Optional.of(DAY_1);
            case 50 -> Optional.of(DAY_2);
            case 51 -> Optional.of(DAY_3);
            case 52 -> Optional.of(DAY_4);
            case 53 -> Optional.of(DAY_5);
            case 54 -> Optional.of(DAY_6);
            case 55 -> Optional.of(DAY_7);
            case 56 -> Optional.of(DAY_8);
            case 57 -> Optional.of(DAY_9);
            case 58 -> Optional.of(DAY_10);
            case 59 -> Optional.of(DAY_11);
            case 60 -> Optional.of(DAY_12);
            case 61 -> Optional.of(DAY_13);
            case 62 -> Optional.of(DAY_14);
            case 63 -> Optional.of(DAY_15);
            case 64 -> Optional.of(DAY_16);
            case 65 -> Optional.of(DAY_17);
            case 66 -> Optional.of(DAY_18);
            case 67 -> Optional.of(DAY_19);
            case 68 -> Optional.of(DAY_20);
            case 69 -> Optional.of(DAY_21);
            case 70 -> Optional.of(DAY_22);
            case 71 -> Optional.of(DAY_23);
            case 72 -> Optional.of(DAY_24);
            case 73 -> Optional.of(DAY_25);
            case 74 -> Optional.of(DAY_26);
            case 75 -> Optional.of(DAY_27);
            case 76 -> Optional.of(DAY_28);
            case 77 -> Optional.of(DAY_29);
            case 78 -> Optional.of(DAY_30);
            case 79 -> Optional.of(DAY_31);
            default -> Optional.empty();
        };
    }
}
