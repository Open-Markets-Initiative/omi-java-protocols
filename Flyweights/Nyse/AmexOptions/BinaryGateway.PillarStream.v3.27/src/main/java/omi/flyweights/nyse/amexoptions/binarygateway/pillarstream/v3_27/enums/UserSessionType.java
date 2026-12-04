package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums;

/**
 * Permission type assigned to the gateway session
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UserSessionType {

    /**
     * Customer and/or Equities Market Maker session
     */
    CUSTOMER((short) 1),

    /**
     * Service Bureau session
     */
    SERVICE_BUREAU((short) 2),

    /**
     * Options Market Maker session
     */
    OPTIONS_MARKET_MAKER((short) 4),

    /**
     * Risk Administrator session
     */
    RISK_ADMIN((short) 12);

    private static final UserSessionType[] BY_WIRE = new UserSessionType[256];

    static {
        for (UserSessionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    UserSessionType(short wire) {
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
    public static UserSessionType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
