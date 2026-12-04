package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Aggressor side
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Aggressor {

    /**
     * Bid
     */
    BID('B'),

    /**
     * Ask
     */
    ASK('A');

    private static final Aggressor[] BY_WIRE = new Aggressor[256];

    static {
        for (Aggressor value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Aggressor(char wire) {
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
    public static Aggressor get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
