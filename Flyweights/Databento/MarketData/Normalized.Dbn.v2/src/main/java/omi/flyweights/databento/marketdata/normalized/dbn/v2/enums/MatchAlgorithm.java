package omi.flyweights.databento.marketdata.normalized.dbn.v2.enums;

/**
 * The matching algorithm used for the instrument, typically FIFO
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MatchAlgorithm {

    /**
     * Undefined
     */
    UNDEFINED(' '),

    /**
     * Allocation
     */
    ALLOCATION('A'),

    /**
     * Pro Rata
     */
    PRO_RATA('C'),

    /**
     * Fifo
     */
    FIFO('F'),

    /**
     * Configurable
     */
    CONFIGURABLE('K'),

    /**
     * Threshold Pro Rata
     */
    THRESHOLD_PRO_RATA('O'),

    /**
     * Time Pro Rata
     */
    TIME_PRO_RATA('P'),

    /**
     * Threshold Pro Rata Lmm
     */
    THRESHOLD_PRO_RATA_LMM('Q'),

    /**
     * Fifo Top Lmm
     */
    FIFO_TOP_LMM('S'),

    /**
     * Fifo Lmm
     */
    FIFO_LMM('T'),

    /**
     * Institutional Prioritization
     */
    INSTITUTIONAL_PRIORITIZATION('V'),

    /**
     * Eurodollar Futures
     */
    EURODOLLAR_FUTURES('Y');

    private static final MatchAlgorithm[] BY_WIRE = new MatchAlgorithm[256];

    static {
        for (MatchAlgorithm value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MatchAlgorithm(char wire) {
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
    public static MatchAlgorithm get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
