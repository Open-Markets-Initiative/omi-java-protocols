package omi.flyweights.siac.cts.output.cta.v2_11_hft.enums;

/**
 * Identifies the applicable tick size for a symbol
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MinimumPriceIncrementIndicator {

    /**
     * Penny Mpi 0.01
     */
    PENNY_MPI_001('1'),

    /**
     * Half Penny Mpi 0.005
     */
    HALF_PENNY_MPI_0005('2');

    private static final MinimumPriceIncrementIndicator[] BY_WIRE = new MinimumPriceIncrementIndicator[256];

    static {
        for (MinimumPriceIncrementIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MinimumPriceIncrementIndicator(char wire) {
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
    public static MinimumPriceIncrementIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
