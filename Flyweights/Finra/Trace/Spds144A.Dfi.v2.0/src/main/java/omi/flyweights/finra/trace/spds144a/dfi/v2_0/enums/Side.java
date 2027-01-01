package omi.flyweights.finra.trace.spds144a.dfi.v2_0.enums;

/**
 * Identifies the side from the reporting party's perspective
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Side {

    /**
     * Reporting Party Bought From Contra Party
     */
    REPORTING_PARTY_BOUGHT_FROM_CONTRA_PARTY('B'),

    /**
     * Reporting Party Sold To Contra Party
     */
    REPORTING_PARTY_SOLD_TO_CONTRA_PARTY('S');

    private static final Side[] BY_WIRE = new Side[256];

    static {
        for (Side value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Side(char wire) {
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
    public static Side get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
