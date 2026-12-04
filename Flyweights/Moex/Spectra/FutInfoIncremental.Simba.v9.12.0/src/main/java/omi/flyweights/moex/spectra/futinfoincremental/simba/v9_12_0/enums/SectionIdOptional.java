package omi.flyweights.moex.spectra.futinfoincremental.simba.v9_12_0.enums;

/**
 * SectionID
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SectionIdOptional {

    /**
     * SectionID
     */
    NO_VALUE(-2147483648),

    /**
     * All sections
     */
    ALL_SECTIONS(0),

    /**
     * Stock section
     */
    STOCK_SECTION(1),

    /**
     * Commodity section
     */
    COMMODITY_SECTION(2),

    /**
     * Money section
     */
    MONEY_SECTION(3);

    private static final SectionIdOptional[] VALUES = values();

    private final int wire;

    SectionIdOptional(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SectionIdOptional get(int wire) {
        for (SectionIdOptional value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
