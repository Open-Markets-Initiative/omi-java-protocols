package omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums;

/**
 * MPI Tick Rule. All symbols carry Penny MPI until Half-Penny MPI is introduced Nov 2026 per SEC mandate.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MpiTick {

    /**
     * Penny Mpi
     */
    PENNY_MPI('P'),

    /**
     * Half Penny Mpi Effective Nov 2026 Per Sec Mandate
     */
    HALF_PENNY_MPI_EFFECTIVE_NOV_2026_PER_SEC_MANDATE('H');

    private static final MpiTick[] BY_WIRE = new MpiTick[256];

    static {
        for (MpiTick value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MpiTick(char wire) {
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
    public static MpiTick get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
