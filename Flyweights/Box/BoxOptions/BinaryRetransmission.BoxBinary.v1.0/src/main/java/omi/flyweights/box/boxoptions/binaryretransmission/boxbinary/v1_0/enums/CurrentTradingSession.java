package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

/**
 * Identifies the current trading session.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CurrentTradingSession {

    /**
     * No Trading
     */
    NO_TRADING((short) 0),

    /**
     * Regular Trading
     */
    REGULAR_TRADING((short) 1);

    private static final CurrentTradingSession[] BY_WIRE = new CurrentTradingSession[256];

    static {
        for (CurrentTradingSession value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CurrentTradingSession(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static CurrentTradingSession get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
