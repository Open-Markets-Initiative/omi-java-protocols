package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * AggressorSide
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AggressorSide {

    /**
     * Buy
     */
    BUY('1'),

    /**
     * Sell
     */
    SELL('2'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~'),

    /**
     * AggressorSide
     */
    NO_VALUE('0');

    private static final AggressorSide[] BY_WIRE = new AggressorSide[256];

    static {
        for (AggressorSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AggressorSide(char wire) {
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
    public static AggressorSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
