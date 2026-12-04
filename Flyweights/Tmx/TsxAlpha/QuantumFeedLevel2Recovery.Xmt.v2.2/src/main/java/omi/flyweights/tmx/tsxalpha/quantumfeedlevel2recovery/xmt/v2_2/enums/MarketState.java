package omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.enums;

/**
 * Indicates The Current Market State
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketState {

    /**
     * Pre Open
     */
    PRE_OPEN('P'),

    /**
     * Opening
     */
    OPENING('O'),

    /**
     * Open
     */
    OPEN('S'),

    /**
     * Closed
     */
    CLOSED('C'),

    /**
     * Extended Hours Open
     */
    EXTENDED_HOURS_OPEN('R'),

    /**
     * Extended Hours Close
     */
    EXTENDED_HOURS_CLOSE('F'),

    /**
     * Extended Hours Cxls
     */
    EXTENDED_HOURS_CXLS('N'),

    /**
     * Moc Imbalance
     */
    MOC_IMBALANCE('M'),

    /**
     * Ccp Determination
     */
    CCP_DETERMINATION('A'),

    /**
     * Price Movement Extension
     */
    PRICE_MOVEMENT_EXTENSION('E'),

    /**
     * Closing
     */
    CLOSING('L');

    private static final MarketState[] BY_WIRE = new MarketState[256];

    static {
        for (MarketState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketState(char wire) {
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
    public static MarketState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
