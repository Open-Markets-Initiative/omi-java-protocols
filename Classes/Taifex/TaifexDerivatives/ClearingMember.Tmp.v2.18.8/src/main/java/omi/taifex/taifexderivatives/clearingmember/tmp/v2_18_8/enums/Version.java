package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

import java.util.Optional;

/**
 * Version, indicating the message version, with 1 denoting the use of the new FLEX message.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Version {

    /**
     * Regular Trading
     */
    REGULAR_TRADING((short) 0, "Regular Trading"),

    /**
     * Regular Trading And Flex Trading
     */
    REGULAR_TRADING_AND_FLEX_TRADING((short) 1, "Regular Trading And Flex Trading");

    private final short wire;

    private final String description;

    Version(short wire, String description) {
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
    public static Optional<Version> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(REGULAR_TRADING);
            case 1 -> Optional.of(REGULAR_TRADING_AND_FLEX_TRADING);
            default -> Optional.empty();
        };
    }
}
