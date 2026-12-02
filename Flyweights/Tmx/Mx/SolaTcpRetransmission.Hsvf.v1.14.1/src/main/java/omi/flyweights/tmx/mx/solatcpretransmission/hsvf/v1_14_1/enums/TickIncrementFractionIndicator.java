package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.enums;

/**
 * If Tick Increment starts with TT= (Table Name available), Fraction Indicator is blank. Otherwise, defines number of decimal places or fraction positions
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TickIncrementFractionIndicator {

    /**
     * 1/1
     */
    WHOLE('0'),

    /**
     * 1/10
     */
    TEN('1'),

    /**
     * 1/100
     */
    HUNDRED('2'),

    /**
     * 1/1,000
     */
    THOUSAND('3'),

    /**
     * 1/10,000
     */
    TEN_THOUSAND('4'),

    /**
     * 1/100,000
     */
    HUNDRED_THOUSAND('5'),

    /**
     * 1/1,000,000
     */
    MILLION('6'),

    /**
     * 1/10,000,000
     */
    TEN_MILLION('7'),

    /**
     * 1/100,000,000
     */
    HUNDRED_MILLION('8'),

    /**
     * 1/1,000,000,000
     */
    BILLION('9'),

    /**
     * -1/1
     */
    NEGATIVE_WHOLE('A'),

    /**
     * -1/10
     */
    NEGATIVE_TEN('B'),

    /**
     * -1/100
     */
    NEGATIVE_HUNDRED('C'),

    /**
     * -1/1,000
     */
    NEGATIVE_THOUSAND('D'),

    /**
     * -1/10,000
     */
    NEGATIVE_TEN_THOUSAND('E'),

    /**
     * -1/100,000
     */
    NEGATIVE_HUNDRED_THOUSAND('F'),

    /**
     * -1/1,000,000
     */
    NEGATIVE_MILLION('G'),

    /**
     * 10
     */
    TIMES_TEN('Z'),

    /**
     * 100
     */
    TIMES_HUNDRED('Y'),

    /**
     * 1,000
     */
    TIMES_THOUSAND('X'),

    /**
     * 10,000
     */
    TIMES_TEN_THOUSAND('W'),

    /**
     * 100,000
     */
    TIMES_HUNDRED_THOUSAND('V'),

    /**
     * 1,000,000
     */
    TIMES_MILLION('U'),

    /**
     * Empty
     */
    EMPTY(' ');

    private static final TickIncrementFractionIndicator[] BY_WIRE = new TickIncrementFractionIndicator[256];

    static {
        for (TickIncrementFractionIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TickIncrementFractionIndicator(char wire) {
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
    public static TickIncrementFractionIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
