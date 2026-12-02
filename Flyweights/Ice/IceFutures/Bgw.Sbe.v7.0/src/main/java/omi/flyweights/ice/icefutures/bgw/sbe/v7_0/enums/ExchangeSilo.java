package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * exchangeSilo
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExchangeSilo {

    /**
     * ICE
     */
    ICE((short) 0),

    /**
     * ENDEX
     */
    ENDEX((short) 1),

    /**
     * LIFFE
     */
    LIFFE((short) 2);

    private static final ExchangeSilo[] BY_WIRE = new ExchangeSilo[256];

    static {
        for (ExchangeSilo value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExchangeSilo(short wire) {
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
    public static ExchangeSilo get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
