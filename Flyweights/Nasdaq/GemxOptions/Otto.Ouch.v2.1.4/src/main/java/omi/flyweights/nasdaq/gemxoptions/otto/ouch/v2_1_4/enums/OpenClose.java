package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums;

/**
 * Open = "O" Closed = "C" Carry Forward = Blank Space
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenClose {

    /**
     * Open
     */
    OPEN('O'),

    /**
     * Closed
     */
    CLOSED('C'),

    /**
     * Carry Forward = Blank Space
     */
    CARRY_FORWARD(' ');

    private static final OpenClose[] BY_WIRE = new OpenClose[256];

    static {
        for (OpenClose value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpenClose(char wire) {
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
    public static OpenClose get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
