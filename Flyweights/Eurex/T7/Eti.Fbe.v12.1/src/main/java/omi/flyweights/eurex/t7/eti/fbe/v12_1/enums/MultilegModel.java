package omi.flyweights.eurex.t7.eti.fbe.v12_1.enums;

/**
 * Defines the MultilegModel values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MultilegModel {

    /**
     * Predefined Multileg Security
     */
    PREDEFINED_MULTILEG_SECURITY((short) 0),

    /**
     * User-defined Multleg Security
     */
    USER_DEFINED_MULTILEG((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final MultilegModel[] BY_WIRE = new MultilegModel[256];

    static {
        for (MultilegModel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MultilegModel(short wire) {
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
    public static MultilegModel get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
