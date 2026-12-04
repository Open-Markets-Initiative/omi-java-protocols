package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Connection status
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NetworkStatusValue {

    /**
     * Connected
     */
    CONNECTED((short) 1),

    /**
     * Not Connected Down Expected Up
     */
    NOT_CONNECTED_DOWN_EXPECTED_UP((short) 2),

    /**
     * Not Connected Down Expected Down
     */
    NOT_CONNECTED_DOWN_EXPECTED_DOWN((short) 3),

    /**
     * In Process
     */
    IN_PROCESS((short) 4);

    private static final NetworkStatusValue[] BY_WIRE = new NetworkStatusValue[256];

    static {
        for (NetworkStatusValue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    NetworkStatusValue(short wire) {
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
    public static NetworkStatusValue get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
