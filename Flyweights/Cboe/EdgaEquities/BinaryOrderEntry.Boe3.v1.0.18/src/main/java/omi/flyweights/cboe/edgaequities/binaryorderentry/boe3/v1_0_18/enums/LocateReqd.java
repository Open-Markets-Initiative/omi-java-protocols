package omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.enums;

/**
 * Optional, only processed for Sell Short and Sell Short Exempt orders
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LocateReqd {

    /**
     * Client Affirms Ability To Borrow Default
     */
    CLIENT_AFFIRMS_ABILITY_TO_BORROW_DEFAULT('N'),

    /**
     * Client Does Not Affirm Ability To Borrow Results In Reject
     */
    CLIENT_DOES_NOT_AFFIRM_ABILITY_TO_BORROW_RESULTS_IN_REJECT('Y');

    private static final LocateReqd[] BY_WIRE = new LocateReqd[256];

    static {
        for (LocateReqd value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LocateReqd(char wire) {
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
    public static LocateReqd get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
