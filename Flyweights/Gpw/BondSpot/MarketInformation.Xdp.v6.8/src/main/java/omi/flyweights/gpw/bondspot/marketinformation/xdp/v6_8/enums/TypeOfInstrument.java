package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums;

/**
 * Type of instrument
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TypeOfInstrument {

    /**
     * Index
     */
    INDEX(0),

    /**
     * Equity Ordinary Shares
     */
    EQUITY_ORDINARY_SHARES(100),

    /**
     * Equity Preferred Shares
     */
    EQUITY_PREFERRED_SHARES(101),

    /**
     * Equity Preference Shares
     */
    EQUITY_PREFERENCE_SHARES(102),

    /**
     * Equity Convertible Shares
     */
    EQUITY_CONVERTIBLE_SHARES(103),

    /**
     * Equity Depositary Receipts
     */
    EQUITY_DEPOSITARY_RECEIPTS(104),

    /**
     * Equity Unit Trust Units
     */
    EQUITY_UNIT_TRUST_UNITS(105),

    /**
     * Equity Investment Trust Shares
     */
    EQUITY_INVESTMENT_TRUST_SHARES(106),

    /**
     * Equity National Fund Certificates
     */
    EQUITY_NATIONAL_FUND_CERTIFICATES(107),

    /**
     * Equity Linked Allotment Rights
     */
    EQUITY_LINKED_ALLOTMENT_RIGHTS(108),

    /**
     * Equity Linked Subscription Rights
     */
    EQUITY_LINKED_SUBSCRIPTION_RIGHTS(109),

    /**
     * Equity Linked Issue Rights
     */
    EQUITY_LINKED_ISSUE_RIGHTS(110),

    /**
     * Structured Product Cash Certificates
     */
    STRUCTURED_PRODUCT_CASH_CERTIFICATES(111),

    /**
     * Equity Linked Subscription Warrants
     */
    EQUITY_LINKED_SUBSCRIPTION_WARRANTS(112),

    /**
     * Bond Bonds
     */
    BOND_BONDS(200),

    /**
     * Bond Treasury Bonds
     */
    BOND_TREASURY_BONDS(201),

    /**
     * Bond Treasury Notes
     */
    BOND_TREASURY_NOTES(202),

    /**
     * Bond Treasury Bills
     */
    BOND_TREASURY_BILLS(203),

    /**
     * Bond Municipal Bond
     */
    BOND_MUNICIPAL_BOND(204),

    /**
     * Bond Corporate Bonds
     */
    BOND_CORPORATE_BONDS(205),

    /**
     * Bond Commercial Papers
     */
    BOND_COMMERCIAL_PAPERS(206),

    /**
     * Bond Convertible Bonds
     */
    BOND_CONVERTIBLE_BONDS(207),

    /**
     * Bond Mortgage Backed Bonds
     */
    BOND_MORTGAGE_BACKED_BONDS(208),

    /**
     * Bond Public Mortgage Bonds
     */
    BOND_PUBLIC_MORTGAGE_BONDS(209),

    /**
     * Structured Product Cash Structured Bonds
     */
    STRUCTURED_PRODUCT_CASH_STRUCTURED_BONDS(210),

    /**
     * Tracker Etf
     */
    TRACKER_ETF(300),

    /**
     * Tracker Etn
     */
    TRACKER_ETN(301),

    /**
     * Tracker Etc
     */
    TRACKER_ETC(302),

    /**
     * Tracker Etv
     */
    TRACKER_ETV(303),

    /**
     * Structured Product Warrants
     */
    STRUCTURED_PRODUCT_WARRANTS(400),

    /**
     * Structured Product Warrants With Knock Out
     */
    STRUCTURED_PRODUCT_WARRANTS_WITH_KNOCK_OUT(401),

    /**
     * Structured Product Certificates With Knock Out
     */
    STRUCTURED_PRODUCT_CERTIFICATES_WITH_KNOCK_OUT(402),

    /**
     * Structured Product Leveraged Structured Certificates
     */
    STRUCTURED_PRODUCT_LEVERAGED_STRUCTURED_CERTIFICATES(403),

    /**
     * Structured Product Certificates
     */
    STRUCTURED_PRODUCT_CERTIFICATES(404),

    /**
     * Structured Product Structured Bonds
     */
    STRUCTURED_PRODUCT_STRUCTURED_BONDS(410),

    /**
     * Futures Futures
     */
    FUTURES_FUTURES(500),

    /**
     * Options Vanilla Options
     */
    OPTIONS_VANILLA_OPTIONS(600),

    /**
     * Options Binary Options
     */
    OPTIONS_BINARY_OPTIONS(601),

    /**
     * Participation Unit Index Participation Units
     */
    PARTICIPATION_UNIT_INDEX_PARTICIPATION_UNITS(700);

    private static final TypeOfInstrument[] VALUES = values();

    private final int wire;

    TypeOfInstrument(int wire) {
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
    public static TypeOfInstrument get(int wire) {
        for (TypeOfInstrument value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
