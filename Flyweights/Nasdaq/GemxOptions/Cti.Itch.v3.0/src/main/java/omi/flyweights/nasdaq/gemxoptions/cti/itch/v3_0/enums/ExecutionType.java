package omi.flyweights.nasdaq.gemxoptions.cti.itch.v3_0.enums;

/**
 * A = automatic, M = manual. A trade is automatic when it is assigned by the electronic matching engine; order bookings and QCCs originating from the Phlx floor are marked automatic.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecutionType {

    /**
     * Automatic
     */
    AUTOMATIC('A'),

    /**
     * Manual
     */
    MANUAL('M');

    private static final ExecutionType[] BY_WIRE = new ExecutionType[256];

    static {
        for (ExecutionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExecutionType(char wire) {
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
    public static ExecutionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
