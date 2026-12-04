package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Stated inline as String (1)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CreationStatus {

    /**
     * Created as specified
     */
    CREATED_AS_SPECIFIED('C'),

    /**
     * Created with modifications
     */
    CREATED_WITH_MODIFICATIONS('M');

    private static final CreationStatus[] BY_WIRE = new CreationStatus[256];

    static {
        for (CreationStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CreationStatus(char wire) {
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
    public static CreationStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
