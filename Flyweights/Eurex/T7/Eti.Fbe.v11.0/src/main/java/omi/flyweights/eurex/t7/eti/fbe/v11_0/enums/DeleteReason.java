package omi.flyweights.eurex.t7.eti.fbe.v11_0.enums;

/**
 * Defines the DeleteReason values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DeleteReason {

    /**
     * Deletion via the TES Delete Request
     */
    NO_SPECIAL_REASON((short) 100),

    /**
     * Automatic deletion due to TES Activity State Change
     */
    TAS_CHANGE((short) 101),

    /**
     * Automatic deletion due to instrument expiration
     */
    INTRADAY_EXPIRATION((short) 102),

    /**
     * Deletion caused by Clearing/Risk stop
     */
    RISK_EVENT((short) 103),

    /**
     * Deletion caused by Trading stop
     */
    STOP_TRADING((short) 104),

    /**
     * Deletion of Instrument
     */
    INSTRUMENT_DELETION((short) 105),

    /**
     * Suspension of Instrument
     */
    INSTRUMENT_SUSPENSION((short) 106),

    /**
     * Deletion caused by a pre-trade risk event
     */
    PRE_TRADE_RISK_EVENT((short) 107),

    /**
     * Basket amendment cancelled
     */
    AMENDMENT_RESET((short) 108),

    /**
     * Amendment cancelled by user action
     */
    AMENDMENT_USER_CANCELLED((short) 109),

    /**
     * Compression cancelled by service provider
     */
    COMPRESSION_CANCELLED_BY_USER((short) 110),

    /**
     * Compression cancelled by system
     */
    COMPRESSION_CANCELLED_BY_SYSTEM((short) 111),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final DeleteReason[] BY_WIRE = new DeleteReason[256];

    static {
        for (DeleteReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DeleteReason(short wire) {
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
    public static DeleteReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
