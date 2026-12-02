package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Defines the permission type assigned to the gateway session.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UserSessionType {

    /**
     * Customer (all asset classes) and/or Equities Market Maker
     */
    CUSTOMER((short) 1),

    /**
     * Service Bureau
     */
    SERVICE_BUREAU((short) 2),

    /**
     * Designated Market Maker (DMM)
     */
    DESIGNATED_MARKET_MAKER((short) 3),

    /**
     * Options Market Maker
     */
    OPTIONS_MARKET_MAKER((short) 4),

    /**
     * Risk Admin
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
