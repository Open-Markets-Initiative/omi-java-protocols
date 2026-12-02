package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums;

/**
 * Exchange silo code for the market.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExchangeSilo {

    /**
     * Ice
     */
    ICE('0'),

    /**
     * Not Hedge Only Contract
     */
    ENDEX('1'),

    /**
     * Liffe
     */
    LIFFE('2');

    private static final ExchangeSilo[] BY_WIRE = new ExchangeSilo[256];

    static {
        for (ExchangeSilo value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExchangeSilo(char wire) {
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
    public static ExchangeSilo get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
