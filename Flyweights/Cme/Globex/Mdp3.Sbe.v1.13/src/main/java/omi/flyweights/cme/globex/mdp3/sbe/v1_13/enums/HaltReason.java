package omi.flyweights.cme.globex.mdp3.sbe.v1_13.enums;

/**
 * Identifies the reason for the status change
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum HaltReason {

    /**
     * Group Schedule
     */
    GROUP_SCHEDULE((short) 0),

    /**
     * Surveillance Intervention
     */
    SURVEILLANCE_INTERVENTION((short) 1),

    /**
     * Market Event
     */
    MARKET_EVENT((short) 2),

    /**
     * Instrument Activation
     */
    INSTRUMENT_ACTIVATION((short) 3),

    /**
     * Instrument Expiration
     */
    INSTRUMENT_EXPIRATION((short) 4),

    /**
     * Unknown
     */
    UNKNOWN((short) 5),

    /**
     * Recovery In Process
     */
    RECOVERY_IN_PROCESS((short) 6),

    /**
     * Trade Date Roll
     */
    TRADE_DATE_ROLL((short) 7);

    private static final HaltReason[] BY_WIRE = new HaltReason[256];

    static {
        for (HaltReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    HaltReason(short wire) {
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
    public static HaltReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
