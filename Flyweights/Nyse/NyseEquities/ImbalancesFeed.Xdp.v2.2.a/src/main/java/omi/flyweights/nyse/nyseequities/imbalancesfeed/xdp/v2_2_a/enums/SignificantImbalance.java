package omi.flyweights.nyse.nyseequities.imbalancesfeed.xdp.v2_2_a.enums;

/**
 * For Auction Types=C or P in NYSE-listed symbols. Using historical closing data for each symbol,NYSE will set this indicator if the Continuous Book Clearing Price is more than a ‘significant’ range away from the Reference Price.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SignificantImbalance {

    /**
     * Not significant, or not applicable (default till a future implementation date)
     */
    NOT_SIGNIFICANT(' '),

    /**
     * The current Imbalance is significant
     */
    SIGNIFICANT('Y');

    private static final SignificantImbalance[] BY_WIRE = new SignificantImbalance[256];

    static {
        for (SignificantImbalance value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SignificantImbalance(char wire) {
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
    public static SignificantImbalance get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
