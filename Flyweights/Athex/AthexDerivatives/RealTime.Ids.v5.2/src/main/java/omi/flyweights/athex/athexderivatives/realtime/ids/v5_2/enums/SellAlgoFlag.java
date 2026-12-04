package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * Algorithmic transaction flag of the sell side. Y is flag on and any other value is flag off
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SellAlgoFlag {

    /**
     * Flag On
     */
    FLAG_ON('Y');

    private static final SellAlgoFlag[] BY_WIRE = new SellAlgoFlag[256];

    static {
        for (SellAlgoFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SellAlgoFlag(char wire) {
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
    public static SellAlgoFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
