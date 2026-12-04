package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.enums;

/**
 * Is the premium internally
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsFractions {

    /**
     * Yes
     */
    YES('1'),

    /**
     * No
     */
    NO('2');

    private static final IsFractions[] BY_WIRE = new IsFractions[256];

    static {
        for (IsFractions value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsFractions(char wire) {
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
    public static IsFractions get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
