package omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.enums;

/**
 * Symbol trading state
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum State {

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Trading
     */
    TRADING('T');

    private static final State[] BY_WIRE = new State[256];

    static {
        for (State value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    State(char wire) {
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
    public static State get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
