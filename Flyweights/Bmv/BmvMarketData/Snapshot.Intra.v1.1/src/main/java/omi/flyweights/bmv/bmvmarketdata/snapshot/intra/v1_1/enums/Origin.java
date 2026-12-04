package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums;

/**
 * Origin of the message: M (BMV), I (BIVA), A (Both)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Origin {

    /**
     * Bmv
     */
    BMV('M'),

    /**
     * Biva
     */
    BIVA('I'),

    /**
     * Snapshot consolidated Feed request only
     */
    BOTH('A');

    private static final Origin[] BY_WIRE = new Origin[256];

    static {
        for (Origin value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Origin(char wire) {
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
    public static Origin get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
