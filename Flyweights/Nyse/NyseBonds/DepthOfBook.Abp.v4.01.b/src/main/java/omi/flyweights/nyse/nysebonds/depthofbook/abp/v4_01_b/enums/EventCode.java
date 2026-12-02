package omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums;

/**
 * What type of event has occurred.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Clear Book
     */
    CLEAR_BOOK('C'),

    /**
     * Clear Book By Symbol
     */
    CLEAR_BOOK_BY_SYMBOL('S'),

    /**
     * Halt Symbol
     */
    HALT_SYMBOL('H'),

    /**
     * Un Halt Symbol
     */
    UN_HALT_SYMBOL('U');

    private static final EventCode[] BY_WIRE = new EventCode[256];

    static {
        for (EventCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EventCode(char wire) {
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
    public static EventCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
