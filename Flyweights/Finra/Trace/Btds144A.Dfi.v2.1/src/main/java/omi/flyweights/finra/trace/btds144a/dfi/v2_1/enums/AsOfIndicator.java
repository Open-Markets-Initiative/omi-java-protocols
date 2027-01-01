package omi.flyweights.finra.trace.btds144a.dfi.v2_1.enums;

/**
 * Populated if the transaction being reported is an As/Of trade, Reversal, Cancel or Correction from a prior business day
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AsOfIndicator {

    /**
     * As Of Trade
     */
    AS_OF_TRADE('A'),

    /**
     * Reversal
     */
    REVERSAL('R'),

    /**
     * Current Day Trade
     */
    CURRENT_DAY_TRADE(' ');

    private static final AsOfIndicator[] BY_WIRE = new AsOfIndicator[256];

    static {
        for (AsOfIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AsOfIndicator(char wire) {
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
    public static AsOfIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
