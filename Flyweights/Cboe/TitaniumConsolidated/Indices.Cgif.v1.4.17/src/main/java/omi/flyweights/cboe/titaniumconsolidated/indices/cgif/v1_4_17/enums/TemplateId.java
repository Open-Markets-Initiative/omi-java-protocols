package omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.enums;

/**
 * Template identifier used for decoding the message structure.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * Heartbeat / line integrity message transmitted every 5 seconds. Contains only the standard message header (MessageType "0").
     */
    HEARTBEAT_MESSAGE((short) 16),

    /**
     * Index Value message containing values associated with a calculated index. May include Index Value, Bid, and Ask MDEntries.
     */
    INDEX_VALUE_MESSAGE((short) 22),

    /**
     * Contributor Value message containing values associated with a given symbol or index, transmitted when received by Cboe.
     */
    CONTRIBUTOR_VALUE_MESSAGE((short) 23),

    /**
     * Index Summary message containing values associated with start or end of day. Includes an effective business date for reference.
     */
    INDEX_SUMMARY_MESSAGE((short) 24),

    /**
     * Index Value With Status message contains the values associated with a calculated index along with a status describing whether the value is indicative or not. Valid entry types include close and settlement markers.
     */
    INDEX_VALUE_WITH_STATUS_MESSAGE((short) 25),

    /**
     * Index Value With Session message contains the values associated with a calculated index, the trading session in which the value was produced and the business date to which the value applies (effective TBD).
     */
    INDEX_VALUE_WITH_SESSION_MESSAGE((short) 27),

    /**
     * Index Definition message published for every index within each cycle. Contains index information including current status, channel name, current trading date, data source, and description. Published on the Cboe Global Indices Definition Feed (CGIDF).
     */
    INDEX_DEFINITION_MESSAGE((short) 26);

    private static final TemplateId[] BY_WIRE = new TemplateId[256];

    static {
        for (TemplateId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TemplateId(short wire) {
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
    public static TemplateId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
