package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums;

/**
 * MDReqRejReason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MdReqRejReason {

    /**
     * DuplicateMdReqID
     */
    DUPLICATE_MD_REQ_ID('1'),

    /**
     * TooManySubscriptions
     */
    TOO_MANY_SUBSCRIPTIONS('2'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~'),

    /**
     * MDReqRejReason
     */
    NO_VALUE('0');

    private static final MdReqRejReason[] BY_WIRE = new MdReqRejReason[256];

    static {
        for (MdReqRejReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MdReqRejReason(char wire) {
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
    public static MdReqRejReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
