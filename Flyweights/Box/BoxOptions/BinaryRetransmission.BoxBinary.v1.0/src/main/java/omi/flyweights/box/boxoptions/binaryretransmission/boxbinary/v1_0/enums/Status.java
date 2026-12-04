package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

/**
 * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Status {

    /**
     * Initial
     */
    INITIAL((short) 0),

    /**
     * Pre Opening
     */
    PRE_OPENING((short) 1),

    /**
     * Opening
     */
    OPENING((short) 2),

    /**
     * Normal Trading
     */
    NORMAL_TRADING((short) 3),

    /**
     * Forbidden
     */
    FORBIDDEN((short) 4),

    /**
     * Trading Halted
     */
    TRADING_HALTED((short) 5),

    /**
     * Reserved
     */
    RESERVED((short) 6),

    /**
     * Suspended
     */
    SUSPENDED((short) 7),

    /**
     * Surveillance Intervention
     */
    SURVEILLANCE_INTERVENTION((short) 8),

    /**
     * Closed
     */
    CLOSED((short) 9);

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Status(short wire) {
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
    public static Status get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
