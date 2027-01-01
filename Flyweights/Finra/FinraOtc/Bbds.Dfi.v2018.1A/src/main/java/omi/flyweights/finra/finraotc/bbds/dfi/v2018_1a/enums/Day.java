package omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums;

/**
 * The day of the month the transaction occurred
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Day {

    /**
     * Day 1, sent as '1' (0x31)
     */
    DAY_1((short) 49),

    /**
     * Day 2, sent as '2' (0x32)
     */
    DAY_2((short) 50),

    /**
     * Day 3, sent as '3' (0x33)
     */
    DAY_3((short) 51),

    /**
     * Day 4, sent as '4' (0x34)
     */
    DAY_4((short) 52),

    /**
     * Day 5, sent as '5' (0x35)
     */
    DAY_5((short) 53),

    /**
     * Day 6, sent as '6' (0x36)
     */
    DAY_6((short) 54),

    /**
     * Day 7, sent as '7' (0x37)
     */
    DAY_7((short) 55),

    /**
     * Day 8, sent as '8' (0x38)
     */
    DAY_8((short) 56),

    /**
     * Day 9, sent as '9' (0x39)
     */
    DAY_9((short) 57),

    /**
     * Day 10, sent as ':' (0x3A)
     */
    DAY_10((short) 58),

    /**
     * Day 11, sent as ';' (0x3B)
     */
    DAY_11((short) 59),

    /**
     * Day 12, sent as '&lt;' (0x3C)
     */
    DAY_12((short) 60),

    /**
     * Day 13, sent as '=' (0x3D)
     */
    DAY_13((short) 61),

    /**
     * Day 14, sent as '&gt;' (0x3E)
     */
    DAY_14((short) 62),

    /**
     * Day 15, sent as '?' (0x3F)
     */
    DAY_15((short) 63),

    /**
     * Day 16, sent as '@' (0x40)
     */
    DAY_16((short) 64),

    /**
     * Day 17, sent as 'A' (0x41)
     */
    DAY_17((short) 65),

    /**
     * Day 18, sent as 'B' (0x42)
     */
    DAY_18((short) 66),

    /**
     * Day 19, sent as 'C' (0x43)
     */
    DAY_19((short) 67),

    /**
     * Day 20, sent as 'D' (0x44)
     */
    DAY_20((short) 68),

    /**
     * Day 21, sent as 'E' (0x45)
     */
    DAY_21((short) 69),

    /**
     * Day 22, sent as 'F' (0x46)
     */
    DAY_22((short) 70),

    /**
     * Day 23, sent as 'G' (0x47)
     */
    DAY_23((short) 71),

    /**
     * Day 24, sent as 'H' (0x48)
     */
    DAY_24((short) 72),

    /**
     * Day 25, sent as 'I' (0x49)
     */
    DAY_25((short) 73),

    /**
     * Day 26, sent as 'J' (0x4A)
     */
    DAY_26((short) 74),

    /**
     * Day 27, sent as 'K' (0x4B)
     */
    DAY_27((short) 75),

    /**
     * Day 28, sent as 'L' (0x4C)
     */
    DAY_28((short) 76),

    /**
     * Day 29, sent as 'M' (0x4D)
     */
    DAY_29((short) 77),

    /**
     * Day 30, sent as 'N' (0x4E)
     */
    DAY_30((short) 78),

    /**
     * Day 31, sent as 'O' (0x4F)
     */
    DAY_31((short) 79);

    private static final Day[] BY_WIRE = new Day[256];

    static {
        for (Day value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Day(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static Day get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
