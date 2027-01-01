package omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums;

/**
 * Index Level Code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IndexLevelCode {

    /**
     * First Value Of The Index At The Session
     */
    FIRST_VALUE_OF_THE_INDEX_AT_THE_SESSION('1'),

    /**
     * Current Index
     */
    CURRENT_INDEX('2'),

    /**
     * Theoretical Value Of The Index Before Its Opening
     */
    THEORETICAL_VALUE_OF_THE_INDEX_BEFORE_ITS_OPENING('3'),

    /**
     * Closing Index From Previous Session Reference Index
     */
    CLOSING_INDEX_FROM_PREVIOUS_SESSION_REFERENCE_INDEX('5'),

    /**
     * Theoretical Opening Index Before Opening The Session
     */
    THEORETICAL_OPENING_INDEX_BEFORE_OPENING_THE_SESSION('8'),

    /**
     * Index Without Opening
     */
    INDEX_WITHOUT_OPENING('9'),

    /**
     * Preliminary Opening Index
     */
    PRELIMINARY_OPENING_INDEX('A'),

    /**
     * Synthetic Opening Index 100%
     */
    SYNTHETIC_OPENING_INDEX_100('B'),

    /**
     * Final Opening Index
     */
    FINAL_OPENING_INDEX('C'),

    /**
     * Average Weighted Index
     */
    AVERAGE_WEIGHTED_INDEX('R'),

    /**
     * Cancellation Of The Current Values Of The Index
     */
    CANCELLATION_OF_THE_CURRENT_VALUES_OF_THE_INDEX('X'),

    /**
     * Recalculated Current Values Of The Index
     */
    RECALCULATED_CURRENT_VALUES_OF_THE_INDEX('Y');

    private static final IndexLevelCode[] BY_WIRE = new IndexLevelCode[256];

    static {
        for (IndexLevelCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IndexLevelCode(char wire) {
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
    public static IndexLevelCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
