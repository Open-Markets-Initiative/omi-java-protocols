package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums;

/**
 * Indicates the flag of the opening price.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Flag {

    /**
     * The final index for this session.
     */
    FINAL_INDEX_FLAG('1'),

    /**
     * Indicates that this is a correction to the final index.
     */
    FINAL_INDEX_CORRECTION_FLAG('3'),

    /**
     * Other Than The Above
     */
    OTHER_THAN_THE_ABOVE(' ');

    private static final Flag[] BY_WIRE = new Flag[256];

    static {
        for (Flag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Flag(char wire) {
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
    public static Flag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
