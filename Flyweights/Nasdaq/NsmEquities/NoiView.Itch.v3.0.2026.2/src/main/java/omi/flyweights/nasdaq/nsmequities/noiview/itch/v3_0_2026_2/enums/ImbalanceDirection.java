package omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.enums;

/**
 * Market side of the imbalance
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ImbalanceDirection {

    /**
     * Buy Imbalance
     */
    BUY_IMBALANCE('B'),

    /**
     * Sell Imbalance
     */
    SELL_IMBALANCE('S'),

    /**
     * No Imbalance
     */
    NO_IMBALANCE('N'),

    /**
     * Insufficient Orders To Calculate
     */
    INSUFFICIENT_ORDERS_TO_CALCULATE('O'),

    /**
     * Paused
     */
    PAUSED('P');

    private static final ImbalanceDirection[] BY_WIRE = new ImbalanceDirection[256];

    static {
        for (ImbalanceDirection value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ImbalanceDirection(char wire) {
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
    public static ImbalanceDirection get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
