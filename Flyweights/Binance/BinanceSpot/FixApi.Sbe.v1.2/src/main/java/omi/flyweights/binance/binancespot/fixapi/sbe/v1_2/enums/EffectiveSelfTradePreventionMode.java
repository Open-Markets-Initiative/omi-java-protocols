package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * EffectiveSelfTradePreventionMode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EffectiveSelfTradePreventionMode {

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
     * EffectiveSelfTradePreventionMode
     */
    NO_VALUE('0');

    private static final EffectiveSelfTradePreventionMode[] BY_WIRE = new EffectiveSelfTradePreventionMode[256];

    static {
        for (EffectiveSelfTradePreventionMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EffectiveSelfTradePreventionMode(char wire) {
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
    public static EffectiveSelfTradePreventionMode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
