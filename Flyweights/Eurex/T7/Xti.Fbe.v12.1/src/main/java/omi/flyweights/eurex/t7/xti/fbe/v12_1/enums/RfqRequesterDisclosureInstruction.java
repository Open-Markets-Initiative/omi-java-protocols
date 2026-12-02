package omi.flyweights.eurex.t7.xti.fbe.v12_1.enums;

/**
 * Defines the RfqRequesterDisclosureInstruction values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RfqRequesterDisclosureInstruction {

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

    private static final RfqRequesterDisclosureInstruction[] BY_WIRE = new RfqRequesterDisclosureInstruction[256];

    static {
        for (RfqRequesterDisclosureInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RfqRequesterDisclosureInstruction(short wire) {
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
    public static RfqRequesterDisclosureInstruction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
