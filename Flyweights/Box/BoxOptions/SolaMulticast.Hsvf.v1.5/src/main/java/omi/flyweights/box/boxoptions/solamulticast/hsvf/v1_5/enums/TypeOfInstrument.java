package omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums;

/**
 * Type Of Instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfInstrument {

    /**
     * Options
     */
    OPTIONS('O'),

    /**
     * Long Term
     */
    LONG_TERM('L');

    private static final TypeOfInstrument[] BY_WIRE = new TypeOfInstrument[256];

    static {
        for (TypeOfInstrument value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TypeOfInstrument(char wire) {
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
    public static TypeOfInstrument get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
