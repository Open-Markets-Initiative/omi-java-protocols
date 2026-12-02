package omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums;

/**
 * Type of limit entered
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfOrder {

    /**
     * Initial Order
     */
    INITIAL_ORDER('A'),

    /**
     * Exposed Order
     */
    EXPOSED_ORDER('P');

    private static final TypeOfOrder[] BY_WIRE = new TypeOfOrder[256];

    static {
        for (TypeOfOrder value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TypeOfOrder(char wire) {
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
    public static TypeOfOrder get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
