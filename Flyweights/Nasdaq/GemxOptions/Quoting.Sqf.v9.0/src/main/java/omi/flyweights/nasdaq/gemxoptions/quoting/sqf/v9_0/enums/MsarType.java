package omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums;

/**
 * A=Auction Response, M=SQF Market Sweep
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MsarType {

    /**
     * Auction Response
     */
    AUCTION_RESPONSE('A'),

    /**
     * SQF Market Sweep
     */
    MARKET_SWEEP('M');

    private static final MsarType[] BY_WIRE = new MsarType[256];

    static {
        for (MsarType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MsarType(char wire) {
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
    public static MsarType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
