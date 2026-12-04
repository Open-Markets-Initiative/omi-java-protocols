package omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.enums;

/**
 * Type of client. Not used by the derivatives market
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClientCategory {

    /**
     * Client
     */
    CLIENT((short) 1),

    /**
     * House
     */
    HOUSE((short) 2),

    /**
     * Fund
     */
    FUND((short) 7),

    /**
     * Investment Trust
     */
    INVESTMENT_TRUST((short) 9),

    /**
     * Primary Dealer Govt
     */
    PRIMARY_DEALER_GOVT((short) 10),

    /**
     * Primary Dealer Corp
     */
    PRIMARY_DEALER_CORP((short) 11),

    /**
     * Portfolio Mgmt Company
     */
    PORTFOLIO_MGMT_COMPANY((short) 12);

    private static final ClientCategory[] BY_WIRE = new ClientCategory[256];

    static {
        for (ClientCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ClientCategory(short wire) {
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
    public static ClientCategory get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
