package omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.enums;

/**
 * I = Internal; B = Basis; C = Contingent; V = VWAP; X = Intentional Cross; D = Derivative Related; N = Net Asset Value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * Internal
     */
    INTERNAL('I'),

    /**
     * Basis
     */
    BASIS('B'),

    /**
     * Contingent
     */
    CONTINGENT('C'),

    /**
     * VWAP
     */
    VWAP('V'),

    /**
     * Intentional Cross
     */
    INTENTIONAL_CROSS('X'),

    /**
     * Derivative Related
     */
    DERIVATIVE_RELATED('D'),

    /**
     * Net Asset Value (French edition 3.6, October 2025)
     */
    NET_ASSET_VALUE('N');

    private static final CrossType[] BY_WIRE = new CrossType[256];

    static {
        for (CrossType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CrossType(char wire) {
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
    public static CrossType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
