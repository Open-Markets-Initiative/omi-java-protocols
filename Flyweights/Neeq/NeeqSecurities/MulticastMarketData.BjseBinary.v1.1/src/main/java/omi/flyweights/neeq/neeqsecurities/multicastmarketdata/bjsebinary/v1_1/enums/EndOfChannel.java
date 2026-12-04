package omi.flyweights.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.enums;

/**
 * End of channel flag
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum EndOfChannel {

    /**
     * No
     */
    NO(0),

    /**
     * Yes
     */
    YES(1);

    private static final EndOfChannel[] VALUES = values();

    private final int wire;

    EndOfChannel(int wire) {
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
    public static EndOfChannel get(int wire) {
        for (EndOfChannel value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
