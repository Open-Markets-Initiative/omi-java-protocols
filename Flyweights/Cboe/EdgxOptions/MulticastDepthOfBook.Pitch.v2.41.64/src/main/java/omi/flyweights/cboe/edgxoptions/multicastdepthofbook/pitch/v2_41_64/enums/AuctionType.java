package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_64.enums;

/**
 * G = GTH Opening (C1 Only), O = RTH Opening (C1 Only), H = Halt Re-Opening, V = Volatility Opening.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionType {

    /**
     * Gth Opening
     */
    GTH_OPENING('G'),

    /**
     * Rth Opening
     */
    RTH_OPENING('O'),

    /**
     * Halt Re Opening
     */
    HALT_RE_OPENING('H'),

    /**
     * Volatility Opening
     */
    VOLATILITY_OPENING('V');

    private static final AuctionType[] BY_WIRE = new AuctionType[256];

    static {
        for (AuctionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AuctionType(char wire) {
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
    public static AuctionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
