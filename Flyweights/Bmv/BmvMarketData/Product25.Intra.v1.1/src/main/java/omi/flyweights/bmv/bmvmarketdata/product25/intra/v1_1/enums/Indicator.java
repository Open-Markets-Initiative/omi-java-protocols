package omi.flyweights.bmv.bmvmarketdata.product25.intra.v1_1.enums;

/**
 * Denotes if the execution must be reflected for the volume calculations: "N" – No, "Y" – Yes In the case of the BMV this field does not apply and will be sent blank.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Indicator {

    /**
     * No
     */
    NO('N'),

    /**
     * Yes
     */
    YES('Y');

    private static final Indicator[] BY_WIRE = new Indicator[256];

    static {
        for (Indicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Indicator(char wire) {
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
    public static Indicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
