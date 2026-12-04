package omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.enums;

import java.util.Optional;

/**
 * An Indicator For Bypass Crosses Which Can Be Printed Outside Of The Protected Nbbo And Are Not Subject To Cross Interference
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Bypass {

    /**
     * The Order Is A Bypass
     */
    THE_ORDER_IS_A_BYPASS('Y', "The Order Is A Bypass"),

    /**
     * The Order Is Not A Bypass
     */
    THE_ORDER_IS_NOT_A_BYPASS('N', "The Order Is Not A Bypass");

    private final char wire;

    private final String description;

    Bypass(char wire, String description) {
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
    public static Optional<Bypass> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(THE_ORDER_IS_A_BYPASS);
            case 'N' -> Optional.of(THE_ORDER_IS_NOT_A_BYPASS);
            default -> Optional.empty();
        };
    }
}
