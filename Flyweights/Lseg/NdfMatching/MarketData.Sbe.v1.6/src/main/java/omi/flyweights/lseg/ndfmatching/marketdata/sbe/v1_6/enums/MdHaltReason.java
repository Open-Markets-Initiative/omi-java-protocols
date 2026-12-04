package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * MDHaltReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdHaltReason {

    /**
     * News_Pending
     */
    NEWS_PENDING((short) 4),

    /**
     * Other
     */
    OTHER((short) 100),

    /**
     * Circuit_Breaker
     */
    CIRCUIT_BREAKER((short) 101),

    /**
     * Fast_Market
     */
    FAST_MARKET((short) 102),

    /**
     * System_Problem
     */
    SYSTEM_PROBLEM((short) 103),

    /**
     * Instrument_Status_Change
     */
    INSTRUMENT_STATUS_CHANGE((short) 104),

    /**
     * System_Failure
     */
    SYSTEM_FAILURE((short) 105),

    /**
     * Invalid_Instrument_Setup
     */
    INVALID_INSTRUMENT_SETUP((short) 106),

    /**
     * Clearing_Halt
     */
    CLEARING_HALT((short) 107),

    /**
     * MDHaltReason
     */
    NO_VALUE((short) 255);

    private static final MdHaltReason[] BY_WIRE = new MdHaltReason[256];

    static {
        for (MdHaltReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MdHaltReason(short wire) {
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
    public static MdHaltReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
