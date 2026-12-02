package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums;

/**
 * openCloseSettlFlag
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OpenCloseSettlFlagOptional {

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
    THEORETICAL_PRICE((short) 5),

    /**
     * openCloseSettlFlag
     */
    NO_VALUE((short) 255);

    private static final OpenCloseSettlFlagOptional[] BY_WIRE = new OpenCloseSettlFlagOptional[256];

    static {
        for (OpenCloseSettlFlagOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OpenCloseSettlFlagOptional(short wire) {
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
    public static OpenCloseSettlFlagOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
