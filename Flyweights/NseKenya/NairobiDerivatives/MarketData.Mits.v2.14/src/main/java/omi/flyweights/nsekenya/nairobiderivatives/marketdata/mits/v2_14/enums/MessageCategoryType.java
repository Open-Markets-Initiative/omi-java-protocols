package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

/**
 * Indicates the filter for this news message.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageCategoryType {

    /**
     * General
     */
    GENERAL((short) 1),

    /**
     * Instrument
     */
    INSTRUMENT((short) 2),

    /**
     * Sector
     */
    SECTOR((short) 3);

    private static final MessageCategoryType[] VALUES = values();

    private final short wire;

    MessageCategoryType(short wire) {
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
    public static MessageCategoryType get(short wire) {
        for (MessageCategoryType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
