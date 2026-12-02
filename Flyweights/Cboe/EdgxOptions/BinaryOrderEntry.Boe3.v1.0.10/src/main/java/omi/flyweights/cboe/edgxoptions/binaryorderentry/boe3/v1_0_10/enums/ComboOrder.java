package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums;

/**
 * Declare the order as a Combo
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ComboOrder {

    /**
     * No
     */
    NO('N'),

    /**
     * Yes
     */
    YES('Y');

    private static final ComboOrder[] BY_WIRE = new ComboOrder[256];

    static {
        for (ComboOrder value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ComboOrder(char wire) {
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
    public static ComboOrder get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
