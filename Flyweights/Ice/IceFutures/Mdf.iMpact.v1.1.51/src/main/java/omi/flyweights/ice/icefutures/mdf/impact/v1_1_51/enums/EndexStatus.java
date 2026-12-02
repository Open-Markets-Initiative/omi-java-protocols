package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums;

/**
 * Endex Only Values
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EndexStatus {

    /**
     * Current
     */
    CURRENT('C'),

    /**
     * Default
     */
    DEFAULT('D'),

    /**
     * Final
     */
    FINAL('F'),

    /**
     * Non Endex Spot Market
     */
    NON_ENDEX_SPOT_MARKET(' ');

    private static final EndexStatus[] BY_WIRE = new EndexStatus[256];

    static {
        for (EndexStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EndexStatus(char wire) {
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
    public static EndexStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
