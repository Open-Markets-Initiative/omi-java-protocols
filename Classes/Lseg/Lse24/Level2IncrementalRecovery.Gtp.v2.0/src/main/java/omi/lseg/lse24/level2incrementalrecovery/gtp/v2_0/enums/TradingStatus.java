package omi.lseg.lse24.level2incrementalrecovery.gtp.v2_0.enums;

import java.util.Optional;

/**
 * Current Trading status of the Instrument. Populated only when the message is sent at the end of individual order book snapshots during a trading session.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Halt
     */
    HALT('H', "Halt"),

    /**
     * Halt Matching Partition Suspended
     */
    HALT_MATCHING_PARTITION_SUSPENDED('J', "Halt Matching Partition Suspended"),

    /**
     * Halt System Suspended
     */
    HALT_SYSTEM_SUSPENDED('K', "Halt System Suspended"),

    /**
     * Regular Trading
     */
    REGULAR_TRADING('T', "Regular Trading"),

    /**
     * Halt Regulatory
     */
    HALT_REGULATORY('P', "Halt Regulatory"),

    /**
     * Post Close
     */
    POST_CLOSE('b', "Post Close"),

    /**
     * Closed
     */
    CLOSED('c', "Closed"),

    /**
     * Pre Mandatory
     */
    PRE_MANDATORY('m', "Pre Mandatory"),

    /**
     * Inactive
     */
    INACTIVE('1', "Inactive"),

    /**
     * Suspended
     */
    SUSPENDED('2', "Suspended"),

    /**
     * No Active Session
     */
    NO_ACTIVE_SESSION('w', "No Active Session"),

    /**
     * End Of Post Close
     */
    END_OF_POST_CLOSE('x', "End Of Post Close");

    private final char wire;

    private final String description;

    TradingStatus(char wire, String description) {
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
    public static Optional<TradingStatus> fromWire(char wire) {
        return switch (wire) {
            case 'H' -> Optional.of(HALT);
            case 'J' -> Optional.of(HALT_MATCHING_PARTITION_SUSPENDED);
            case 'K' -> Optional.of(HALT_SYSTEM_SUSPENDED);
            case 'T' -> Optional.of(REGULAR_TRADING);
            case 'P' -> Optional.of(HALT_REGULATORY);
            case 'b' -> Optional.of(POST_CLOSE);
            case 'c' -> Optional.of(CLOSED);
            case 'm' -> Optional.of(PRE_MANDATORY);
            case '1' -> Optional.of(INACTIVE);
            case '2' -> Optional.of(SUSPENDED);
            case 'w' -> Optional.of(NO_ACTIVE_SESSION);
            case 'x' -> Optional.of(END_OF_POST_CLOSE);
            default -> Optional.empty();
        };
    }
}
