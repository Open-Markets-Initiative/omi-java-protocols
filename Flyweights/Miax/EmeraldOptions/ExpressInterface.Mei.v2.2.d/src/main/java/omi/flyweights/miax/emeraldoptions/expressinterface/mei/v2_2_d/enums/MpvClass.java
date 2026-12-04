package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.enums;

/**
 * This valid width record is applicable for Options in this MPV class
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MpvClass {

    /**
     * Price &lt;= $3: Penny (0.01); Price &gt; $3: Penny (0.01)
     */
    PENNY('P'),

    /**
     * Price &lt;= $3: Penny (0.01); Price &gt; $3: Nickel (0.05)
     */
    PENNY_NICKEL('N'),

    /**
     * Price &lt;= $3: Nickel (0.05); Price &gt; $3: Dime (0.10)
     */
    NICKEL_DIME('D');

    private static final MpvClass[] BY_WIRE = new MpvClass[256];

    static {
        for (MpvClass value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MpvClass(char wire) {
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
    public static MpvClass get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
