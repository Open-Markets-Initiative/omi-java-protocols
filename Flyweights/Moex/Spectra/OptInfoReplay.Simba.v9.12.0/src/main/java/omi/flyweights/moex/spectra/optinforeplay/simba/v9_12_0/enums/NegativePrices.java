package omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.enums;

/**
 * NegativePrices
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NegativePrices {

    /**
     * Futures prices, price limits and options strikes are limited to be positive only
     */
    NOT_ELIGIBLE((short) 0),

    /**
     * Futures prices and options strikes are not limited
     */
    ELIGIBLE((short) 1);

    private static final NegativePrices[] BY_WIRE = new NegativePrices[256];

    static {
        for (NegativePrices value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    NegativePrices(short wire) {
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
    public static NegativePrices get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
