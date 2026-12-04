package omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.enums;

/**
 * Field includes information about the methodology of calculating YTM
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AlgorithmIndicator {

    /**
     * Ismallp Algorithm
     */
    ISMALLP_ALGORITHM('1'),

    /**
     * Isma Algorithm
     */
    ISMA_ALGORITHM('2');

    private static final AlgorithmIndicator[] BY_WIRE = new AlgorithmIndicator[256];

    static {
        for (AlgorithmIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AlgorithmIndicator(char wire) {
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
    public static AlgorithmIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
