package omi.flyweights.finra.trace.spds144a.dfi.v2_0.enums;

/**
 * Describes what event is happening on the specific security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Action {

    /**
     * Trading Halt
     */
    TRADING_HALT('H'),

    /**
     * Trading Resumption
     */
    TRADING_RESUMPTION('R');

    private static final Action[] BY_WIRE = new Action[256];

    static {
        for (Action value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Action(char wire) {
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
    public static Action get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
