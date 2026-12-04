package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_87.enums;

/**
 * N = Normal, C = Closing Only.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SymbolCondition {

    /**
     * Normal
     */
    NORMAL('N'),

    /**
     * Closing Only
     */
    CLOSING_ONLY('C');

    private static final SymbolCondition[] BY_WIRE = new SymbolCondition[256];

    static {
        for (SymbolCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SymbolCondition(char wire) {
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
    public static SymbolCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
