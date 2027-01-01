package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums;

/**
 * SelfTradePreventionMode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SelfTradePreventionMode {

    /**
     * None
     */
    NONE('1'),

    /**
     * ExpireTaker
     */
    EXPIRE_TAKER('2'),

    /**
     * ExpireMaker
     */
    EXPIRE_MAKER('3'),

    /**
     * ExpireBoth
     */
    EXPIRE_BOTH('4'),

    /**
     * Decrement
     */
    DECREMENT('5'),

    /**
     * Transfer
     */
    TRANSFER('6'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~'),

    /**
     * SelfTradePreventionMode
     */
    NO_VALUE('0');

    private static final SelfTradePreventionMode[] BY_WIRE = new SelfTradePreventionMode[256];

    static {
        for (SelfTradePreventionMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SelfTradePreventionMode(char wire) {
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
    public static SelfTradePreventionMode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
