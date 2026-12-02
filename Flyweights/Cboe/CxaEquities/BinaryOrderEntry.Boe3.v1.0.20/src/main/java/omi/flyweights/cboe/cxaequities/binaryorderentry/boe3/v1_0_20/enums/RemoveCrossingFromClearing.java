package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * If Y, instructs Cboe Australia on how to process crossed trades with CHESS
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RemoveCrossingFromClearing {

    /**
     * True
     */
    TRUE('Y'),

    /**
     * False
     */
    FALSE('N');

    private static final RemoveCrossingFromClearing[] BY_WIRE = new RemoveCrossingFromClearing[256];

    static {
        for (RemoveCrossingFromClearing value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RemoveCrossingFromClearing(char wire) {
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
    public static RemoveCrossingFromClearing get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
