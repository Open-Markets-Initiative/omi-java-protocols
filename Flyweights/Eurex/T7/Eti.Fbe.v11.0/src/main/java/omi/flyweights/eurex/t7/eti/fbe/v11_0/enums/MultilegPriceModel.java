package omi.flyweights.eurex.t7.eti.fbe.v11_0.enums;

/**
 * Defines the MultilegPriceModel values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MultilegPriceModel {

    /**
     * leg level prices provided by system
     */
    STANDARD((short) 0),

    /**
     * leg level prices provided by user
     */
    USER_DEFINED((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final MultilegPriceModel[] BY_WIRE = new MultilegPriceModel[256];

    static {
        for (MultilegPriceModel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MultilegPriceModel(short wire) {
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
    public static MultilegPriceModel get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
