package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums;

/**
 * See Time in Force Field (TIF)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Tif {

    /**
     * Day
     */
    DAY('D'),

    /**
     * Fill or Kill
     */
    FOK('F'),

    /**
     * Immediate or Cancel
     */
    IOC('I');

    private static final Tif[] BY_WIRE = new Tif[256];

    static {
        for (Tif value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Tif(char wire) {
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
    public static Tif get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
