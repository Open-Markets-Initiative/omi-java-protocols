package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums;

/**
 * Flag indicating if there are more broker numbers in the queue.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BqMoreFlag {

    /**
     * More Broker Numbers Exist In The Queue
     */
    MORE_BROKER_NUMBERS_EXIST_IN_THE_QUEUE('Y'),

    /**
     * No More Exist
     */
    NO_MORE_EXIST('N');

    private static final BqMoreFlag[] BY_WIRE = new BqMoreFlag[256];

    static {
        for (BqMoreFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BqMoreFlag(char wire) {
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
    public static BqMoreFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
