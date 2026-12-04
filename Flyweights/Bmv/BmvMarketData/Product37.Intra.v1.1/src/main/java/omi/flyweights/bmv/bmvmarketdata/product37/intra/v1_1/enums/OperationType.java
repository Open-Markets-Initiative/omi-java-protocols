package omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.enums;

/**
 * Operation type, see operation type table in page 2
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OperationType {

    /**
     * At Close
     */
    AT_CLOSE('H'),

    /**
     * After Close
     */
    AFTER_CLOSE('D'),

    /**
     * Average Price
     */
    AVERAGE_PRICE('P'),

    /**
     * Inav At Close
     */
    INAV_AT_CLOSE('('),

    /**
     * Inav After Close
     */
    INAV_AFTER_CLOSE(')');

    private static final OperationType[] BY_WIRE = new OperationType[256];

    static {
        for (OperationType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OperationType(char wire) {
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
    public static OperationType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
