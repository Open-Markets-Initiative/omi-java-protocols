package omi.flyweights.eurex.t7.xti.fbe.v7_1.enums;

/**
 * Defines the ExDestinationType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExDestinationType {

    /**
     * Can be traded on a trading venue or SI
     */
    TRADE_ON_EXCHANGE_OR_SI((short) 3),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final ExDestinationType[] BY_WIRE = new ExDestinationType[256];

    static {
        for (ExDestinationType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExDestinationType(short wire) {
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
    public static ExDestinationType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
