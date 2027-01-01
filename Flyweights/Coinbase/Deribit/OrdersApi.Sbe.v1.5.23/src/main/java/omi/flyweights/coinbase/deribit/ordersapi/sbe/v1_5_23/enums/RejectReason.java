package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums;

/**
 * reason
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum RejectReason {

    /**
     * INVALID_SCHEMA_ID
     */
    INVALID_SCHEMA_ID((byte) 1),

    /**
     * INVALID_TEMPLATE_ID
     */
    INVALID_TEMPLATE_ID((byte) 2),

    /**
     * INVALID_BLOCK_LENGTH
     */
    INVALID_BLOCK_LENGTH((byte) 3),

    /**
     * INVALID_FIELD_VALUE
     */
    INVALID_FIELD_VALUE((byte) 4),

    /**
     * MESSAGE_DISABLED
     */
    MESSAGE_DISABLED((byte) 5),

    /**
     * GATEWAY_NOT_ACTIVE
     */
    GATEWAY_NOT_ACTIVE((byte) 6),

    /**
     * message type not in portfolio whitelist
     */
    MESSAGE_NOT_PERMITTED((byte) 7);

    private static final RejectReason[] BY_WIRE = new RejectReason[256];

    static {
        for (RejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    RejectReason(byte wire) {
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
    public static RejectReason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
