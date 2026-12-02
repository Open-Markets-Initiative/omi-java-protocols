package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums;

/**
 * A=Matching Engine, M=Manual Trade Entry, U=Trade Modification (user), C=Trade Modification (contra-side user), E=Trade Modification (exchange), B=Trade Bust (exchange)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventSource {

    /**
     * Matching Engine
     */
    MATCHING_ENGINE('A'),

    /**
     * Manual Trade Entry
     */
    MANUAL_TRADE_ENTRY('M'),

    /**
     * Trade Modification (user)
     */
    TRADE_MODIFICATION_USER('U'),

    /**
     * Trade Modification (contra-side user)
     */
    TRADE_MODIFICATION_CONTRA_SIDE_USER('C'),

    /**
     * Trade Modification (exchange)
     */
    TRADE_MODIFICATION_EXCHANGE('E'),

    /**
     * Trade Bust (exchange)
     */
    TRADE_BUST_EXCHANGE('B');

    private static final EventSource[] BY_WIRE = new EventSource[256];

    static {
        for (EventSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EventSource(char wire) {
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
    public static EventSource get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
