package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums;

/**
 * reason
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum PositionMoveReason {

    /**
     * position absorbed by a Liquidity Support Provider
     */
    LSP((byte) 1),

    /**
     * position assigned by Auto-Deleveraging
     */
    ADL((byte) 2);

    private static final PositionMoveReason[] BY_WIRE = new PositionMoveReason[256];

    static {
        for (PositionMoveReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    PositionMoveReason(byte wire) {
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
    public static PositionMoveReason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
