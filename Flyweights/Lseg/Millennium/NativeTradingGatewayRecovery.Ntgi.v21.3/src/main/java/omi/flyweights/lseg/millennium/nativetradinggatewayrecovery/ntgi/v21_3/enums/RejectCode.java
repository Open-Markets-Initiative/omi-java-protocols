package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums;

/**
 * Code specifying the reason for the reject.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RejectCode {

    /**
     * The logon is accepted
     */
    ACCEPTED(0),

    /**
     * INVALID_USER_OR_CREDENTIALS
     */
    INVALID_USER_OR_CREDENTIALS(1),

    /**
     * USER_ALREADY_LOGGED_IN
     */
    USER_ALREADY_LOGGED_IN(2),

    /**
     * USER_NOT_LOGGEDIN
     */
    USER_NOT_LOGGED_IN(23);

    private static final RejectCode[] VALUES = values();

    private final int wire;

    RejectCode(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RejectCode get(int wire) {
        for (RejectCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
