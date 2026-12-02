package omi.flyweights.nyse.amexequities.integratedfeed.xdp.v2_1_g.enums;

/**
 * Halt condition indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HaltCondition {

    /**
     * Security not delayed/halted
     */
    SECURITY_NOT_DELAYEDHALTED('~'),

    /**
     * Not delayed/halted (NYSE Tape A only)
     */
    NOT_DELAYEDHALTED_NYSE_TAPE_A_ONLY(' '),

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
     * LULD pause
     */
    LULD_PAUSE('M'),

    /**
     * Related security (not used)
     */
    RELATED_SECURITY_NOT_USED('S'),

    /**
     * Equipment changeover
     */
    EQUIPMENT_CHANGEOVER('X'),

    /**
     * No open/No resume
     */
    NO_OPEN_NO_RESUME('Z'),

    /**
     * Market Wide Circuit Breaker Halt Level 1
     */
    MARKET_WIDE_CIRCUIT_BREAKER_HALT_LEVEL_1('1'),

    /**
     * Market Wide Circuit Breaker Halt Level 2
     */
    MARKET_WIDE_CIRCUIT_BREAKER_HALT_LEVEL_2('2'),

    /**
     * Market Wide Circuit Breaker Halt Level 3
     */
    MARKET_WIDE_CIRCUIT_BREAKER_HALT_LEVEL_3('3');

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
