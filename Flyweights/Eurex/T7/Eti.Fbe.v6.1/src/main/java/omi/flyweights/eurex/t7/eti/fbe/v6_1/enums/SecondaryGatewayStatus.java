package omi.flyweights.eurex.t7.eti.fbe.v6_1.enums;

/**
 * Defines the SecondaryGatewayStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecondaryGatewayStatus {

    /**
     * Standby
     */
    STANDBY((short) 0),

    /**
     * Active
     */
    ACTIVE((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final SecondaryGatewayStatus[] BY_WIRE = new SecondaryGatewayStatus[256];

    static {
        for (SecondaryGatewayStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecondaryGatewayStatus(short wire) {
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
    public static SecondaryGatewayStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
