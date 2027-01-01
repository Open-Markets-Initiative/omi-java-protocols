package omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.enums;

/**
 * Halt Status Codes and Short Sale Restriction Codes. Note: For NYSE Arca, only the following values are valid: '4', '5' and 'E'.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityStatus {

    /**
     * Opening Delay
     */
    OPENING_DELAY('3'),

    /**
     * Trading Halt
     */
    TRADING_HALT('4'),

    /**
     * Resume
     */
    RESUME('5'),

    /**
     * No open/no resume
     */
    NO_OPENNO_RESUME('6'),

    /**
     * Short Sale Restriction Activated (Day 1)
     */
    SHORT_SALE_RESTRICTION_ACTIVATED_DAY_1('A'),

    /**
     * Short Sale Restriction Continued (Day 2)
     */
    SHORT_SALE_RESTRICTION_CONTINUED_DAY_2('C'),

    /**
     * Short Sale Restriction Deactivated
     */
    SHORT_SALE_RESTRICTION_DEACTIVATED('D'),

    /**
     * No Short Sale in Effect. Only in the event of a prior day correction/cancel affecting the Short Sale Restriction
     */
    NO_SHORT_SALE_IN_EFFECT('~'),

    /**
     * Short Sale restriction in Effect. Only in the event of a prior day correction/cancel affecting the Short Sale Restriction
     */
    SHORT_SALE_RESTRICTION_IN_EFFECT('E');

    private static final SecurityStatus[] BY_WIRE = new SecurityStatus[256];

    static {
        for (SecurityStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityStatus(char wire) {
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
    public static SecurityStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
