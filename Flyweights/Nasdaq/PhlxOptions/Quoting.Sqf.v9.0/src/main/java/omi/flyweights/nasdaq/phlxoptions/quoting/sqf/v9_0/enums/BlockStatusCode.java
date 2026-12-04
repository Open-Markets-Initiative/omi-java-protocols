package omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.enums;

/**
 * See Status Code Appendix
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BlockStatusCode {

    /**
     * Valid Request
     */
    VALID_REQUEST(' '),

    /**
     * Invalid Badge
     */
    INVALID_BADGE('A'),

    /**
     * Invalid Instrument/Underlying
     */
    INVALID_INSTRUMENT_UNDERLYING('B'),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('C'),

    /**
     * Invalid Side
     */
    INVALID_SIDE('D'),

    /**
     * Invalid Size
     */
    INVALID_SIZE('E'),

    /**
     * Invalid Price
     */
    INVALID_PRICE('F'),

    /**
     * Invalid Spread
     */
    INVALID_SPREAD('G'),

    /**
     * Invalid Indicator/Attribute
     */
    INVALID_INDICATOR_ATTRIBUTE('H'),

    /**
     * Reentry Required
     */
    REENTRY_REQUIRED('I'),

    /**
     * Opening Rotation in Progress
     */
    OPENING_ROTATION_IN_PROGRESS('J'),

    /**
     * Kill-Switch Reentry Required
     */
    KILL_SWITCH_REENTRY_REQUIRED('K'),

    /**
     * Full Replenishment Required
     */
    FULL_REPLENISHMENT_REQUIRED('L'),

    /**
     * Active Counter Exceeded
     */
    ACTIVE_COUNTER_EXCEEDED('M'),

    /**
     * Too Late To Act
     */
    TOO_LATE_TO_ACT('N'),

    /**
     * Not in Free Trading
     */
    NOT_IN_FREE_TRADING('P'),

    /**
     * Invalid Auction Information
     */
    INVALID_AUCTION_INFORMATION('Q'),

    /**
     * Market Closed
     */
    MARKET_CLOSED('R'),

    /**
     * Post-Only Reprice
     */
    POST_ONLY_REPRICE('S'),

    /**
     * Request Pending
     */
    REQUEST_PENDING('T'),

    /**
     * Invalid Format/Bad Block
     */
    INVALID_FORMAT_BAD_BLOCK('Y'),

    /**
     * System Error
     */
    SYSTEM_ERROR('Z');

    private static final BlockStatusCode[] BY_WIRE = new BlockStatusCode[256];

    static {
        for (BlockStatusCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BlockStatusCode(char wire) {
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
    public static BlockStatusCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
