package omi.flyweights.nasdaq.psxequities.totalview.glimpse.v5_0_2022.enums;

/**
 * Denotes if an issue or quoting participant record is set-up in Nasdaq PSX systems in a live/production, test, or demo state. Please note that firms should only show live issues and quoting participants on public quotation displays.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Authenticity {

    /**
     * Live/Production
     */
    LIVE_PRODUCTION('P'),

    /**
     * Test
     */
    TEST('T');

    private static final Authenticity[] BY_WIRE = new Authenticity[256];

    static {
        for (Authenticity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Authenticity(char wire) {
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
    public static Authenticity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
