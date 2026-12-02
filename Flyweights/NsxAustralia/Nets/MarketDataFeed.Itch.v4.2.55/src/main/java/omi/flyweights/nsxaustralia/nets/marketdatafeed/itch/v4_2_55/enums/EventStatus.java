package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.enums;

/**
 * Current status of the event.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventStatus {

    /**
     * Scheduled
     */
    SCHEDULED('S'),

    /**
     * Canceled
     */
    CANCELED('C'),

    /**
     * Triggered
     */
    TRIGGERED('T');

    private static final EventStatus[] BY_WIRE = new EventStatus[256];

    static {
        for (EventStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EventStatus(char wire) {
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
    public static EventStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
