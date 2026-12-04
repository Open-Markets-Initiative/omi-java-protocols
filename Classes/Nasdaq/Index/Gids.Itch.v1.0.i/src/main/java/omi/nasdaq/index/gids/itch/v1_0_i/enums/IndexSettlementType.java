package omi.nasdaq.index.gids.itch.v1_0_i.enums;

import java.util.Optional;

/**
 * Denotes the Index Settlement Type. Populated for Index Settlement Symbols only.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IndexSettlementType {

    /**
     * Not Specified
     */
    NOT_SPECIFIED(' ', "Not Specified"),

    /**
     * Instrument settles at the open
     */
    SETTLES_AT_THE_OPEN('O', "Instrument settles at the open"),

    /**
     * Instrument settles at the close
     */
    SETTLES_AT_THE_CLOSE('C', "Instrument settles at the close"),

    /**
     * Instrument settles at mid day
     */
    SETTLES_AT_MID_DAY('M', "Instrument settles at mid day");

    private final char wire;

    private final String description;

    IndexSettlementType(char wire, String description) {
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
    public static Optional<IndexSettlementType> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NOT_SPECIFIED);
            case 'O' -> Optional.of(SETTLES_AT_THE_OPEN);
            case 'C' -> Optional.of(SETTLES_AT_THE_CLOSE);
            case 'M' -> Optional.of(SETTLES_AT_MID_DAY);
            default -> Optional.empty();
        };
    }
}
