package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Persistence type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Persistence {

    /**
     * Cancel On Disconnection
     */
    CANCEL_ON_DISCONNECTION('C'),

    /**
     * Persist On Disconnection
     */
    PERSIST_ON_DISCONNECTION('P');

    private static final Persistence[] BY_WIRE = new Persistence[256];

    static {
        for (Persistence value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Persistence(char wire) {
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
    public static Persistence get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
