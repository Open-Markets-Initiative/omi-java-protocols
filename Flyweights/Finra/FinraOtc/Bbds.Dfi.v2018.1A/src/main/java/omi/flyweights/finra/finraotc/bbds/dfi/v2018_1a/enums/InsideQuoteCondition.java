package omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums;

/**
 * This Function field denotes if the original trade report is being cancelled or was reported in error
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InsideQuoteCondition {

    /**
     * Open
     */
    OPEN('O'),

    /**
     * Closed
     */
    CLOSED('C');

    private static final InsideQuoteCondition[] BY_WIRE = new InsideQuoteCondition[256];

    static {
        for (InsideQuoteCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InsideQuoteCondition(char wire) {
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
    public static InsideQuoteCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
