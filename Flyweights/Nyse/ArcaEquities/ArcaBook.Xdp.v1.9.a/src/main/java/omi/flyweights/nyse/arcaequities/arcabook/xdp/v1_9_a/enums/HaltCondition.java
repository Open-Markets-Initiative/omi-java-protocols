package omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.enums;

/**
 * Halt Condition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HaltCondition {

    /**
     * Not applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * Security not delayed/halted
     */
    SECURITY_NOT_DELAYEDHALTED('~'),

    /**
     * As of Update
     */
    AS_OF_UPDATE('A'),

    /**
     * News dissemination
     */
    NEWS_DISSEMINATION('D'),

    /**
     * Order imbalance
     */
    ORDER_IMBALANCE('I'),

    /**
     * News pending
     */
    NEWS_PENDING('P'),

    /**
     * Due to related security - news dissemination
     */
    DUE_TO_RELATED_SECURITY_NEWS_DISSEMINATION('J'),

    /**
     * Due to related security - news pending
     */
    DUE_TO_RELATED_SECURITY_NEWS_PENDING('K'),

    /**
     * Volatility Trading Pause
     */
    VOLATILITY_TRADING_PAUSE('M'),

    /**
     * Due to related security
     */
    DUE_TO_RELATED_SECURITY('Q'),

    /**
     * Related security (not used)
     */
    RELATED_SECURITY_NOT_USED('S'),

    /**
     * In view of common
     */
    IN_VIEW_OF_COMMON('V'),

    /**
     * Equipment changeover
     */
    EQUIPMENT_CHANGEOVER('X'),

    /**
     * Sub penny Trading
     */
    SUB_PENNY_TRADING('Y'),

    /**
     * No open/No resume
     */
    NO_OPEN_NO_RESUME('Z');

    private static final HaltCondition[] BY_WIRE = new HaltCondition[256];

    static {
        for (HaltCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    HaltCondition(char wire) {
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
    public static HaltCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
