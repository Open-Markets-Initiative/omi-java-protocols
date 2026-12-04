package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

/**
 * Not used for request.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum Action {

    /**
     * File Download
     */
    FILE_DOWNLOAD(0),

    /**
     * Delete
     */
    DELETE(1),

    /**
     * Insert
     */
    INSERT(2),

    /**
     * Update
     */
    UPDATE(3);

    private static final Action[] VALUES = values();

    private final int wire;

    Action(int wire) {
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
    public static Action get(int wire) {
        for (Action value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
