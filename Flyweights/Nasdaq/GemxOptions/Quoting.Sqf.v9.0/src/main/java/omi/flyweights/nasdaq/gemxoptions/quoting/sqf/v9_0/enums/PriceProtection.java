package omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums;

/**
 * L=Local Market, N=National Market
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceProtection {

    /**
     * Local Market
     */
    LOCAL('L'),

    /**
     * National Market
     */
    NATIONAL('N');

    private static final PriceProtection[] BY_WIRE = new PriceProtection[256];

    static {
        for (PriceProtection value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceProtection(char wire) {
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
    public static PriceProtection get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
