package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * The trading board under which the instrument is being traded
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BoardId {

    /**
     * Main Board
     */
    MAIN_BOARD('M'),

    /**
     * Odd Lot Board
     */
    ODD_LOT_BOARD('O'),

    /**
     * Pre-Agreed Board
     */
    PRE_AGREED_BOARD('B'),

    /**
     * Special Terms (with the Hit and Take Method) Board
     */
    SPECIAL_TERMS_BOARD('S'),

    /**
     * Forced Sales (with the Hit and Take Method) Board
     */
    FORCED_SALES_BOARD('F');

    private static final BoardId[] BY_WIRE = new BoardId[256];

    static {
        for (BoardId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BoardId(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static BoardId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
