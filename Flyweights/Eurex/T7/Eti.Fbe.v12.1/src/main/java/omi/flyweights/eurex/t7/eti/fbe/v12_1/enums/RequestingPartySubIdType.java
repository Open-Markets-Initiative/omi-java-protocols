package omi.flyweights.eurex.t7.eti.fbe.v12_1.enums;

/**
 * Defines the RequestingPartySubIdType values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RequestingPartySubIdType {

    /**
     * Requester
     */
    REQUESTER(5000),

    /**
     * Responder
     */
    RESPONDER(5001),

    /**
     * Both (Requester and Responder)
     */
    BOTH(5002),

    /**
     * System
     */
    SYSTEM(5003),

    /**
     * No Value
     */
    NO_VALUE(65535);

    private static final RequestingPartySubIdType[] VALUES = values();

    private final int wire;

    RequestingPartySubIdType(int wire) {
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
    public static RequestingPartySubIdType get(int wire) {
        for (RequestingPartySubIdType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
