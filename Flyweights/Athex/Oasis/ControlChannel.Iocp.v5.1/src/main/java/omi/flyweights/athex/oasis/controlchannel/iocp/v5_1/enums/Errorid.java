package omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.enums;

/**
 * The error ID
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Errorid {

    /**
     * The data channel is lost
     */
    DATA_CHANNEL_LOST((short) 1),

    /**
     * Server has closed the data channel
     */
    SERVER_CLOSED_DATA_CHANNEL((short) 2),

    /**
     * Server logged off the client
     */
    SERVER_LOGGED_OFF_CLIENT((short) 3),

    /**
     * Retransmission contains no data
     */
    RETRANSMISSION_CONTAINS_NO_DATA((short) 4),

    /**
     * The data channel exists
     */
    DATA_CHANNEL_EXISTS((short) 5);

    private static final Errorid[] VALUES = values();

    private final short wire;

    Errorid(short wire) {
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
    public static Errorid get(short wire) {
        for (Errorid value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
