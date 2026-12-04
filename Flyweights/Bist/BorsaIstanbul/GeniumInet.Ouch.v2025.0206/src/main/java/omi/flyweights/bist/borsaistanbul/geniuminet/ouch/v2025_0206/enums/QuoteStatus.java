package omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums;

/**
 * Identifies the status of the mass quote acknowledgement
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteStatus {

    /**
     * Accept
     */
    ACCEPT(0x0L),

    /**
     * Updated
     */
    UPDATED(0x1L),

    /**
     * Canceled
     */
    CANCELED(0x2L),

    /**
     * Unsolicited Update
     */
    UNSOLICITED_UPDATE(0x3L),

    /**
     * Unsolicited Cancel
     */
    UNSOLICITED_CANCEL(0x4L),

    /**
     * Traded
     */
    TRADED(0x5L);

    private static final QuoteStatus[] VALUES = values();

    private final long wire;

    QuoteStatus(long wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static QuoteStatus get(long wire) {
        for (QuoteStatus value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
