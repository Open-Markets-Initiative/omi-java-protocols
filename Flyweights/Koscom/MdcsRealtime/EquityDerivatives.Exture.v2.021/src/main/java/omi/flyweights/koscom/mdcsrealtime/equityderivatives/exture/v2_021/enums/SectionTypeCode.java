package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * 1: KOSDAQ Prime 2: KOSDAQ Venture 3: KOSDAQ Standard 4: KOSDAQ Growth A: Foreign Company(No Section Type) B: Investment Company(No Section Type) C: SPAC(No Section Type) D: ETF(No Section Type) E: Adm.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SectionTypeCode {

    /**
     * Kosdaq Prime
     */
    KOSDAQ_PRIME('1'),

    /**
     * Kosdaq Venture
     */
    KOSDAQ_VENTURE('2'),

    /**
     * Kosdaq Standard
     */
    KOSDAQ_STANDARD('3'),

    /**
     * Kosdaq Growth
     */
    KOSDAQ_GROWTH('4'),

    /**
     * Foreign Company(No Section Type)
     */
    FOREIGN_COMPANY('A'),

    /**
     * Investment Company(No Section Type)
     */
    INVESTMENT_COMPANY('B'),

    /**
     * SPAC(No Section Type)
     */
    SPAC('C'),

    /**
     * ETF(No Section Type)
     */
    ETF('D'),

    /**
     * Administrative Issues(No Section Type)
     */
    ADMINISTRATIVE_ISSUES('E'),

    /**
     * Investment caution Attention issue(No Section Type)
     */
    INVESTMENT_CAUTION_ATTENTION_ISSUE('F'),

    /**
     * Others(No Section Type)
     */
    OTHERS('Z'),

    /**
     * General Company
     */
    GENERAL_COMPANY('X'),

    /**
     * Start Up Company
     */
    START_UP_COMPANY('Y'),

    /**
     * Crowdfunding Company
     */
    CROWDFUNDING_COMPANY('W'),

    /**
     * Market Transfer Company Division
     */
    MARKET_TRANSFER_COMPANY_DIVISION('T');

    private static final SectionTypeCode[] BY_WIRE = new SectionTypeCode[256];

    static {
        for (SectionTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SectionTypeCode(char wire) {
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
    public static SectionTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
