package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * Broker preferencing instruction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BrokerPreferencing {

    /**
     * Match With Other Orders Using Broker Preferencing When Possible
     */
    MATCH_WITH_OTHER_ORDERS_USING_BROKER_PREFERENCING_WHEN_POSSIBLE('Y'),

    /**
     * Do Not Apply Broker Preferencing
     */
    DO_NOT_APPLY_BROKER_PREFERENCING('N'),

    /**
     * NULL (0x00), apply port default
     */
    APPLY_PORT_DEFAULT('0');

    private static final BrokerPreferencing[] BY_WIRE = new BrokerPreferencing[256];

    static {
        for (BrokerPreferencing value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BrokerPreferencing(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static BrokerPreferencing get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
