package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums;

/**
 * Defines the PriceFormation values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceFormation {

    /**
     * Negotiated Trade Subject to Conditions Other Than The Current Market Price (PRIC) Please note that this is not needed or supported on BXE or CXE. For MMT Level 3.8 ’Contribution to Price Formation or the Price Discovery Process’, supported values are: Not specified or P = Plain-Vanilla Trade
     */
    NEGOTIATED_TRADE_SUBJECT_TO_CONDITIONS_OTHER_THAN_THE('3'),

    /**
     * Non-Price Forming Trade (NPFT) Effective 1 December 2025, on BXE and CXE, this value will be ignored if used on a RTS2 instrument.
     */
    NON_PRICE_FORMING_TRADE('T');

    private static final PriceFormation[] BY_WIRE = new PriceFormation[256];

    static {
        for (PriceFormation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceFormation(char wire) {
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
    public static PriceFormation get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
