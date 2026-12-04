package omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums;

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
     * Moc Imbalance
     */
    MOC_IMBALANCE('M'),

    /**
     * Moc Freeze
     */
    MOC_FREEZE('T'),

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
    CLOSING('L'),

    /**
     * Extended Hours Cxls
     */
    EXTENDED_HOURS_CXLS('N'),

    /**
     * Extended Hours Open
     */
    EXTENDED_HOURS_OPEN('R'),

    /**
     * Extended Hours Close
     */
    EXTENDED_HOURS_CLOSE('F'),

    /**
     * Closed
     */
    CLOSED('C'),

    /**
     * Nav Ex Closed
     */
    NAV_EX_CLOSED('J'),

    /**
     * Nav Ex Order Entry
     */
    NAV_EX_ORDER_ENTRY('G'),

    /**
     * Nav Ex Order Entry Close
     */
    NAV_EX_ORDER_ENTRY_CLOSE('H'),

    /**
     * Nav Ex Am Execution
     */
    NAV_EX_AM_EXECUTION('K'),

    /**
     * Nav Ex Pm Execution
     */
    NAV_EX_PM_EXECUTION('X'),

    /**
     * Nav Ex Close
     */
    NAV_EX_CLOSE('Y');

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
