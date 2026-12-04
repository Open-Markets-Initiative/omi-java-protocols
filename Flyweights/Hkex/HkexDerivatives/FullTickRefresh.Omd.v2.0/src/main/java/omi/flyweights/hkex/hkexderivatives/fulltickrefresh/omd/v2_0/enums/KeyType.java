package omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v2_0.enums;

/**
 * A indicator of the type of the Class
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum KeyType {

    /**
     * Instrument Class
     */
    INSTRUMENT_CLASS('0'),

    /**
     * Combo Class
     */
    COMBO_CLASS('1');

    private static final KeyType[] BY_WIRE = new KeyType[256];

    static {
        for (KeyType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    KeyType(char wire) {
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
    public static KeyType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
