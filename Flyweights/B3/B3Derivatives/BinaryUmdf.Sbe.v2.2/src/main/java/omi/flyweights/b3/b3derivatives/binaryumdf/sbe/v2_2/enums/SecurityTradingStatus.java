package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_2.enums;

/**
 * securityTradingStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityTradingStatus {

    /**
     * Trading Halt (Pause).
     */
    PAUSE((short) 2),

    /**
     * No-Open (Close).
     */
    CLOSE((short) 4),

    /**
     * Ready To Trade (Open).
     */
    OPEN((short) 17),

    /**
     * Not Available For Trading (Forbidden).
     */
    FORBIDDEN((short) 18),

    /**
     * Unknown Or Invalid.
     */
    UNKNOWN_OR_INVALID((short) 20),

    /**
     * Pre Open (Reserved).
     */
    RESERVED((short) 21),

    /**
     * Final Closing Call.
     */
    FINAL_CLOSING_CALL((short) 101);

    private static final SecurityTradingStatus[] BY_WIRE = new SecurityTradingStatus[256];

    static {
        for (SecurityTradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityTradingStatus(short wire) {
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
    public static SecurityTradingStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
