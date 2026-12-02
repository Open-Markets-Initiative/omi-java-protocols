package omi.flyweights.eurex.t7.eti.fbe.v12_0.enums;

/**
 * Defines the NewsRtmServiceStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NewsRtmServiceStatus {

    /**
     * Unavailable
     */
    UNAVAILABLE((short) 0),

    /**
     * Available
     */
    AVAILABLE((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final NewsRtmServiceStatus[] BY_WIRE = new NewsRtmServiceStatus[256];

    static {
        for (NewsRtmServiceStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    NewsRtmServiceStatus(short wire) {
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
    public static NewsRtmServiceStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
