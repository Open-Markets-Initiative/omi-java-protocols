package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums;

/**
 * Trading session status of the instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentTradingStatus {

    /**
     * CLOSED
     */
    CLOSED('C'),

    /**
     * PRE_OPEN
     */
    PRE_OPEN('P'),

    /**
     * Pre-open no cancel
     */
    PRE_OPEN_NC('N'),

    /**
     * OPEN
     */
    OPEN('O'),

    /**
     * PAUSED
     */
    PAUSED('U'),

    /**
     * HALTED
     */
    HALTED('H');

    private static final InstrumentTradingStatus[] BY_WIRE = new InstrumentTradingStatus[256];

    static {
        for (InstrumentTradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentTradingStatus(char wire) {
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
    public static InstrumentTradingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
