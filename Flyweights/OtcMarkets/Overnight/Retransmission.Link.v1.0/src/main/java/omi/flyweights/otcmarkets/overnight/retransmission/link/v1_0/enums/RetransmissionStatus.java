package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums;

/**
 * "Y" - retransmission will follow as requested. "N" - request ignored. Field renamed from "Status" in the PDF to disambiguate from sibling Status fields.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RetransmissionStatus {

    /**
     * "Y" - retransmission will follow as requested.
     */
    WILL_FOLLOW((short) 89),

    /**
     * "N" - request ignored.
     */
    REQUEST_IGNORED((short) 78);

    private static final RetransmissionStatus[] BY_WIRE = new RetransmissionStatus[256];

    static {
        for (RetransmissionStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RetransmissionStatus(short wire) {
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
    public static RetransmissionStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
