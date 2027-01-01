package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

/**
 * 1: 360 Days, 2: 365 Days, 3: 366 Days
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BondOddLotDaysBaseInterestTypeCode {

    /**
     * 360 Days
     */
    DAYS_360('1'),

    /**
     * 365 Days
     */
    DAYS_365('2'),

    /**
     * 366 Days
     */
    DAYS_366('3');

    private static final BondOddLotDaysBaseInterestTypeCode[] BY_WIRE = new BondOddLotDaysBaseInterestTypeCode[256];

    static {
        for (BondOddLotDaysBaseInterestTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BondOddLotDaysBaseInterestTypeCode(char wire) {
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
    public static BondOddLotDaysBaseInterestTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
