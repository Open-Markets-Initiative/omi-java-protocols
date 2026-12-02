package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums;

/**
 * Always "Y". If it is an invalid userid, system will close socket after 5 seconds without sending back a login response. Field renamed from "Status" in the PDF to disambiguate from sibling Status fields.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LoginStatus {

    /**
     * "Y" - login accepted.
     */
    ACCEPTED((short) 89);

    private static final LoginStatus[] BY_WIRE = new LoginStatus[256];

    static {
        for (LoginStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LoginStatus(short wire) {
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
    public static LoginStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
