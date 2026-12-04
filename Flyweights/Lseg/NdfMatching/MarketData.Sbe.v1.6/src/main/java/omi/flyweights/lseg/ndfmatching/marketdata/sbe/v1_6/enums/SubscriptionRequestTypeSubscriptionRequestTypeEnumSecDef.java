package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * SubscriptionRequestType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubscriptionRequestTypeSubscriptionRequestTypeEnumSecDef {

    /**
     * Snapshot
     */
    SNAPSHOT('0'),

    /**
     * Update
     */
    UPDATE('1'),

    /**
     * Unsubscribe
     */
    UNSUBSCRIBE('2');

    private static final SubscriptionRequestTypeSubscriptionRequestTypeEnumSecDef[] BY_WIRE = new SubscriptionRequestTypeSubscriptionRequestTypeEnumSecDef[256];

    static {
        for (SubscriptionRequestTypeSubscriptionRequestTypeEnumSecDef value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SubscriptionRequestTypeSubscriptionRequestTypeEnumSecDef(char wire) {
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
    public static SubscriptionRequestTypeSubscriptionRequestTypeEnumSecDef get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
