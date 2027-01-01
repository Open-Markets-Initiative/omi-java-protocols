package omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums;

/**
 * The month the transaction occurred
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Month {

    /**
     * Month 1, sent as '1' (0x31)
     */
    MONTH_1((short) 49),

    /**
     * Month 2, sent as '2' (0x32)
     */
    MONTH_2((short) 50),

    /**
     * Month 3, sent as '3' (0x33)
     */
    MONTH_3((short) 51),

    /**
     * Month 4, sent as '4' (0x34)
     */
    MONTH_4((short) 52),

    /**
     * Month 5, sent as '5' (0x35)
     */
    MONTH_5((short) 53),

    /**
     * Month 6, sent as '6' (0x36)
     */
    MONTH_6((short) 54),

    /**
     * Month 7, sent as '7' (0x37)
     */
    MONTH_7((short) 55),

    /**
     * Month 8, sent as '8' (0x38)
     */
    MONTH_8((short) 56),

    /**
     * Month 9, sent as '9' (0x39)
     */
    MONTH_9((short) 57),

    /**
     * Month 10, sent as ':' (0x3A)
     */
    MONTH_10((short) 58),

    /**
     * Month 11, sent as ';' (0x3B)
     */
    MONTH_11((short) 59),

    /**
     * Month 12, sent as '&lt;' (0x3C)
     */
    MONTH_12((short) 60);

    private static final Month[] BY_WIRE = new Month[256];

    static {
        for (Month value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Month(short wire) {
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
    public static Month get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
