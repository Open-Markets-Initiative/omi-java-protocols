package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Received Dept Id 2
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReceivedDeptId2 {

    /**
     * Orders Placed Through The Internet
     */
    ORDERS_PLACED_THROUGH_THE_INTERNET('I'),

    /**
     * Orders Placed Through The Bank Branch Network
     */
    ORDERS_PLACED_THROUGH_THE_BANK_BRANCH_NETWORK('B'),

    /**
     * Orders Placed Through Automatic Trading Systems
     */
    ORDERS_PLACED_THROUGH_AUTOMATIC_TRADING_SYSTEMS('T'),

    /**
     * Orders Placed By Important Clients
     */
    ORDERS_PLACED_BY_IMPORTANT_CLIENTS('C'),

    /**
     * Others
     */
    OTHERS('O'),

    /**
     * Na Workstation
     */
    NA_WORKSTATION(' ');

    private static final ReceivedDeptId2[] BY_WIRE = new ReceivedDeptId2[256];

    static {
        for (ReceivedDeptId2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReceivedDeptId2(char wire) {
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
    public static ReceivedDeptId2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
