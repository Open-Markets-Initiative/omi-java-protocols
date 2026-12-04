package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Last Capacity 2
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LastCapacity2 {

    /**
     * Dealing On Own Account
     */
    DEALING_ON_OWN_ACCOUNT('D'),

    /**
     * Matched Principal
     */
    MATCHED_PRINCIPAL('M'),

    /**
     * Any Other Trading Capacity Blanco
     */
    ANY_OTHER_TRADING_CAPACITY_BLANCO('A');

    private static final LastCapacity2[] BY_WIRE = new LastCapacity2[256];

    static {
        for (LastCapacity2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LastCapacity2(char wire) {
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
    public static LastCapacity2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
