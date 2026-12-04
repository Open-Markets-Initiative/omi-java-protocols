package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

/**
 * Identifies if Trade is a Public Customer
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CustomerIndicator {

    /**
     * Not A Public Customer
     */
    NOT_A_PUBLIC_CUSTOMER((short) 0),

    /**
     * Public Customer
     */
    PUBLIC_CUSTOMER((short) 1);

    private static final CustomerIndicator[] BY_WIRE = new CustomerIndicator[256];

    static {
        for (CustomerIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CustomerIndicator(short wire) {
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
    public static CustomerIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
