package omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.enums;

import java.util.Optional;

/**
 * Flag identifying whether the security is included in the index. '0' securities are included in the ETF but not in the Index; '1' securities are included in the Index.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IndexConstituent {

    /**
     * Included In Etf Not In Index
     */
    INCLUDED_IN_ETF_NOT_IN_INDEX('0', "Included In Etf Not In Index"),

    /**
     * Included In Index
     */
    INCLUDED_IN_INDEX('1', "Included In Index");

    private final char wire;

    private final String description;

    IndexConstituent(char wire, String description) {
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
    public static Optional<IndexConstituent> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(INCLUDED_IN_ETF_NOT_IN_INDEX);
            case '1' -> Optional.of(INCLUDED_IN_INDEX);
            default -> Optional.empty();
        };
    }
}
