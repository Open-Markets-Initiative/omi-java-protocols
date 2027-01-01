package omi.flyweights.miax.emeraldoptions.complextopofmarket.mach.v1_0_b.enums;

/**
 * Trade Condition Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCondition {

    /**
     * Complex Order matched with another Complex Order
     */
    COMPLEX_MATCH('S'),

    /**
     * Complex Order matched (legged) with simple orders
     */
    LEGGED_MATCH('L');

    private static final TradeCondition[] BY_WIRE = new TradeCondition[256];

    static {
        for (TradeCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCondition(char wire) {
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
    public static TradeCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
