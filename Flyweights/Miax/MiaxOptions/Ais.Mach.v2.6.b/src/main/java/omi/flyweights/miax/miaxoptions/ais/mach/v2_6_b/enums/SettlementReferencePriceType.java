package omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.enums;

/**
 * Type of the Settlement Reference Price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementReferencePriceType {

    /**
     * TSRP
     */
    EXPECTED_OPENING_PRICE('E'),

    /**
     * TSRP
     */
    AUCTION_ONLY_PRICE('A'),

    /**
     * TSRP
     */
    OPENING_PRICE('O'),

    /**
     * FSRP
     */
    FINAL_SETTLEMENT_REFERENCE_PRICE('S');

    private static final SettlementReferencePriceType[] BY_WIRE = new SettlementReferencePriceType[256];

    static {
        for (SettlementReferencePriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlementReferencePriceType(char wire) {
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
    public static SettlementReferencePriceType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
