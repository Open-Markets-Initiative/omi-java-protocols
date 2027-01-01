package omi.flyweights.eurex.t7.xti.fbe.v15_0.enums;

/**
 * Defines the EventType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EventType {

    /**
     * Redemption
     */
    REDEMPTION((short) 26),

    /**
     * Delisting
     */
    DELISTING((short) 100),

    /**
     * Instrument assignment added
     */
    INSTRUMENT_ASSIGNMENT_ADDED((short) 104),

    /**
     * Instrument assignment removed
     */
    INSTRUMENT_ASSIGNMENT_REMOVED((short) 105),

    /**
     * Instrument state Closed
     */
    CLOSED((short) 106),

    /**
     * Instrument state Restricted
     */
    RESTRICTED((short) 107),

    /**
     * Instrument state Book
     */
    BOOK((short) 108),

    /**
     * Instrument state Continuous
     */
    CONTINUOUS((short) 109),

    /**
     * Instrument state Auction
     */
    AUCTION((short) 110),

    /**
     * Instrument state Freeze
     */
    FREEZE((short) 111),

    /**
     * Cancel instrument state Freeze
     */
    CANCEL_FREEZE((short) 112),

    /**
     * Instrument state Pre Call
     */
    PRE_CALL((short) 113),

    /**
     * End of Restatement
     */
    END_OF_RESTATEMENT((short) 114),

    /**
     * Instrument state Suspend
     */
    SUSPEND((short) 116),

    /**
     * Unsuspend Instrument
     */
    UNSUSPEND((short) 117),

    /**
     * Knocked-out
     */
    KNOCKED_OUT((short) 118),

    /**
     * Knocked-out revoked
     */
    KNOCKED_OUT_REVOKED((short) 119),

    /**
     * Knocked-out and suspended
     */
    KNOCKED_OUT_AND_SUSPENDED((short) 120),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final EventType[] BY_WIRE = new EventType[256];

    static {
        for (EventType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EventType(short wire) {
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
    public static EventType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
