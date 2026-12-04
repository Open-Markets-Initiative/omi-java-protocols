package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums;

/**
 * Type of firm that owns the risk control
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RiskUserType {

    /**
     * Entering firm owns the risk control
     */
    ENTERING_FIRM('E'),

    /**
     * Clearing firm owns the risk control
     */
    CLEARING_FIRM('C'),

    /**
     * Options market maker firm owns the risk control
     */
    OPTIONS_MARKET_MAKER_FIRM('O');

    private static final RiskUserType[] BY_WIRE = new RiskUserType[256];

    static {
        for (RiskUserType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RiskUserType(char wire) {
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
    public static RiskUserType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
