package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Status of current usage vs limit: I = Info (current usage is below the warning level) L = Limit (usage is at or above the limit) R = Rejection (an order was rejected because either the limit is reached, or accepting the order would cause the limit to be exceeded) W = Warning (current usage is over the warning level)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UsageStatus {

    /**
     * Info Current Usage Is Below The Warning Level
     */
    INFO('I'),

    /**
     * Limit Usage Is At Or Above The Limit
     */
    LIMIT('L'),

    /**
     * Rejection An Order Was Rejected Because Either The Limit Is Reached Or Accepting The Order Would Cause The Limit To Be Exceeded
     */
    REJECTION('R'),

    /**
     * Warning Current Usage Is Over The Warning Level
     */
    WARNING('W');

    private static final UsageStatus[] BY_WIRE = new UsageStatus[256];

    static {
        for (UsageStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UsageStatus(char wire) {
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
    public static UsageStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
