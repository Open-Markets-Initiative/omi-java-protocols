package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

import java.util.Optional;

/**
 * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Status {

    /**
     * Initial
     */
    INITIAL((short) 0, "Initial"),

    /**
     * Pre Opening
     */
    PRE_OPENING((short) 1, "Pre Opening"),

    /**
     * Opening
     */
    OPENING((short) 2, "Opening"),

    /**
     * Normal Trading
     */
    NORMAL_TRADING((short) 3, "Normal Trading"),

    /**
     * Forbidden
     */
    FORBIDDEN((short) 4, "Forbidden"),

    /**
     * Trading Halted
     */
    TRADING_HALTED((short) 5, "Trading Halted"),

    /**
     * Reserved
     */
    RESERVED((short) 6, "Reserved"),

    /**
     * Suspended
     */
    SUSPENDED((short) 7, "Suspended"),

    /**
     * Surveillance Intervention
     */
    SURVEILLANCE_INTERVENTION((short) 8, "Surveillance Intervention"),

    /**
     * Closed
     */
    CLOSED((short) 9, "Closed");

    private final short wire;

    private final String description;

    Status(short wire, String description) {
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
    public static Optional<Status> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(INITIAL);
            case 1 -> Optional.of(PRE_OPENING);
            case 2 -> Optional.of(OPENING);
            case 3 -> Optional.of(NORMAL_TRADING);
            case 4 -> Optional.of(FORBIDDEN);
            case 5 -> Optional.of(TRADING_HALTED);
            case 6 -> Optional.of(RESERVED);
            case 7 -> Optional.of(SUSPENDED);
            case 8 -> Optional.of(SURVEILLANCE_INTERVENTION);
            case 9 -> Optional.of(CLOSED);
            default -> Optional.empty();
        };
    }
}
