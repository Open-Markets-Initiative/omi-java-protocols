package omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_6.enums;

/**
 * Indicates Whether The Trade Occurred At The Opening Or Was The First Board Lot Trade Of The Day Note That This Field Is Set To Y On Auction Trades That Occur When A Symbol Is Un Halted And On Closing Trades
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpeningTrade {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

    private static final OpeningTrade[] BY_WIRE = new OpeningTrade[256];

    static {
        for (OpeningTrade value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpeningTrade(char wire) {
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
    public static OpeningTrade get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
