package omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums;

import java.util.Optional;

/**
 * Give up flag, carried on the give up confirmations and blank otherwise
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GiveupFlag {

    /**
     * Give Up Approved
     */
    GIVE_UP_APPROVED('A', "Give Up Approved");

    private final char wire;

    private final String description;

    GiveupFlag(char wire, String description) {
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
    public static Optional<GiveupFlag> fromWire(char wire) {
        return wire == 'A' ? Optional.of(GIVE_UP_APPROVED) : Optional.empty();
    }
}
