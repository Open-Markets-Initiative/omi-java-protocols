package omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.enums;

/**
 * 1: KOSPI 2: KOSDAQ 3: Derivatives 4: Bonds 6: KONEX 7: Commodities 8: Others (non-listed company, ABS·asset backed securities) 9: Common E: Emission G: Gold Spot.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PublicAnnouncementMarketCode {

    /**
     * Kospi
     */
    KOSPI('1'),

    /**
     * Kosdaq
     */
    KOSDAQ('2'),

    /**
     * Derivatives
     */
    DERIVATIVES('3'),

    /**
     * Bonds
     */
    BONDS('4'),

    /**
     * Market Oversight
     */
    MARKET_OVERSIGHT('5'),

    /**
     * Konex
     */
    KONEX('6'),

    /**
     * Commodities
     */
    COMMODITIES('7'),

    /**
     * Others (non-listed company, ABS·asset backed securities)
     */
    OTHERS('8'),

    /**
     * Common
     */
    COMMON('9'),

    /**
     * Emission
     */
    EMISSION('E'),

    /**
     * Gold Spot
     */
    GOLD_SPOT('G');

    private static final PublicAnnouncementMarketCode[] BY_WIRE = new PublicAnnouncementMarketCode[256];

    static {
        for (PublicAnnouncementMarketCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PublicAnnouncementMarketCode(char wire) {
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
    public static PublicAnnouncementMarketCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
