package omi.flyweights.nse.nsecom.snapshot.tbt.v7_0.enums;

/**
 * Transcode of the message [2, Short]
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransCode {

    /**
     * Transcode carried by every Mtbt order book snapshot buffer
     */
    ORDER_BOOK_SNAPSHOT((short) 10501);

    private static final TransCode[] VALUES = values();

    private final short wire;

    TransCode(short wire) {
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
    public static TransCode get(short wire) {
        for (TransCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
