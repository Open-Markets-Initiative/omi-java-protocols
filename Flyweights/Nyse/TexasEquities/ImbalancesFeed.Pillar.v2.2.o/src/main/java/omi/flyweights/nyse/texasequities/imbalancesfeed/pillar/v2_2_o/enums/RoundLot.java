package omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.enums;

/**
 * Round Lots Accepted for this security on the Pillar equity markets: Y - Yes, N - No.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoundLot {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

    private static final RoundLot[] BY_WIRE = new RoundLot[256];

    static {
        for (RoundLot value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RoundLot(char wire) {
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
    public static RoundLot get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
