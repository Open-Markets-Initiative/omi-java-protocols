package omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.enums;

/**
 * The notification ID
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Notifid {

    /**
     * The retransmission with ID equal to retrID came to an end
     */
    RETRANSMISSION_ENDED((short) 6);

    private static final Notifid[] VALUES = values();

    private final short wire;

    Notifid(short wire) {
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
    public static Notifid get(short wire) {
        for (Notifid value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
