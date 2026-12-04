package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Cancel Reason for emitting the NP:Cancellation of All Quotes Notice message: A = Cancelled by Trader C = Cancelled by Circuit Breaker G = Cancelled by Supervisor I = Eliminated by Disconnection M = Cancelled by MOD N = BQM - Maximum Delta Volume has been reached P = BQM - Maximum Number of Trades has been reached R = BQM - Maximum Value has been reached S = Cancelled by System T= BQM - Maximum Volume has been reached V = BQM - Maximum Delta Value has been reached W = Cancel Pending
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * Cancelled By Trader
     */
    CANCELLED_BY_TRADER('A', "Cancelled By Trader"),

    /**
     * Cancelled By Circuit Breaker
     */
    CANCELLED_BY_CIRCUIT_BREAKER('C', "Cancelled By Circuit Breaker"),

    /**
     * Cancelled By Supervisor
     */
    CANCELLED_BY_SUPERVISOR('G', "Cancelled By Supervisor"),

    /**
     * Eliminated By Disconnection
     */
    ELIMINATED_BY_DISCONNECTION('I', "Eliminated By Disconnection"),

    /**
     * Cancelled By Mod
     */
    CANCELLED_BY_MOD('M', "Cancelled By Mod"),

    /**
     * Bqm Maximum Delta Volume Has Been Reached
     */
    BQM_MAXIMUM_DELTA_VOLUME_HAS_BEEN_REACHED('N', "Bqm Maximum Delta Volume Has Been Reached"),

    /**
     * Bqm Maximum Number Of Trades Has Been Reached
     */
    BQM_MAXIMUM_NUMBER_OF_TRADES_HAS_BEEN_REACHED('P', "Bqm Maximum Number Of Trades Has Been Reached"),

    /**
     * Bqm Maximum Value Has Been Reached
     */
    BQM_MAXIMUM_VALUE_HAS_BEEN_REACHED('R', "Bqm Maximum Value Has Been Reached"),

    /**
     * Cancelled By System
     */
    CANCELLED_BY_SYSTEM('S', "Cancelled By System"),

    /**
     * Bqm Maximum Volume Has Been Reached
     */
    BQM_MAXIMUM_VOLUME_HAS_BEEN_REACHED('T', "Bqm Maximum Volume Has Been Reached"),

    /**
     * Bqm Maximum Delta Value Has Been Reached
     */
    BQM_MAXIMUM_DELTA_VALUE_HAS_BEEN_REACHED('V', "Bqm Maximum Delta Value Has Been Reached"),

    /**
     * Cancel Pending
     */
    CANCEL_PENDING('W', "Cancel Pending");

    private final char wire;

    private final String description;

    CancelReason(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<CancelReason> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(CANCELLED_BY_TRADER);
            case 'C' -> Optional.of(CANCELLED_BY_CIRCUIT_BREAKER);
            case 'G' -> Optional.of(CANCELLED_BY_SUPERVISOR);
            case 'I' -> Optional.of(ELIMINATED_BY_DISCONNECTION);
            case 'M' -> Optional.of(CANCELLED_BY_MOD);
            case 'N' -> Optional.of(BQM_MAXIMUM_DELTA_VOLUME_HAS_BEEN_REACHED);
            case 'P' -> Optional.of(BQM_MAXIMUM_NUMBER_OF_TRADES_HAS_BEEN_REACHED);
            case 'R' -> Optional.of(BQM_MAXIMUM_VALUE_HAS_BEEN_REACHED);
            case 'S' -> Optional.of(CANCELLED_BY_SYSTEM);
            case 'T' -> Optional.of(BQM_MAXIMUM_VOLUME_HAS_BEEN_REACHED);
            case 'V' -> Optional.of(BQM_MAXIMUM_DELTA_VALUE_HAS_BEEN_REACHED);
            case 'W' -> Optional.of(CANCEL_PENDING);
            default -> Optional.empty();
        };
    }
}
