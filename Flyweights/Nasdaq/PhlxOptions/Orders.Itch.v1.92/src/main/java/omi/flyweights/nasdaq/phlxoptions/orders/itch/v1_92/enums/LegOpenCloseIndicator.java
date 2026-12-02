package omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.enums;

/**
 * Indicates whether this Order opens or closes a position for leg:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegOpenCloseIndicator {

    /**
     * Opens position
     */
    OPENS_POSITION('O'),

    /**
     * Closes position
     */
    CLOSES_POSITION('C'),

    /**
     * Stock Leg
     */
    STOCK_LEG(' ');

    private static final LegOpenCloseIndicator[] BY_WIRE = new LegOpenCloseIndicator[256];

    static {
        for (LegOpenCloseIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegOpenCloseIndicator(char wire) {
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
    public static LegOpenCloseIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
