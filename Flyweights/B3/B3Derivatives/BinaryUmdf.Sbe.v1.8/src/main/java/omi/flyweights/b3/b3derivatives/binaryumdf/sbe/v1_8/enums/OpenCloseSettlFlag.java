package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.enums;

/**
 * openCloseSettlFlag
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OpenCloseSettlFlag {

    /**
     * Daily settlement entry.
     */
    DAILY((short) 0),

    /**
     * Session settlement entry.
     */
    SESSION((short) 1),

    /**
     * Expected entry (preliminary price).
     */
    EXPECTED_ENTRY((short) 3),

    /**
     * Entry from previous business day.
     */
    ENTRY_FROM_PREVIOUS_BUSINESS_DAY((short) 4),

    /**
     * Theoretical Price.
     */
    THEORETICAL_PRICE((short) 5);

    private static final OpenCloseSettlFlag[] BY_WIRE = new OpenCloseSettlFlag[256];

    static {
        for (OpenCloseSettlFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OpenCloseSettlFlag(short wire) {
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
    public static OpenCloseSettlFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
