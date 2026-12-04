package omi.flyweights.nasdaq.uqdf.output.utp.v4_1_a.enums;

/**
 * MPI Tick Rule
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MinimumPriceIncrement {

    /**
     * Varies By Price
     */
    VARIES_BY_PRICE('0'),

    /**
     * Mpi 0.0001
     */
    MPI_00001('1'),

    /**
     * Mpi 0.001
     */
    MPI_0001('2'),

    /**
     * Mpi 0.01 Penny
     */
    MPI_001_PENNY('3'),

    /**
     * Mpi 0.05 Nickel
     */
    MPI_005_NICKEL('4'),

    /**
     * Mpi 0.10 Dime
     */
    MPI_010_DIME('5'),

    /**
     * Mpi 0.25 Quarter
     */
    MPI_025_QUARTER('6'),

    /**
     * Mpi 0.005 Half Penny
     */
    MPI_0005_HALF_PENNY('7');

    private static final MinimumPriceIncrement[] BY_WIRE = new MinimumPriceIncrement[256];

    static {
        for (MinimumPriceIncrement value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MinimumPriceIncrement(char wire) {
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
    public static MinimumPriceIncrement get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
