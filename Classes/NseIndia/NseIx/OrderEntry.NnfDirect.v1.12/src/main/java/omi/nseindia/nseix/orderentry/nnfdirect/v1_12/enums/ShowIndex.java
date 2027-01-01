package omi.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

import java.util.Optional;

/**
 * Set to T for the Trim-NNF protocol, the only protocol the direct interface supports
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShowIndex {

    /**
     * Trim-NNF protocol
     */
    TRIM_NNF_PROTOCOL('T', "Trim-NNF protocol");

    private final char wire;

    private final String description;

    ShowIndex(char wire, String description) {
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
    public static Optional<ShowIndex> fromWire(char wire) {
        return wire == 'T' ? Optional.of(TRIM_NNF_PROTOCOL) : Optional.empty();
    }
}
