package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * KOSPI200 Sector Index Industry Code (ST,MF,RT,SC,IF) 0: N/A 1: Constructions 2: Heavy Industries 3: Steels &amp; Materials 4: Energy &amp; Chemicals 5: IT 6: Finances 7: Consumer Staples 8: Consumer Discretio.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Kospi200SectorCode1 {

    /**
     * N/A
     */
    NOT_APPLICABLE('0'),

    /**
     * Constructions
     */
    CONSTRUCTIONS('1'),

    /**
     * Heavy Industries
     */
    HEAVY_INDUSTRIES('2'),

    /**
     * Steels &amp; Materials
     */
    STEELS_AND_MATERIALS('3'),

    /**
     * Energy &amp; Chemicals
     */
    ENERGY_AND_CHEMICALS('4'),

    /**
     * It
     */
    IT('5'),

    /**
     * Finances
     */
    FINANCES('6'),

    /**
     * Consumer Staples
     */
    CONSUMER_STAPLES('7'),

    /**
     * Consumer Discretionary
     */
    CONSUMER_DISCRETIONARY('8'),

    /**
     * Industrials
     */
    INDUSTRIALS('9'),

    /**
     * Health Care
     */
    HEALTH_CARE('A'),

    /**
     * Communication Service
     */
    COMMUNICATION_SERVICE('B');

    private static final Kospi200SectorCode1[] BY_WIRE = new Kospi200SectorCode1[256];

    static {
        for (Kospi200SectorCode1 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Kospi200SectorCode1(char wire) {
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
    public static Kospi200SectorCode1 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
