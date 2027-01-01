package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * 0: Futures 1: ATM 2: ITM 3: OTM.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AtmTypeCode {

    /**
     * Futures
     */
    FUTURES('0'),

    /**
     * Atm
     */
    ATM('1'),

    /**
     * Itm
     */
    ITM('2'),

    /**
     * Otm
     */
    OTM('3');

    private static final AtmTypeCode[] BY_WIRE = new AtmTypeCode[256];

    static {
        for (AtmTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AtmTypeCode(char wire) {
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
    public static AtmTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
