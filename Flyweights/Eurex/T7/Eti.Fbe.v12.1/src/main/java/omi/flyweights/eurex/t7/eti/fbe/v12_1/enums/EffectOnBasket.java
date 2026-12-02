package omi.flyweights.eurex.t7.eti.fbe.v12_1.enums;

/**
 * Defines the EffectOnBasket values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EffectOnBasket {

    /**
     * Add volume
     */
    ADD_VOLUME((short) 1),

    /**
     * Remove volume
     */
    REMOVE_VOLUME((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final EffectOnBasket[] BY_WIRE = new EffectOnBasket[256];

    static {
        for (EffectOnBasket value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EffectOnBasket(short wire) {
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
    public static EffectOnBasket get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
