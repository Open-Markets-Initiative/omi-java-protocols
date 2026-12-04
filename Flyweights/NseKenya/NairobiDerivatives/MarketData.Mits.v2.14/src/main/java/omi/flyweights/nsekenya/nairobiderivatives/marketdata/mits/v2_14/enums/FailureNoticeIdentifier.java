package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

/**
 * Identifier to identify if a market shard has failed or recovered.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum FailureNoticeIdentifier {

    /**
     * Market Shard Has Failed
     */
    MARKET_SHARD_HAS_FAILED(1),

    /**
     * Market Shard Has Recovered
     */
    MARKET_SHARD_HAS_RECOVERED(2);

    private static final FailureNoticeIdentifier[] VALUES = values();

    private final int wire;

    FailureNoticeIdentifier(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static FailureNoticeIdentifier get(int wire) {
        for (FailureNoticeIdentifier value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
