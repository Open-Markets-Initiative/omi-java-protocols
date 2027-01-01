package omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums;

/**
 * The hour of the day the transaction occurred in military time
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Hour {

    /**
     * Hour 0, sent as '0' (0x30)
     */
    HOUR_0((short) 48),

    /**
     * Hour 1, sent as '1' (0x31)
     */
    HOUR_1((short) 49),

    /**
     * Hour 2, sent as '2' (0x32)
     */
    HOUR_2((short) 50),

    /**
     * Hour 3, sent as '3' (0x33)
     */
    HOUR_3((short) 51),

    /**
     * Hour 4, sent as '4' (0x34)
     */
    HOUR_4((short) 52),

    /**
     * Hour 5, sent as '5' (0x35)
     */
    HOUR_5((short) 53),

    /**
     * Hour 6, sent as '6' (0x36)
     */
    HOUR_6((short) 54),

    /**
     * Hour 7, sent as '7' (0x37)
     */
    HOUR_7((short) 55),

    /**
     * Hour 8, sent as '8' (0x38)
     */
    HOUR_8((short) 56),

    /**
     * Hour 9, sent as '9' (0x39)
     */
    HOUR_9((short) 57),

    /**
     * Hour 10, sent as ':' (0x3A)
     */
    HOUR_10((short) 58),

    /**
     * Hour 11, sent as ';' (0x3B)
     */
    HOUR_11((short) 59),

    /**
     * Hour 12, sent as '&lt;' (0x3C)
     */
    HOUR_12((short) 60),

    /**
     * Hour 13, sent as '=' (0x3D)
     */
    HOUR_13((short) 61),

    /**
     * Hour 14, sent as '&gt;' (0x3E)
     */
    HOUR_14((short) 62),

    /**
     * Hour 15, sent as '?' (0x3F)
     */
    HOUR_15((short) 63),

    /**
     * Hour 16, sent as '@' (0x40)
     */
    HOUR_16((short) 64),

    /**
     * Hour 17, sent as 'A' (0x41)
     */
    HOUR_17((short) 65),

    /**
     * Hour 18, sent as 'B' (0x42)
     */
    HOUR_18((short) 66),

    /**
     * Hour 19, sent as 'C' (0x43)
     */
    HOUR_19((short) 67),

    /**
     * Hour 20, sent as 'D' (0x44)
     */
    HOUR_20((short) 68),

    /**
     * Hour 21, sent as 'E' (0x45)
     */
    HOUR_21((short) 69),

    /**
     * Hour 22, sent as 'F' (0x46)
     */
    HOUR_22((short) 70),

    /**
     * Hour 23, sent as 'G' (0x47)
     */
    HOUR_23((short) 71);

    private static final Hour[] BY_WIRE = new Hour[256];

    static {
        for (Hour value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Hour(short wire) {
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
    public static Hour get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
