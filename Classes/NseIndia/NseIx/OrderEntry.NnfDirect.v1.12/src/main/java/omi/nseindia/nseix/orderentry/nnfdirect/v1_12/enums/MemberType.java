package omi.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

import java.util.Optional;

/**
 * Type of the trading member
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MemberType {

    /**
     * Trading Member Only
     */
    TRADING_MEMBER_ONLY((short) 1, "Trading Member Only"),

    /**
     * Trading And Clearing Member
     */
    TRADING_AND_CLEARING_MEMBER((short) 2, "Trading And Clearing Member"),

    /**
     * Clearing Member Only
     */
    CLEARING_MEMBER_ONLY((short) 3, "Clearing Member Only"),

    /**
     * Professional Clearing Member And Trading Member
     */
    PROFESSIONAL_CLEARING_MEMBER_AND_TRADING_MEMBER((short) 4, "Professional Clearing Member And Trading Member");

    private final short wire;

    private final String description;

    MemberType(short wire, String description) {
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
    public static Optional<MemberType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(TRADING_MEMBER_ONLY);
            case 2 -> Optional.of(TRADING_AND_CLEARING_MEMBER);
            case 3 -> Optional.of(CLEARING_MEMBER_ONLY);
            case 4 -> Optional.of(PROFESSIONAL_CLEARING_MEMBER_AND_TRADING_MEMBER);
            default -> Optional.empty();
        };
    }
}
