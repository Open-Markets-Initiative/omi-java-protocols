package omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_1.enums;

/**
 * Set to the result code of the login request
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ResultCode {

    /**
     * Accepted
     */
    ACCEPTED('A'),

    /**
     * Out Of Service
     */
    OUT_OF_SERVICE('O'),

    /**
     * Incorrect User Id
     */
    INCORRECT_USER_ID('U'),

    /**
     * Incorrect Sequence Number
     */
    INCORRECT_SEQUENCE_NUMBER('S'),

    /**
     * Incorrect Packet Type
     */
    INCORRECT_PACKET_TYPE('T'),

    /**
     * Incorrect Mcg Number
     */
    INCORRECT_MCG_NUMBER('M'),

    /**
     * Other Error
     */
    OTHER_ERROR('Z');

    private static final ResultCode[] BY_WIRE = new ResultCode[256];

    static {
        for (ResultCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ResultCode(char wire) {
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
    public static ResultCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
