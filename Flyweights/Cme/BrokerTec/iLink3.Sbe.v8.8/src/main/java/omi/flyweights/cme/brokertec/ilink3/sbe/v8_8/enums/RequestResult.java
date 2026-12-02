package omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums;

/**
 * Status of party details list request
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RequestResult {

    /**
     * Valid Request
     */
    VALID_REQUEST((short) 0),

    /**
     * No Data Found That Matched Selection Criteria
     */
    NO_DATA_FOUND_THAT_MATCHED_SELECTION_CRITERIA((short) 2),

    /**
     * Not Authorized to Retrieve Data
     */
    NOT_AUTHORIZEDTO_RETRIEVE_DATA((short) 3),

    /**
     * Data Temporarily Unavailable
     */
    DATA_TEMPORARILY_UNAVAILABLE((short) 4);

    private static final RequestResult[] BY_WIRE = new RequestResult[256];

    static {
        for (RequestResult value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RequestResult(short wire) {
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
    public static RequestResult get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
