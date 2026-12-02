package omi.flyweights.eurex.t7.eti.fbe.v11_0.enums;

/**
 * Defines the FreeText5DisclosureInstruction values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum FreeText5DisclosureInstruction {

    /**
     * No
     */
    NO((short) 0),

    /**
     * Yes
     */
    YES((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final FreeText5DisclosureInstruction[] BY_WIRE = new FreeText5DisclosureInstruction[256];

    static {
        for (FreeText5DisclosureInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    FreeText5DisclosureInstruction(short wire) {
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
    public static FreeText5DisclosureInstruction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
