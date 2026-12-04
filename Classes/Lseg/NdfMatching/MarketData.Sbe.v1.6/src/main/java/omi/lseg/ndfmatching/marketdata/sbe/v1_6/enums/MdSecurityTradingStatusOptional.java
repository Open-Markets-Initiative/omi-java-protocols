package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * MDSecurityTradingStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdSecurityTradingStatusOptional {

    /**
     * Halt
     */
    HALT((short) 2, "Halt"),

    /**
     * Regular_Trading
     */
    REGULAR_TRADING((short) 17, "Regular_Trading"),

    /**
     * Post_Close
     */
    POST_CLOSE((short) 26, "Post_Close"),

    /**
     * Pre_Trading
     */
    PRE_TRADING((short) 100, "Pre_Trading"),

    /**
     * Pause
     */
    PAUSE((short) 111, "Pause"),

    /**
     * No_Active_Session
     */
    NO_ACTIVE_SESSION((short) 199, "No_Active_Session"),

    /**
     * MDSecurityTradingStatus
     */
    NO_VALUE((short) 255, "MDSecurityTradingStatus");

    private final short wire;

    private final String description;

    MdSecurityTradingStatusOptional(short wire, String description) {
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
    public static Optional<MdSecurityTradingStatusOptional> fromWire(short wire) {
        return switch (wire) {
            case 2 -> Optional.of(HALT);
            case 17 -> Optional.of(REGULAR_TRADING);
            case 26 -> Optional.of(POST_CLOSE);
            case 100 -> Optional.of(PRE_TRADING);
            case 111 -> Optional.of(PAUSE);
            case 199 -> Optional.of(NO_ACTIVE_SESSION);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
