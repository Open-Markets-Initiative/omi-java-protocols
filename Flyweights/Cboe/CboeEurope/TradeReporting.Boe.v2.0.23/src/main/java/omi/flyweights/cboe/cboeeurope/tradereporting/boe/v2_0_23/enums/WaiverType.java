package omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_23.enums;

/**
 * Defines the WaiverType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum WaiverType {

    /**
     * No Waiver Type
     */
    NO_WAIVER_TYPE('-'),

    /**
     * Reference Price (Dark Book) (for MTF only) (RFPT)
     */
    REFERENCE_PRICE('3'),

    /**
     * Pre-Trade Transparency Waiver for Illiquid Instrument (for SI only) (ILQD)
     */
    PRE_TRADE_TRANSPARENCY_WAIVER_FOR_ILLIQUID_INSTRUMENT('4'),

    /**
     * Pre-Trade Transparency Waiver for Above Standard Mar- ket Size (for SI only) (SIZE)
     */
    PRE_TRADE_TRANSPARENCY_WAIVER_FOR_ABOVE_STANDARD_MARKET_SIZE('5'),

    /**
     * Pre-Trade Transparency Waiver for Illiquid Instrument (for SI only) (ILQD) AND Pre-Trade Transparency Waiver for Above Standard Market Size (for SI only) (SIZE) Each Pre-Trade Transparency Waiver is represented by a dis- tinct value that can be requested individually. Waivers that can be applied together are represented by a value that indi- cates both waivers being set together. Based upon what is requested, the system calculates which of these are valid. The business confirmation contains the waiver(s) that have been appplied.
     */
    PRE_TRADE_TRANSPARENCY_WAIVER_FOR_ILLIQUID_INSTRUMENT_AND_FOR_ABOVE_STANDARD_MARKET_SIZE('B');

    private static final WaiverType[] BY_WIRE = new WaiverType[256];

    static {
        for (WaiverType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    WaiverType(char wire) {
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
    public static WaiverType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
