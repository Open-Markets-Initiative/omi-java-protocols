package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums;

/**
 * Index status. Can be blank if not defined by third party index compilers.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IndexStatus {

    /**
     * Closing Value
     */
    CLOSING_VALUE('C'),

    /**
     * Indicative
     */
    INDICATIVE('I'),

    /**
     * Opening Index
     */
    OPENING_INDEX('O'),

    /**
     * Last Close Value Previous Session
     */
    LAST_CLOSE_VALUE_PREVIOUS_SESSION('P'),

    /**
     * Preliminary Close
     */
    PRELIMINARY_CLOSE('R'),

    /**
     * Stop Loss Index
     */
    STOP_LOSS_INDEX('S'),

    /**
     * Real Time Index Value
     */
    REAL_TIME_INDEX_VALUE('T');

    private static final IndexStatus[] BY_WIRE = new IndexStatus[256];

    static {
        for (IndexStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IndexStatus(char wire) {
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
    public static IndexStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
