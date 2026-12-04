package omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.enums;

/**
 * The type of non-display order on the book being matched.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BuySellIndicator {

    /**
     * The non display order on the book being matched is a buy order
     */
    BUY_ORDER('B'),

    /**
     * The non display order on the book being matched is a sell order
     */
    SELL_ORDER('S');

    private static final BuySellIndicator[] BY_WIRE = new BuySellIndicator[256];

    static {
        for (BuySellIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BuySellIndicator(char wire) {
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
    public static BuySellIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
