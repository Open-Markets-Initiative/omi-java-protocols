package omi.flyweights.nasdaq.psxequities.rash.asciirash.v1_1.enums;

/**
 * See Liquidity Flags.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Liquidity {

    /**
     * Added
     */
    ADDED('A'),

    /**
     * Removed
     */
    REMOVED('R'),

    /**
     * Non-displayed and added liquidity
     */
    NON_DISPLAYED_AND_ADDED_LIQUIDITY('J'),

    /**
     * Routed
     */
    ROUTED('X'),

    /**
     * DOT
     */
    DOT('D'),

    /**
     * Added or Opening Trade (on NYSE)
     */
    ADDED_OR_OPENING_TRADE('F'),

    /**
     * Odd Lot or On-Close order (on NYSE)
     */
    ODD_LOT_OR_ON_CLOSE_ORDER('G'),

    /**
     * Open Cross
     */
    OPEN_CROSS('O'),

    /**
     * Open Cross (imbalance-only)
     */
    OPEN_CROSS_IMBALANCE_ONLY('M'),

    /**
     * Closing Cross
     */
    CLOSING_CROSS('C'),

    /**
     * Closing Cross (imbalance-only)
     */
    CLOSING_CROSS_IMBALANCE_ONLY('L'),

    /**
     * Halt/IPO Cross
     */
    HALT_IPO_CROSS('H'),

    /**
     * Halt Cross
     */
    HALT_CROSS('K'),

    /**
     * Re-Routed by NYSE
     */
    RE_ROUTED_BY_NYSE('Y'),

    /**
     * Odd Lot Execution (on NYSE)
     */
    ODD_LOT_EXECUTION('S'),

    /**
     * Added Liquidity (on NYSE)
     */
    ADDED_LIQUIDITY('U'),

    /**
     * Routed to BX
     */
    ROUTED_TO_BX('B'),

    /**
     * NYSE Other
     */
    NYSE_OTHER('E'),

    /**
     * Opening Trade (on ARCA)
     */
    OPENING_TRADE('T'),

    /**
     * On-Close order (on ARCA)
     */
    ON_CLOSE_ORDER('Z'),

    /**
     * Routed to Nasdaq
     */
    ROUTED_TO_NASDAQ('Q'),

    /**
     * Removed liquidity at a midpoint
     */
    REMOVED_LIQUIDITY_AT_A_MIDPOINT('m'),

    /**
     * Added liquidity via a midpoint order
     */
    ADDED_LIQUIDITY_VIA_A_MIDPOINT_ORDER('k'),

    /**
     * Displayed added liquidity with original order size of greater than or equal to 2,000 shares. Only applicable to symbols that are set to the pro rata execution algorithm.
     */
    DISPLAYED_ADDED_LIQUIDITY_WITH_ORIGINAL_ORDER_SIZE_OF_GREATER_THAN_OR_EQUAL_TO_2000_SHARES_ONLY_APPLICABLE_TO_SYMBOLS_THAT_ARE_SET_TO_THE_PRO_RATA_EXECUTION_ALGORITHM('V'),

    /**
     * Added non-displayed liquidity via a Reserve order
     */
    ADDED_NON_DISPLAYED_LIQUIDITY_VIA_A_RESERVE_ORDER('u');

    private static final Liquidity[] BY_WIRE = new Liquidity[256];

    static {
        for (Liquidity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Liquidity(char wire) {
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
    public static Liquidity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
