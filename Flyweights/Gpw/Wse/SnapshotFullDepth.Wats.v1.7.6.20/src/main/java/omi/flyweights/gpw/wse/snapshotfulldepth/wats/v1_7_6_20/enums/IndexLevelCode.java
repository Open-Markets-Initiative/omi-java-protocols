package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Level of the index
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IndexLevelCode {

    /**
     * Closing index value from previous session (reference index)
     */
    PREVIOUS_CLOSING_VALUE((short) 1),

    /**
     * Theoretical opening index before opening the session
     */
    THEORETICAL_VALUE_BEFORE_OPENING((short) 2),

    /**
     * Theoretical value of the index before its opening
     */
    VALUE_BEFORE_OPENING((short) 3),

    /**
     * Index opening value
     */
    OPENING_VALUE((short) 4),

    /**
     * Current index value
     */
    CURRENT_VALUE((short) 5),

    /**
     * Preliminary closing value
     */
    PRE_CLOSING_VALUE((short) 6),

    /**
     * Closing index value
     */
    CLOSING_VALUE((short) 7),

    /**
     * Index value without opening
     */
    VALUE_WITHOUT_OPENING((short) 8);

    private static final IndexLevelCode[] BY_WIRE = new IndexLevelCode[256];

    static {
        for (IndexLevelCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IndexLevelCode(short wire) {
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
    public static IndexLevelCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
