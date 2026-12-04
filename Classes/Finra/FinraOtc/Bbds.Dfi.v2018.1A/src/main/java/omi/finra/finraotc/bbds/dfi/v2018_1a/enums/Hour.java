package omi.finra.finraotc.bbds.dfi.v2018_1a.enums;

import java.util.Optional;

/**
 * The hour of the day the transaction occurred in military time
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Hour {

    /**
     * Hour 0, sent as '0' (0x30)
     */
    HOUR_0((short) 48, "Hour 0, sent as '0' (0x30)"),

    /**
     * Hour 1, sent as '1' (0x31)
     */
    HOUR_1((short) 49, "Hour 1, sent as '1' (0x31)"),

    /**
     * Hour 2, sent as '2' (0x32)
     */
    HOUR_2((short) 50, "Hour 2, sent as '2' (0x32)"),

    /**
     * Hour 3, sent as '3' (0x33)
     */
    HOUR_3((short) 51, "Hour 3, sent as '3' (0x33)"),

    /**
     * Hour 4, sent as '4' (0x34)
     */
    HOUR_4((short) 52, "Hour 4, sent as '4' (0x34)"),

    /**
     * Hour 5, sent as '5' (0x35)
     */
    HOUR_5((short) 53, "Hour 5, sent as '5' (0x35)"),

    /**
     * Hour 6, sent as '6' (0x36)
     */
    HOUR_6((short) 54, "Hour 6, sent as '6' (0x36)"),

    /**
     * Hour 7, sent as '7' (0x37)
     */
    HOUR_7((short) 55, "Hour 7, sent as '7' (0x37)"),

    /**
     * Hour 8, sent as '8' (0x38)
     */
    HOUR_8((short) 56, "Hour 8, sent as '8' (0x38)"),

    /**
     * Hour 9, sent as '9' (0x39)
     */
    HOUR_9((short) 57, "Hour 9, sent as '9' (0x39)"),

    /**
     * Hour 10, sent as ':' (0x3A)
     */
    HOUR_10((short) 58, "Hour 10, sent as ':' (0x3A)"),

    /**
     * Hour 11, sent as ';' (0x3B)
     */
    HOUR_11((short) 59, "Hour 11, sent as ';' (0x3B)"),

    /**
     * Hour 12, sent as '&lt;' (0x3C)
     */
    HOUR_12((short) 60, "Hour 12, sent as '<' (0x3C)"),

    /**
     * Hour 13, sent as '=' (0x3D)
     */
    HOUR_13((short) 61, "Hour 13, sent as '=' (0x3D)"),

    /**
     * Hour 14, sent as '&gt;' (0x3E)
     */
    HOUR_14((short) 62, "Hour 14, sent as '>' (0x3E)"),

    /**
     * Hour 15, sent as '?' (0x3F)
     */
    HOUR_15((short) 63, "Hour 15, sent as '?' (0x3F)"),

    /**
     * Hour 16, sent as '@' (0x40)
     */
    HOUR_16((short) 64, "Hour 16, sent as '@' (0x40)"),

    /**
     * Hour 17, sent as 'A' (0x41)
     */
    HOUR_17((short) 65, "Hour 17, sent as 'A' (0x41)"),

    /**
     * Hour 18, sent as 'B' (0x42)
     */
    HOUR_18((short) 66, "Hour 18, sent as 'B' (0x42)"),

    /**
     * Hour 19, sent as 'C' (0x43)
     */
    HOUR_19((short) 67, "Hour 19, sent as 'C' (0x43)"),

    /**
     * Hour 20, sent as 'D' (0x44)
     */
    HOUR_20((short) 68, "Hour 20, sent as 'D' (0x44)"),

    /**
     * Hour 21, sent as 'E' (0x45)
     */
    HOUR_21((short) 69, "Hour 21, sent as 'E' (0x45)"),

    /**
     * Hour 22, sent as 'F' (0x46)
     */
    HOUR_22((short) 70, "Hour 22, sent as 'F' (0x46)"),

    /**
     * Hour 23, sent as 'G' (0x47)
     */
    HOUR_23((short) 71, "Hour 23, sent as 'G' (0x47)");

    private final short wire;

    private final String description;

    Hour(short wire, String description) {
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
    public static Optional<Hour> fromWire(short wire) {
        return switch (wire) {
            case 48 -> Optional.of(HOUR_0);
            case 49 -> Optional.of(HOUR_1);
            case 50 -> Optional.of(HOUR_2);
            case 51 -> Optional.of(HOUR_3);
            case 52 -> Optional.of(HOUR_4);
            case 53 -> Optional.of(HOUR_5);
            case 54 -> Optional.of(HOUR_6);
            case 55 -> Optional.of(HOUR_7);
            case 56 -> Optional.of(HOUR_8);
            case 57 -> Optional.of(HOUR_9);
            case 58 -> Optional.of(HOUR_10);
            case 59 -> Optional.of(HOUR_11);
            case 60 -> Optional.of(HOUR_12);
            case 61 -> Optional.of(HOUR_13);
            case 62 -> Optional.of(HOUR_14);
            case 63 -> Optional.of(HOUR_15);
            case 64 -> Optional.of(HOUR_16);
            case 65 -> Optional.of(HOUR_17);
            case 66 -> Optional.of(HOUR_18);
            case 67 -> Optional.of(HOUR_19);
            case 68 -> Optional.of(HOUR_20);
            case 69 -> Optional.of(HOUR_21);
            case 70 -> Optional.of(HOUR_22);
            case 71 -> Optional.of(HOUR_23);
            default -> Optional.empty();
        };
    }
}
