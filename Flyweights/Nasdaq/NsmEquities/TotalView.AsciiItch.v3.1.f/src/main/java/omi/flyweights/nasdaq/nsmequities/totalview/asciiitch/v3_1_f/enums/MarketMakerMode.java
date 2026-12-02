package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.enums;

/**
 * Indicates the quoting participant's registration status in relation to SEC Rules 101 and 104 of Regulation M.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketMakerMode {

    /**
     * Normal
     */
    NORMAL('N'),

    /**
     * Passive
     */
    PASSIVE('P'),

    /**
     * Syndicate
     */
    SYNDICATE('S'),

    /**
     * Pre-syndicate
     */
    PRE_SYNDICATE('R'),

    /**
     * Penalty
     */
    PENALTY('L');

    private static final MarketMakerMode[] BY_WIRE = new MarketMakerMode[256];

    static {
        for (MarketMakerMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketMakerMode(char wire) {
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
    public static MarketMakerMode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
