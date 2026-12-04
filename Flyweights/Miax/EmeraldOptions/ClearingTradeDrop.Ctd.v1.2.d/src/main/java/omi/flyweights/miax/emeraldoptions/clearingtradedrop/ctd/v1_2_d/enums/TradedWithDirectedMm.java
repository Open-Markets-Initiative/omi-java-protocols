package omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_d.enums;

/**
 * Indicates if the trade occurred with the MM to which the order was Directed
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradedWithDirectedMm {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N'),

    /**
     * ‘ ‘ (space) = Not applicable
     */
    NOT_APPLICABLE(' ');

    private static final TradedWithDirectedMm[] BY_WIRE = new TradedWithDirectedMm[256];

    static {
        for (TradedWithDirectedMm value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradedWithDirectedMm(char wire) {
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
    public static TradedWithDirectedMm get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
