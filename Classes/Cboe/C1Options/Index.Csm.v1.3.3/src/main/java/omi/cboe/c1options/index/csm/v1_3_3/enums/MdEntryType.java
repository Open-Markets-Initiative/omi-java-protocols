package omi.cboe.c1options.index.csm.v1_3_3.enums;

import java.util.Optional;

/**
 * Entry Type. See table: 10 – MD Entry Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MdEntryType {

    /**
     * Bid
     */
    BID('0', "Bid"),

    /**
     * Ask
     */
    ASK('1', "Ask"),

    /**
     * Index Value (Used only in Index Value messages)
     */
    INDEX_VALUE('3', "Index Value (Used only in Index Value messages)");

    private final char wire;

    private final String description;

    MdEntryType(char wire, String description) {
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
    public static Optional<MdEntryType> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(BID);
            case '1' -> Optional.of(ASK);
            case '3' -> Optional.of(INDEX_VALUE);
            default -> Optional.empty();
        };
    }
}
