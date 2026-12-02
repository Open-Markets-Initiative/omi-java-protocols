package omi.flyweights.eurex.t7.xti.fbe.v14_0.enums;

/**
 * Defines the DeliveryType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DeliveryType {

    /**
     * Auslandskassenverein
     */
    AKV((short) 1),

    /**
     * Girosammelverwahrung
     */
    GS((short) 2),

    /**
     * Streifbandverwahrung
     */
    STR((short) 3),

    /**
     * Wertpapierrechnung
     */
    WPR((short) 4),

    /**
     * Non-collective safe custody securities to be settled via T2S
     */
    AKT((short) 5),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final DeliveryType[] BY_WIRE = new DeliveryType[256];

    static {
        for (DeliveryType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DeliveryType(short wire) {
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
    public static DeliveryType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
