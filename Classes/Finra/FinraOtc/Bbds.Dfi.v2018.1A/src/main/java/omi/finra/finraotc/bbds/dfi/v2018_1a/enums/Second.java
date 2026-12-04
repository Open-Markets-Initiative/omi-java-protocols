package omi.finra.finraotc.bbds.dfi.v2018_1a.enums;

import java.util.Optional;

/**
 * The second of the minute the transaction occurred
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Second {

    /**
     * Second 0, sent as '0' (0x30)
     */
    SECOND_0((short) 48, "Second 0, sent as '0' (0x30)"),

    /**
     * Second 1, sent as '1' (0x31)
     */
    SECOND_1((short) 49, "Second 1, sent as '1' (0x31)"),

    /**
     * Second 2, sent as '2' (0x32)
     */
    SECOND_2((short) 50, "Second 2, sent as '2' (0x32)"),

    /**
     * Second 3, sent as '3' (0x33)
     */
    SECOND_3((short) 51, "Second 3, sent as '3' (0x33)"),

    /**
     * Second 4, sent as '4' (0x34)
     */
    SECOND_4((short) 52, "Second 4, sent as '4' (0x34)"),

    /**
     * Second 5, sent as '5' (0x35)
     */
    SECOND_5((short) 53, "Second 5, sent as '5' (0x35)"),

    /**
     * Second 6, sent as '6' (0x36)
     */
    SECOND_6((short) 54, "Second 6, sent as '6' (0x36)"),

    /**
     * Second 7, sent as '7' (0x37)
     */
    SECOND_7((short) 55, "Second 7, sent as '7' (0x37)"),

    /**
     * Second 8, sent as '8' (0x38)
     */
    SECOND_8((short) 56, "Second 8, sent as '8' (0x38)"),

    /**
     * Second 9, sent as '9' (0x39)
     */
    SECOND_9((short) 57, "Second 9, sent as '9' (0x39)"),

    /**
     * Second 10, sent as ':' (0x3A)
     */
    SECOND_10((short) 58, "Second 10, sent as ':' (0x3A)"),

    /**
     * Second 11, sent as ';' (0x3B)
     */
    SECOND_11((short) 59, "Second 11, sent as ';' (0x3B)"),

    /**
     * Second 12, sent as '&lt;' (0x3C)
     */
    SECOND_12((short) 60, "Second 12, sent as '<' (0x3C)"),

    /**
     * Second 13, sent as '=' (0x3D)
     */
    SECOND_13((short) 61, "Second 13, sent as '=' (0x3D)"),

    /**
     * Second 14, sent as '&gt;' (0x3E)
     */
    SECOND_14((short) 62, "Second 14, sent as '>' (0x3E)"),

    /**
     * Second 15, sent as '?' (0x3F)
     */
    SECOND_15((short) 63, "Second 15, sent as '?' (0x3F)"),

    /**
     * Second 16, sent as '@' (0x40)
     */
    SECOND_16((short) 64, "Second 16, sent as '@' (0x40)"),

    /**
     * Second 17, sent as 'A' (0x41)
     */
    SECOND_17((short) 65, "Second 17, sent as 'A' (0x41)"),

    /**
     * Second 18, sent as 'B' (0x42)
     */
    SECOND_18((short) 66, "Second 18, sent as 'B' (0x42)"),

    /**
     * Second 19, sent as 'C' (0x43)
     */
    SECOND_19((short) 67, "Second 19, sent as 'C' (0x43)"),

    /**
     * Second 20, sent as 'D' (0x44)
     */
    SECOND_20((short) 68, "Second 20, sent as 'D' (0x44)"),

    /**
     * Second 21, sent as 'E' (0x45)
     */
    SECOND_21((short) 69, "Second 21, sent as 'E' (0x45)"),

    /**
     * Second 22, sent as 'F' (0x46)
     */
    SECOND_22((short) 70, "Second 22, sent as 'F' (0x46)"),

    /**
     * Second 23, sent as 'G' (0x47)
     */
    SECOND_23((short) 71, "Second 23, sent as 'G' (0x47)"),

    /**
     * Second 24, sent as 'H' (0x48)
     */
    SECOND_24((short) 72, "Second 24, sent as 'H' (0x48)"),

    /**
     * Second 25, sent as 'I' (0x49)
     */
    SECOND_25((short) 73, "Second 25, sent as 'I' (0x49)"),

    /**
     * Second 26, sent as 'J' (0x4A)
     */
    SECOND_26((short) 74, "Second 26, sent as 'J' (0x4A)"),

    /**
     * Second 27, sent as 'K' (0x4B)
     */
    SECOND_27((short) 75, "Second 27, sent as 'K' (0x4B)"),

    /**
     * Second 28, sent as 'L' (0x4C)
     */
    SECOND_28((short) 76, "Second 28, sent as 'L' (0x4C)"),

    /**
     * Second 29, sent as 'M' (0x4D)
     */
    SECOND_29((short) 77, "Second 29, sent as 'M' (0x4D)"),

    /**
     * Second 30, sent as 'N' (0x4E)
     */
    SECOND_30((short) 78, "Second 30, sent as 'N' (0x4E)"),

    /**
     * Second 31, sent as 'O' (0x4F)
     */
    SECOND_31((short) 79, "Second 31, sent as 'O' (0x4F)"),

    /**
     * Second 32, sent as 'P' (0x50)
     */
    SECOND_32((short) 80, "Second 32, sent as 'P' (0x50)"),

    /**
     * Second 33, sent as 'Q' (0x51)
     */
    SECOND_33((short) 81, "Second 33, sent as 'Q' (0x51)"),

    /**
     * Second 34, sent as 'R' (0x52)
     */
    SECOND_34((short) 82, "Second 34, sent as 'R' (0x52)"),

    /**
     * Second 35, sent as 'S' (0x53)
     */
    SECOND_35((short) 83, "Second 35, sent as 'S' (0x53)"),

    /**
     * Second 36, sent as 'T' (0x54)
     */
    SECOND_36((short) 84, "Second 36, sent as 'T' (0x54)"),

    /**
     * Second 37, sent as 'U' (0x55)
     */
    SECOND_37((short) 85, "Second 37, sent as 'U' (0x55)"),

    /**
     * Second 38, sent as 'V' (0x56)
     */
    SECOND_38((short) 86, "Second 38, sent as 'V' (0x56)"),

    /**
     * Second 39, sent as 'W' (0x57)
     */
    SECOND_39((short) 87, "Second 39, sent as 'W' (0x57)"),

    /**
     * Second 40, sent as 'X' (0x58)
     */
    SECOND_40((short) 88, "Second 40, sent as 'X' (0x58)"),

    /**
     * Second 41, sent as 'Y' (0x59)
     */
    SECOND_41((short) 89, "Second 41, sent as 'Y' (0x59)"),

    /**
     * Second 42, sent as 'Z' (0x5A)
     */
    SECOND_42((short) 90, "Second 42, sent as 'Z' (0x5A)"),

    /**
     * Second 43, sent as '[' (0x5B)
     */
    SECOND_43((short) 91, "Second 43, sent as '[' (0x5B)"),

    /**
     * Second 44, sent as '\' (0x5C)
     */
    SECOND_44((short) 92, "Second 44, sent as '\\' (0x5C)"),

    /**
     * Second 45, sent as ']' (0x5D)
     */
    SECOND_45((short) 93, "Second 45, sent as ']' (0x5D)"),

    /**
     * Second 46, sent as '^' (0x5E)
     */
    SECOND_46((short) 94, "Second 46, sent as '^' (0x5E)"),

    /**
     * Second 47, sent as '_' (0x5F)
     */
    SECOND_47((short) 95, "Second 47, sent as '_' (0x5F)"),

    /**
     * Second 48, sent as '`' (0x60)
     */
    SECOND_48((short) 96, "Second 48, sent as '`' (0x60)"),

    /**
     * Second 49, sent as 'a' (0x61)
     */
    SECOND_49((short) 97, "Second 49, sent as 'a' (0x61)"),

    /**
     * Second 50, sent as 'b' (0x62)
     */
    SECOND_50((short) 98, "Second 50, sent as 'b' (0x62)"),

    /**
     * Second 51, sent as 'c' (0x63)
     */
    SECOND_51((short) 99, "Second 51, sent as 'c' (0x63)"),

    /**
     * Second 52, sent as 'd' (0x64)
     */
    SECOND_52((short) 100, "Second 52, sent as 'd' (0x64)"),

    /**
     * Second 53, sent as 'e' (0x65)
     */
    SECOND_53((short) 101, "Second 53, sent as 'e' (0x65)"),

    /**
     * Second 54, sent as 'f' (0x66)
     */
    SECOND_54((short) 102, "Second 54, sent as 'f' (0x66)"),

    /**
     * Second 55, sent as 'g' (0x67)
     */
    SECOND_55((short) 103, "Second 55, sent as 'g' (0x67)"),

    /**
     * Second 56, sent as 'h' (0x68)
     */
    SECOND_56((short) 104, "Second 56, sent as 'h' (0x68)"),

    /**
     * Second 57, sent as 'i' (0x69)
     */
    SECOND_57((short) 105, "Second 57, sent as 'i' (0x69)"),

    /**
     * Second 58, sent as 'j' (0x6A)
     */
    SECOND_58((short) 106, "Second 58, sent as 'j' (0x6A)"),

    /**
     * Second 59, sent as 'k' (0x6B)
     */
    SECOND_59((short) 107, "Second 59, sent as 'k' (0x6B)");

    private final short wire;

    private final String description;

    Second(short wire, String description) {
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
    public static Optional<Second> fromWire(short wire) {
        return switch (wire) {
            case 48 -> Optional.of(SECOND_0);
            case 49 -> Optional.of(SECOND_1);
            case 50 -> Optional.of(SECOND_2);
            case 51 -> Optional.of(SECOND_3);
            case 52 -> Optional.of(SECOND_4);
            case 53 -> Optional.of(SECOND_5);
            case 54 -> Optional.of(SECOND_6);
            case 55 -> Optional.of(SECOND_7);
            case 56 -> Optional.of(SECOND_8);
            case 57 -> Optional.of(SECOND_9);
            case 58 -> Optional.of(SECOND_10);
            case 59 -> Optional.of(SECOND_11);
            case 60 -> Optional.of(SECOND_12);
            case 61 -> Optional.of(SECOND_13);
            case 62 -> Optional.of(SECOND_14);
            case 63 -> Optional.of(SECOND_15);
            case 64 -> Optional.of(SECOND_16);
            case 65 -> Optional.of(SECOND_17);
            case 66 -> Optional.of(SECOND_18);
            case 67 -> Optional.of(SECOND_19);
            case 68 -> Optional.of(SECOND_20);
            case 69 -> Optional.of(SECOND_21);
            case 70 -> Optional.of(SECOND_22);
            case 71 -> Optional.of(SECOND_23);
            case 72 -> Optional.of(SECOND_24);
            case 73 -> Optional.of(SECOND_25);
            case 74 -> Optional.of(SECOND_26);
            case 75 -> Optional.of(SECOND_27);
            case 76 -> Optional.of(SECOND_28);
            case 77 -> Optional.of(SECOND_29);
            case 78 -> Optional.of(SECOND_30);
            case 79 -> Optional.of(SECOND_31);
            case 80 -> Optional.of(SECOND_32);
            case 81 -> Optional.of(SECOND_33);
            case 82 -> Optional.of(SECOND_34);
            case 83 -> Optional.of(SECOND_35);
            case 84 -> Optional.of(SECOND_36);
            case 85 -> Optional.of(SECOND_37);
            case 86 -> Optional.of(SECOND_38);
            case 87 -> Optional.of(SECOND_39);
            case 88 -> Optional.of(SECOND_40);
            case 89 -> Optional.of(SECOND_41);
            case 90 -> Optional.of(SECOND_42);
            case 91 -> Optional.of(SECOND_43);
            case 92 -> Optional.of(SECOND_44);
            case 93 -> Optional.of(SECOND_45);
            case 94 -> Optional.of(SECOND_46);
            case 95 -> Optional.of(SECOND_47);
            case 96 -> Optional.of(SECOND_48);
            case 97 -> Optional.of(SECOND_49);
            case 98 -> Optional.of(SECOND_50);
            case 99 -> Optional.of(SECOND_51);
            case 100 -> Optional.of(SECOND_52);
            case 101 -> Optional.of(SECOND_53);
            case 102 -> Optional.of(SECOND_54);
            case 103 -> Optional.of(SECOND_55);
            case 104 -> Optional.of(SECOND_56);
            case 105 -> Optional.of(SECOND_57);
            case 106 -> Optional.of(SECOND_58);
            case 107 -> Optional.of(SECOND_59);
            default -> Optional.empty();
        };
    }
}
