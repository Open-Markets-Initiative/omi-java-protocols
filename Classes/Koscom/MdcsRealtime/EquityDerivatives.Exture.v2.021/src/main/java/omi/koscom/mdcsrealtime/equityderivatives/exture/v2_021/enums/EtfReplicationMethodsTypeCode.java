package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * ETF's underlying assets replication methods type code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EtfReplicationMethodsTypeCode {

    /**
     * Physical Passive
     */
    PHYSICAL_PASSIVE('P', "Physical Passive"),

    /**
     * Synthetic Passive
     */
    SYNTHETIC_PASSIVE('S', "Synthetic Passive"),

    /**
     * Physical Active
     */
    PHYSICAL_ACTIVE('A', "Physical Active"),

    /**
     * Synthetic Active
     */
    SYNTHETIC_ACTIVE('T', "Synthetic Active"),

    /**
     * N/A(POF Listed Class)
     */
    POF_LISTED_CLASS('N', "N/A(POF Listed Class)");

    private final char wire;

    private final String description;

    EtfReplicationMethodsTypeCode(char wire, String description) {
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
    public static Optional<EtfReplicationMethodsTypeCode> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(PHYSICAL_PASSIVE);
            case 'S' -> Optional.of(SYNTHETIC_PASSIVE);
            case 'A' -> Optional.of(PHYSICAL_ACTIVE);
            case 'T' -> Optional.of(SYNTHETIC_ACTIVE);
            case 'N' -> Optional.of(POF_LISTED_CLASS);
            default -> Optional.empty();
        };
    }
}
