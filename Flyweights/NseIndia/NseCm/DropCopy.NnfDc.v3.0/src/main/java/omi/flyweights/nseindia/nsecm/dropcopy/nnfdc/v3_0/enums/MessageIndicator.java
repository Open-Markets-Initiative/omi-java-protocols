package omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.enums;

/**
 * Whether a further response follows: zero for an interim message, one for the last
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageIndicator {

    /**
     * Interim Message
     */
    INTERIM_MESSAGE((short) 0),

    /**
     * Last Message
     */
    LAST_MESSAGE((short) 1);

    private static final MessageIndicator[] VALUES = values();

    private final short wire;

    MessageIndicator(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageIndicator get(short wire) {
        for (MessageIndicator value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
