package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * restatementReason
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum RestatementReason {

    /**
     * PriceAdjustRepricing
     */
    PRICE_ADJUST_REPRICING((byte) 1),

    /**
     * DrillThroughProtectionRepricing
     */
    DRILL_THROUGH_PROTECTION_REPRICING((byte) 2),

    /**
     * TradingHalt
     */
    TRADING_HALT((byte) 3),

    /**
     * SUMConclusion
     */
    SUM_CONCLUSION((byte) 4),

    /**
     * BookResubmission
     */
    BOOK_RESUBMISSION((byte) 5);

    private static final RestatementReason[] BY_WIRE = new RestatementReason[256];

    static {
        for (RestatementReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    RestatementReason(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RestatementReason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
