package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * securityRequestType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityRequestType {

    /**
     * CreateStrategy
     */
    CREATE_STRATEGY((short) 1),

    /**
     * RequestListofFutures
     */
    REQUEST_LISTOF_FUTURES((short) 3),

    /**
     * RequestListofOptions
     */
    REQUEST_LISTOF_OPTIONS((short) 100),

    /**
     * RequestListofStrategies
     */
    REQUEST_LISTOF_STRATEGIES((short) 101),

    /**
     * CreateFlexOption
     */
    CREATE_FLEX_OPTION((short) 102),

    /**
     * CreateFlexExpiry
     */
    CREATE_FLEX_EXPIRY((short) 103),

    /**
     * RequestListOfProducts
     */
    REQUEST_LIST_OF_PRODUCTS((short) 104);

    private static final SecurityRequestType[] BY_WIRE = new SecurityRequestType[256];

    static {
        for (SecurityRequestType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityRequestType(short wire) {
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
    public static SecurityRequestType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
