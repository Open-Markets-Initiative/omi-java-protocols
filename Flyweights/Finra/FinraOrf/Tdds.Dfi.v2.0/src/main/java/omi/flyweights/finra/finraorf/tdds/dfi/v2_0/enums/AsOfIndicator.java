package omi.flyweights.finra.finraorf.tdds.dfi.v2_0.enums;

/**
 * This field will be populated if the transaction being reported is an As/Of trade, Reversal, Cancel or Correction from a prior business day
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AsOfIndicator {

    /**
     * As-Of
     */
    AS_OF('A'),

    /**
     * Reversal
     */
    REVERSAL('R'),

    /**
     * Current Day transaction
     */
    CURRENT_DAY_TRANSACTION(' ');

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
