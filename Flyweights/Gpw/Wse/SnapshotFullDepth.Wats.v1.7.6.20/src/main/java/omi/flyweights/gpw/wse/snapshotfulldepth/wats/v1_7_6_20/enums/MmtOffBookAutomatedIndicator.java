package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * MMT Off Book Automated Indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmtOffBookAutomatedIndicator {

    /**
     * '- = Unspecified or does not apply
     */
    UNSPECIFIED_OR_NOT_APPLY((short) 1),

    /**
     * M = Off Book Non-Automated
     */
    OFF_BOOK_NON_AUTOMATED((short) 2),

    /**
     * Q = Off Book Automated
     */
    OFF_BOOK_AUTOMATED((short) 3);

    private static final MmtOffBookAutomatedIndicator[] BY_WIRE = new MmtOffBookAutomatedIndicator[256];

    static {
        for (MmtOffBookAutomatedIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmtOffBookAutomatedIndicator(short wire) {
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
    public static MmtOffBookAutomatedIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
