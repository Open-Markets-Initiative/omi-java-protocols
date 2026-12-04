package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Cancel Reason for emitting the NP:Cancellation of All Quotes Notice message: A = Cancelled by Trader C = Cancelled by Circuit Breaker G = Cancelled by Supervisor I = Eliminated by Disconnection M = Cancelled by MOD N = BQM - Maximum Delta Volume has been reached P = BQM - Maximum Number of Trades has been reached R = BQM - Maximum Value has been reached S = Cancelled by System T= BQM - Maximum Volume has been reached V = BQM - Maximum Delta Value has been reached W = Cancel Pending
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * Cancelled By Trader
     */
    CANCELLED_BY_TRADER('A'),

    /**
     * Cancelled By Circuit Breaker
     */
    CANCELLED_BY_CIRCUIT_BREAKER('C'),

    /**
     * Cancelled By Supervisor
     */
    CANCELLED_BY_SUPERVISOR('G'),

    /**
     * Eliminated By Disconnection
     */
    ELIMINATED_BY_DISCONNECTION('I'),

    /**
     * Cancelled By Mod
     */
    CANCELLED_BY_MOD('M'),

    /**
     * Bqm Maximum Delta Volume Has Been Reached
     */
    BQM_MAXIMUM_DELTA_VOLUME_HAS_BEEN_REACHED('N'),

    /**
     * Bqm Maximum Number Of Trades Has Been Reached
     */
    BQM_MAXIMUM_NUMBER_OF_TRADES_HAS_BEEN_REACHED('P'),

    /**
     * Bqm Maximum Value Has Been Reached
     */
    BQM_MAXIMUM_VALUE_HAS_BEEN_REACHED('R'),

    /**
     * Cancelled By System
     */
    CANCELLED_BY_SYSTEM('S'),

    /**
     * Bqm Maximum Volume Has Been Reached
     */
    BQM_MAXIMUM_VOLUME_HAS_BEEN_REACHED('T'),

    /**
     * Bqm Maximum Delta Value Has Been Reached
     */
    BQM_MAXIMUM_DELTA_VALUE_HAS_BEEN_REACHED('V'),

    /**
     * Cancel Pending
     */
    CANCEL_PENDING('W');

    private static final CancelReason[] BY_WIRE = new CancelReason[256];

    static {
        for (CancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelReason(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static CancelReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
