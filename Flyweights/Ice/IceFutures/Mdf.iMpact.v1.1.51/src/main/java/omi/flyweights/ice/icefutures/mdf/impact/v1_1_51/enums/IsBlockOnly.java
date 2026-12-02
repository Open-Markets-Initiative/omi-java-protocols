package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums;

/**
 * Indicates if Market is only tradable via ICE Block Trade. This also means the screen trading is not allowed for the market. ‘Y’ or ‘N’
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsBlockOnly {

    /**
     * Only Tradable Via Ice Block Trade
     */
    YES('Y'),

    /**
     * Not Only Tradable Via Ice Block Trade
     */
    NO('N');

    private static final IsBlockOnly[] BY_WIRE = new IsBlockOnly[256];

    static {
        for (IsBlockOnly value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsBlockOnly(char wire) {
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
    public static IsBlockOnly get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
