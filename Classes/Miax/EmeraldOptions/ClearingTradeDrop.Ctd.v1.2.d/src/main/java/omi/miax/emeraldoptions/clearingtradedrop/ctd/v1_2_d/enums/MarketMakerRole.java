package omi.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_d.enums;

import java.util.Optional;

/**
 * Pertains to this side.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketMakerRole {

    /**
     * Plmm
     */
    PLMM('P', "Plmm"),

    /**
     * Lmm
     */
    LMM('L', "Lmm"),

    /**
     * Rmm
     */
    RMM('R', "Rmm"),

    /**
     * UMM (Unassigned MM for this Underlying)
     */
    UMM('U', "UMM (Unassigned MM for this Underlying)"),

    /**
     * ‘ ‘ (space) = other
     */
    OTHER(' ', "\u2018 \u2018 (space) = other");

    private final char wire;

    private final String description;

    MarketMakerRole(char wire, String description) {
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
    public static Optional<MarketMakerRole> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(PLMM);
            case 'L' -> Optional.of(LMM);
            case 'R' -> Optional.of(RMM);
            case 'U' -> Optional.of(UMM);
            case ' ' -> Optional.of(OTHER);
            default -> Optional.empty();
        };
    }
}
