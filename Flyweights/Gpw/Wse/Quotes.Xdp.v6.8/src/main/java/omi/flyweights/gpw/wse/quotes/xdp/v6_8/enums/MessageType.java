package omi.flyweights.gpw.wse.quotes.xdp.v6_8.enums;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * A Quotes &amp; BBO5 message indicates the modification of one or more of the N best limits (N being the number of limits disseminated for the given exchange 1 ) for an instrument and, during the Pre-Opening phase, the modification of the "market summary" for the instrument
     */
    QUOTES_AND_BBO_5_MESSAGE(140),

    /**
     * The Indication of Interest message disseminates an indication of interest for a given instrument to all participants
     */
    INDICATION_OF_INTEREST_MESSAGE(142);

    private static final MessageType[] VALUES = values();

    private final int wire;

    MessageType(int wire) {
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
    public static MessageType get(int wire) {
        for (MessageType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
