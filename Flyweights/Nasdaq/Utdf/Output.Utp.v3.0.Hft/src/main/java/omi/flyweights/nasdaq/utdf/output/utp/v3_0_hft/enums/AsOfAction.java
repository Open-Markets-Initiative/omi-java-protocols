package omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.enums;

/**
 * As-Of Action
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AsOfAction {

    /**
     * As Of Trade Addition
     */
    AS_OF_TRADE_ADDITION('A'),

    /**
     * As Of Trade Cancel
     */
    AS_OF_TRADE_CANCEL('C');

    private static final AsOfAction[] BY_WIRE = new AsOfAction[256];

    static {
        for (AsOfAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AsOfAction(char wire) {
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
    public static AsOfAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
