package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums;

/**
 * role
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Role {

    /**
     * this portfolio is the source of the move (the liquidated portfolio)
     */
    TAKER((byte) 1),

    /**
     * this portfolio received the moved position (LSP or ADL counterparty)
     */
    MAKER((byte) 2);

    private static final Role[] BY_WIRE = new Role[256];

    static {
        for (Role value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    Role(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static Role get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
