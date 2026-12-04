package omi.finra.finraotc.bbds.dfi.v2018_1a.enums;

import java.util.Optional;

/**
 * The minute of the hour the transaction occurred.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Minute {

    /**
     * Minute 0, sent as '0' (0x30)
     */
    MINUTE_0((short) 48, "Minute 0, sent as '0' (0x30)"),

    /**
     * Minute 1, sent as '1' (0x31)
     */
    MINUTE_1((short) 49, "Minute 1, sent as '1' (0x31)"),

    /**
     * Minute 2, sent as '2' (0x32)
     */
    MINUTE_2((short) 50, "Minute 2, sent as '2' (0x32)"),

    /**
     * Minute 3, sent as '3' (0x33)
     */
    MINUTE_3((short) 51, "Minute 3, sent as '3' (0x33)"),

    /**
     * Minute 4, sent as '4' (0x34)
     */
    MINUTE_4((short) 52, "Minute 4, sent as '4' (0x34)"),

    /**
     * Minute 5, sent as '5' (0x35)
     */
    MINUTE_5((short) 53, "Minute 5, sent as '5' (0x35)"),

    /**
     * Minute 6, sent as '6' (0x36)
     */
    MINUTE_6((short) 54, "Minute 6, sent as '6' (0x36)"),

    /**
     * Minute 7, sent as '7' (0x37)
     */
    MINUTE_7((short) 55, "Minute 7, sent as '7' (0x37)"),

    /**
     * Minute 8, sent as '8' (0x38)
     */
    MINUTE_8((short) 56, "Minute 8, sent as '8' (0x38)"),

    /**
     * Minute 9, sent as '9' (0x39)
     */
    MINUTE_9((short) 57, "Minute 9, sent as '9' (0x39)"),

    /**
     * Minute 10, sent as ':' (0x3A)
     */
    MINUTE_10((short) 58, "Minute 10, sent as ':' (0x3A)"),

    /**
     * Minute 11, sent as ';' (0x3B)
     */
    MINUTE_11((short) 59, "Minute 11, sent as ';' (0x3B)"),

    /**
     * Minute 12, sent as '&lt;' (0x3C)
     */
    MINUTE_12((short) 60, "Minute 12, sent as '<' (0x3C)"),

    /**
     * Minute 13, sent as '=' (0x3D)
     */
    MINUTE_13((short) 61, "Minute 13, sent as '=' (0x3D)"),

    /**
     * Minute 14, sent as '&gt;' (0x3E)
     */
    MINUTE_14((short) 62, "Minute 14, sent as '>' (0x3E)"),

    /**
     * Minute 15, sent as '?' (0x3F)
     */
    MINUTE_15((short) 63, "Minute 15, sent as '?' (0x3F)"),

    /**
     * Minute 16, sent as '@' (0x40)
     */
    MINUTE_16((short) 64, "Minute 16, sent as '@' (0x40)"),

    /**
     * Minute 17, sent as 'A' (0x41)
     */
    MINUTE_17((short) 65, "Minute 17, sent as 'A' (0x41)"),

    /**
     * Minute 18, sent as 'B' (0x42)
     */
    MINUTE_18((short) 66, "Minute 18, sent as 'B' (0x42)"),

    /**
     * Minute 19, sent as 'C' (0x43)
     */
    MINUTE_19((short) 67, "Minute 19, sent as 'C' (0x43)"),

    /**
     * Minute 20, sent as 'D' (0x44)
     */
    MINUTE_20((short) 68, "Minute 20, sent as 'D' (0x44)"),

    /**
     * Minute 21, sent as 'E' (0x45)
     */
    MINUTE_21((short) 69, "Minute 21, sent as 'E' (0x45)"),

    /**
     * Minute 22, sent as 'F' (0x46)
     */
    MINUTE_22((short) 70, "Minute 22, sent as 'F' (0x46)"),

    /**
     * Minute 23, sent as 'G' (0x47)
     */
    MINUTE_23((short) 71, "Minute 23, sent as 'G' (0x47)"),

    /**
     * Minute 24, sent as 'H' (0x48)
     */
    MINUTE_24((short) 72, "Minute 24, sent as 'H' (0x48)"),

    /**
     * Minute 25, sent as 'I' (0x49)
     */
    MINUTE_25((short) 73, "Minute 25, sent as 'I' (0x49)"),

    /**
     * Minute 26, sent as 'J' (0x4A)
     */
    MINUTE_26((short) 74, "Minute 26, sent as 'J' (0x4A)"),

    /**
     * Minute 27, sent as 'K' (0x4B)
     */
    MINUTE_27((short) 75, "Minute 27, sent as 'K' (0x4B)"),

    /**
     * Minute 28, sent as 'L' (0x4C)
     */
    MINUTE_28((short) 76, "Minute 28, sent as 'L' (0x4C)"),

    /**
     * Minute 29, sent as 'M' (0x4D)
     */
    MINUTE_29((short) 77, "Minute 29, sent as 'M' (0x4D)"),

    /**
     * Minute 30, sent as 'N' (0x4E)
     */
    MINUTE_30((short) 78, "Minute 30, sent as 'N' (0x4E)"),

    /**
     * Minute 31, sent as 'O' (0x4F)
     */
    MINUTE_31((short) 79, "Minute 31, sent as 'O' (0x4F)"),

    /**
     * Minute 32, sent as 'P' (0x50)
     */
    MINUTE_32((short) 80, "Minute 32, sent as 'P' (0x50)"),

    /**
     * Minute 33, sent as 'Q' (0x51)
     */
    MINUTE_33((short) 81, "Minute 33, sent as 'Q' (0x51)"),

    /**
     * Minute 34, sent as 'R' (0x52)
     */
    MINUTE_34((short) 82, "Minute 34, sent as 'R' (0x52)"),

    /**
     * Minute 35, sent as 'S' (0x53)
     */
    MINUTE_35((short) 83, "Minute 35, sent as 'S' (0x53)"),

    /**
     * Minute 36, sent as 'T' (0x54)
     */
    MINUTE_36((short) 84, "Minute 36, sent as 'T' (0x54)"),

    /**
     * Minute 37, sent as 'U' (0x55)
     */
    MINUTE_37((short) 85, "Minute 37, sent as 'U' (0x55)"),

    /**
     * Minute 38, sent as 'V' (0x56)
     */
    MINUTE_38((short) 86, "Minute 38, sent as 'V' (0x56)"),

    /**
     * Minute 39, sent as 'W' (0x57)
     */
    MINUTE_39((short) 87, "Minute 39, sent as 'W' (0x57)"),

    /**
     * Minute 40, sent as 'X' (0x58)
     */
    MINUTE_40((short) 88, "Minute 40, sent as 'X' (0x58)"),

    /**
     * Minute 41, sent as 'Y' (0x59)
     */
    MINUTE_41((short) 89, "Minute 41, sent as 'Y' (0x59)"),

    /**
     * Minute 42, sent as 'Z' (0x5A)
     */
    MINUTE_42((short) 90, "Minute 42, sent as 'Z' (0x5A)"),

    /**
     * Minute 43, sent as '[' (0x5B)
     */
    MINUTE_43((short) 91, "Minute 43, sent as '[' (0x5B)"),

    /**
     * Minute 44, sent as '\' (0x5C)
     */
    MINUTE_44((short) 92, "Minute 44, sent as '\\' (0x5C)"),

    /**
     * Minute 45, sent as ']' (0x5D)
     */
    MINUTE_45((short) 93, "Minute 45, sent as ']' (0x5D)"),

    /**
     * Minute 46, sent as '^' (0x5E)
     */
    MINUTE_46((short) 94, "Minute 46, sent as '^' (0x5E)"),

    /**
     * Minute 47, sent as '_' (0x5F)
     */
    MINUTE_47((short) 95, "Minute 47, sent as '_' (0x5F)"),

    /**
     * Minute 48, sent as '`' (0x60)
     */
    MINUTE_48((short) 96, "Minute 48, sent as '`' (0x60)"),

    /**
     * Minute 49, sent as 'a' (0x61)
     */
    MINUTE_49((short) 97, "Minute 49, sent as 'a' (0x61)"),

    /**
     * Minute 50, sent as 'b' (0x62)
     */
    MINUTE_50((short) 98, "Minute 50, sent as 'b' (0x62)"),

    /**
     * Minute 51, sent as 'c' (0x63)
     */
    MINUTE_51((short) 99, "Minute 51, sent as 'c' (0x63)"),

    /**
     * Minute 52, sent as 'd' (0x64)
     */
    MINUTE_52((short) 100, "Minute 52, sent as 'd' (0x64)"),

    /**
     * Minute 53, sent as 'e' (0x65)
     */
    MINUTE_53((short) 101, "Minute 53, sent as 'e' (0x65)"),

    /**
     * Minute 54, sent as 'f' (0x66)
     */
    MINUTE_54((short) 102, "Minute 54, sent as 'f' (0x66)"),

    /**
     * Minute 55, sent as 'g' (0x67)
     */
    MINUTE_55((short) 103, "Minute 55, sent as 'g' (0x67)"),

    /**
     * Minute 56, sent as 'h' (0x68)
     */
    MINUTE_56((short) 104, "Minute 56, sent as 'h' (0x68)"),

    /**
     * Minute 57, sent as 'i' (0x69)
     */
    MINUTE_57((short) 105, "Minute 57, sent as 'i' (0x69)"),

    /**
     * Minute 58, sent as 'j' (0x6A)
     */
    MINUTE_58((short) 106, "Minute 58, sent as 'j' (0x6A)"),

    /**
     * Minute 59, sent as 'k' (0x6B)
     */
    MINUTE_59((short) 107, "Minute 59, sent as 'k' (0x6B)");

    private final short wire;

    private final String description;

    Minute(short wire, String description) {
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
    public static Optional<Minute> fromWire(short wire) {
        return switch (wire) {
            case 48 -> Optional.of(MINUTE_0);
            case 49 -> Optional.of(MINUTE_1);
            case 50 -> Optional.of(MINUTE_2);
            case 51 -> Optional.of(MINUTE_3);
            case 52 -> Optional.of(MINUTE_4);
            case 53 -> Optional.of(MINUTE_5);
            case 54 -> Optional.of(MINUTE_6);
            case 55 -> Optional.of(MINUTE_7);
            case 56 -> Optional.of(MINUTE_8);
            case 57 -> Optional.of(MINUTE_9);
            case 58 -> Optional.of(MINUTE_10);
            case 59 -> Optional.of(MINUTE_11);
            case 60 -> Optional.of(MINUTE_12);
            case 61 -> Optional.of(MINUTE_13);
            case 62 -> Optional.of(MINUTE_14);
            case 63 -> Optional.of(MINUTE_15);
            case 64 -> Optional.of(MINUTE_16);
            case 65 -> Optional.of(MINUTE_17);
            case 66 -> Optional.of(MINUTE_18);
            case 67 -> Optional.of(MINUTE_19);
            case 68 -> Optional.of(MINUTE_20);
            case 69 -> Optional.of(MINUTE_21);
            case 70 -> Optional.of(MINUTE_22);
            case 71 -> Optional.of(MINUTE_23);
            case 72 -> Optional.of(MINUTE_24);
            case 73 -> Optional.of(MINUTE_25);
            case 74 -> Optional.of(MINUTE_26);
            case 75 -> Optional.of(MINUTE_27);
            case 76 -> Optional.of(MINUTE_28);
            case 77 -> Optional.of(MINUTE_29);
            case 78 -> Optional.of(MINUTE_30);
            case 79 -> Optional.of(MINUTE_31);
            case 80 -> Optional.of(MINUTE_32);
            case 81 -> Optional.of(MINUTE_33);
            case 82 -> Optional.of(MINUTE_34);
            case 83 -> Optional.of(MINUTE_35);
            case 84 -> Optional.of(MINUTE_36);
            case 85 -> Optional.of(MINUTE_37);
            case 86 -> Optional.of(MINUTE_38);
            case 87 -> Optional.of(MINUTE_39);
            case 88 -> Optional.of(MINUTE_40);
            case 89 -> Optional.of(MINUTE_41);
            case 90 -> Optional.of(MINUTE_42);
            case 91 -> Optional.of(MINUTE_43);
            case 92 -> Optional.of(MINUTE_44);
            case 93 -> Optional.of(MINUTE_45);
            case 94 -> Optional.of(MINUTE_46);
            case 95 -> Optional.of(MINUTE_47);
            case 96 -> Optional.of(MINUTE_48);
            case 97 -> Optional.of(MINUTE_49);
            case 98 -> Optional.of(MINUTE_50);
            case 99 -> Optional.of(MINUTE_51);
            case 100 -> Optional.of(MINUTE_52);
            case 101 -> Optional.of(MINUTE_53);
            case 102 -> Optional.of(MINUTE_54);
            case 103 -> Optional.of(MINUTE_55);
            case 104 -> Optional.of(MINUTE_56);
            case 105 -> Optional.of(MINUTE_57);
            case 106 -> Optional.of(MINUTE_58);
            case 107 -> Optional.of(MINUTE_59);
            default -> Optional.empty();
        };
    }
}
