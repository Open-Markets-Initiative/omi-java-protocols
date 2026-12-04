package omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.enums;

/**
 * Type of the replay request message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ReplayMessageType {

    /**
     * Message replay request
     */
    REPLAY_REQUEST(1);

    private static final ReplayMessageType[] VALUES = values();

    private final int wire;

    ReplayMessageType(int wire) {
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
    public static ReplayMessageType get(int wire) {
        for (ReplayMessageType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
