package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * Algorithmic transaction flag of the buy side. Y is flag on and any other value is flag off
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BuyAlgoFlag {

    /**
     * Flag On
     */
    FLAG_ON('Y');

    private static final BuyAlgoFlag[] BY_WIRE = new BuyAlgoFlag[256];

    static {
        for (BuyAlgoFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BuyAlgoFlag(char wire) {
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
    public static BuyAlgoFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
