package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * MDHaltReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdHaltReason {

    /**
     * News_Pending
     */
    NEWS_PENDING((short) 4, "News_Pending"),

    /**
     * Other
     */
    OTHER((short) 100, "Other"),

    /**
     * Circuit_Breaker
     */
    CIRCUIT_BREAKER((short) 101, "Circuit_Breaker"),

    /**
     * Fast_Market
     */
    FAST_MARKET((short) 102, "Fast_Market"),

    /**
     * System_Problem
     */
    SYSTEM_PROBLEM((short) 103, "System_Problem"),

    /**
     * Instrument_Status_Change
     */
    INSTRUMENT_STATUS_CHANGE((short) 104, "Instrument_Status_Change"),

    /**
     * System_Failure
     */
    SYSTEM_FAILURE((short) 105, "System_Failure"),

    /**
     * Invalid_Instrument_Setup
     */
    INVALID_INSTRUMENT_SETUP((short) 106, "Invalid_Instrument_Setup"),

    /**
     * Clearing_Halt
     */
    CLEARING_HALT((short) 107, "Clearing_Halt"),

    /**
     * MDHaltReason
     */
    NO_VALUE((short) 255, "MDHaltReason");

    private final short wire;

    private final String description;

    MdHaltReason(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<MdHaltReason> fromWire(short wire) {
        return switch (wire) {
            case 4 -> Optional.of(NEWS_PENDING);
            case 100 -> Optional.of(OTHER);
            case 101 -> Optional.of(CIRCUIT_BREAKER);
            case 102 -> Optional.of(FAST_MARKET);
            case 103 -> Optional.of(SYSTEM_PROBLEM);
            case 104 -> Optional.of(INSTRUMENT_STATUS_CHANGE);
            case 105 -> Optional.of(SYSTEM_FAILURE);
            case 106 -> Optional.of(INVALID_INSTRUMENT_SETUP);
            case 107 -> Optional.of(CLEARING_HALT);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
