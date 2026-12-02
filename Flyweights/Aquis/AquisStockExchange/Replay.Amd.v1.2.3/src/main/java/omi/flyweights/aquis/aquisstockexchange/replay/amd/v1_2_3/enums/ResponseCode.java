package omi.flyweights.aquis.aquisstockexchange.replay.amd.v1_2_3.enums;

/**
 * Replay response code
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ResponseCode {

    /**
     * Login successful
     */
    LOGIN_SUCCESSFUL((short) 0),

    /**
     * Bad beginSeqNo in Resend Request
     */
    BAD_BEGIN_SEQ_NO((short) 1),

    /**
     * Bad endSeqNo in Resend Request
     */
    BAD_END_SEQ_NO((short) 2);

    private static final ResponseCode[] BY_WIRE = new ResponseCode[256];

    static {
        for (ResponseCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ResponseCode(short wire) {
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
    public static ResponseCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
