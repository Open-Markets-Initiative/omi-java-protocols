package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * SubscriptionRequestType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubscriptionRequestTypeSubscriptionRequestTypeEnum {

    /**
     * Snapshot
     */
    SNAPSHOT('0'),

    /**
     * Subscribe
     */
    SUBSCRIBE('1'),

    /**
     * Unsubscribe
     */
    UNSUBSCRIBE('2');

    private static final SubscriptionRequestTypeSubscriptionRequestTypeEnum[] BY_WIRE = new SubscriptionRequestTypeSubscriptionRequestTypeEnum[256];

    static {
        for (SubscriptionRequestTypeSubscriptionRequestTypeEnum value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SubscriptionRequestTypeSubscriptionRequestTypeEnum(char wire) {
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
    public static SubscriptionRequestTypeSubscriptionRequestTypeEnum get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
