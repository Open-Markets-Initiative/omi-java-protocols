package omi.nasdaq.utdf.output.utp.v4_1_a.enums;

import java.util.Optional;

/**
 * MPI Tick Rule
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MinimumPriceIncrement {

    /**
     * Varies By Price
     */
    VARIES_BY_PRICE('0', "Varies By Price"),

    /**
     * Mpi 0.0001
     */
    MPI_00001('1', "Mpi 0.0001"),

    /**
     * Mpi 0.001
     */
    MPI_0001('2', "Mpi 0.001"),

    /**
     * Mpi 0.01 Penny
     */
    MPI_001_PENNY('3', "Mpi 0.01 Penny"),

    /**
     * Mpi 0.05 Nickel
     */
    MPI_005_NICKEL('4', "Mpi 0.05 Nickel"),

    /**
     * Mpi 0.10 Dime
     */
    MPI_010_DIME('5', "Mpi 0.10 Dime"),

    /**
     * Mpi 0.25 Quarter
     */
    MPI_025_QUARTER('6', "Mpi 0.25 Quarter"),

    /**
     * Mpi 0.005 Half Penny
     */
    MPI_0005_HALF_PENNY('7', "Mpi 0.005 Half Penny");

    private final char wire;

    private final String description;

    MinimumPriceIncrement(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<MinimumPriceIncrement> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(VARIES_BY_PRICE);
            case '1' -> Optional.of(MPI_00001);
            case '2' -> Optional.of(MPI_0001);
            case '3' -> Optional.of(MPI_001_PENNY);
            case '4' -> Optional.of(MPI_005_NICKEL);
            case '5' -> Optional.of(MPI_010_DIME);
            case '6' -> Optional.of(MPI_025_QUARTER);
            case '7' -> Optional.of(MPI_0005_HALF_PENNY);
            default -> Optional.empty();
        };
    }
}
