package omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums;

/**
 * Type of derivative instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentType {

    /**
     * Swap
     */
    SWAP('S'),

    /**
     * Forward
     */
    FORWARD('F'),

    /**
     * Option
     */
    OPTION('O');

    private static final InstrumentType[] BY_WIRE = new InstrumentType[256];

    static {
        for (InstrumentType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentType(char wire) {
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
    public static InstrumentType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
