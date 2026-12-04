package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums;

/**
 * Defines the Iso values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Iso {

    /**
     * Not ISO
     */
    NOT_ISO('N'),

    /**
     * ISO
     */
    ISO('I');

    private static final Iso[] BY_WIRE = new Iso[256];

    static {
        for (Iso value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Iso(char wire) {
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
    public static Iso get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
