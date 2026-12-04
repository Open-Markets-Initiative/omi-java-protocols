package omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums;

/**
 * Denotes the current Index usage code associated with the Instrument ID.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IndexUsage {

    /**
     * Live
     */
    LIVE('L'),

    /**
     * Demo
     */
    DEMO('D'),

    /**
     * Test
     */
    TEST('T');

    private static final IndexUsage[] BY_WIRE = new IndexUsage[256];

    static {
        for (IndexUsage value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IndexUsage(char wire) {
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
    public static IndexUsage get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
