package omi.athex.athexderivatives.realtime.ids.v5_2.enums;

import java.util.Optional;

/**
 * The trading board under which the instrument is being traded
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BoardId {

    /**
     * Main Board
     */
    MAIN_BOARD('M', "Main Board"),

    /**
     * Odd Lot Board
     */
    ODD_LOT_BOARD('O', "Odd Lot Board"),

    /**
     * Pre-Agreed Board
     */
    PRE_AGREED_BOARD('B', "Pre-Agreed Board"),

    /**
     * Special Terms (with the Hit and Take Method) Board
     */
    SPECIAL_TERMS_BOARD('S', "Special Terms (with the Hit and Take Method) Board"),

    /**
     * Forced Sales (with the Hit and Take Method) Board
     */
    FORCED_SALES_BOARD('F', "Forced Sales (with the Hit and Take Method) Board");

    private final char wire;

    private final String description;

    BoardId(char wire, String description) {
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
    public static Optional<BoardId> fromWire(char wire) {
        return switch (wire) {
            case 'M' -> Optional.of(MAIN_BOARD);
            case 'O' -> Optional.of(ODD_LOT_BOARD);
            case 'B' -> Optional.of(PRE_AGREED_BOARD);
            case 'S' -> Optional.of(SPECIAL_TERMS_BOARD);
            case 'F' -> Optional.of(FORCED_SALES_BOARD);
            default -> Optional.empty();
        };
    }
}
