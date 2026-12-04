package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0.enums;

/**
 * Indicates if the order is a reactive trade now order (optional field).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReactiveTradeNow {

    /**
     * Reactive Trade Now
     */
    REACTIVE_TRADE_NOW('B'),

    /**
     * Not a Reactive Trade Now order
     */
    NOT_A_REACTIVE_TRADE_NOW('N');

    private static final ReactiveTradeNow[] BY_WIRE = new ReactiveTradeNow[256];

    static {
        for (ReactiveTradeNow value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReactiveTradeNow(char wire) {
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
    public static ReactiveTradeNow get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
