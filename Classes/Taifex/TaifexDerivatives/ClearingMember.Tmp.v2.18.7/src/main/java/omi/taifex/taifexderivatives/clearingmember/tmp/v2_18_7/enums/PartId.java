package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums;

import java.util.Optional;

/**
 * Partition ID, referring to Section 3.6.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PartId {

    /**
     * Flex Options Regular Market Hours
     */
    FLEX_OPTIONS_REGULAR_MARKET_HOURS((short) 102, "Flex Options Regular Market Hours"),

    /**
     * Flex Futures Regular Market Hours
     */
    FLEX_FUTURES_REGULAR_MARKET_HOURS((short) 202, "Flex Futures Regular Market Hours");

    private final short wire;

    private final String description;

    PartId(short wire, String description) {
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
    public static Optional<PartId> fromWire(short wire) {
        return switch (wire) {
            case 102 -> Optional.of(FLEX_OPTIONS_REGULAR_MARKET_HOURS);
            case 202 -> Optional.of(FLEX_FUTURES_REGULAR_MARKET_HOURS);
            default -> Optional.empty();
        };
    }
}
