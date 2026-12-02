package omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.enums;

/**
 * Indicate if the contract is for hedge only. ‘Y’ or ‘N’.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HedgeOnly {

    /**
     * Hedge Only Contract
     */
    YES('Y'),

    /**
     * Not Hedge Only Contract
     */
    NO('N');

    private static final HedgeOnly[] BY_WIRE = new HedgeOnly[256];

    static {
        for (HedgeOnly value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    HedgeOnly(char wire) {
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
    public static HedgeOnly get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
