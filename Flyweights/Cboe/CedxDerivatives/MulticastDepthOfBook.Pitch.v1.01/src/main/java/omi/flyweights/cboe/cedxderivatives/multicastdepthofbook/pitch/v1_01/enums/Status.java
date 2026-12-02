package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.enums;

/**
 * C = Closed Q = Queuing O = Opening/Re-opening Auction T = Trading S = Suspension H = Halted
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Closed
     */
    CLOSED('C'),

    /**
     * Queuing
     */
    QUEUING('Q'),

    /**
     * Opening Reopening Auction
     */
    OPENING_REOPENING_AUCTION('O'),

    /**
     * Trading
     */
    TRADING('T'),

    /**
     * Suspension
     */
    SUSPENSION('S'),

    /**
     * Halted
     */
    HALTED('H');

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Status(char wire) {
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
    public static Status get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
