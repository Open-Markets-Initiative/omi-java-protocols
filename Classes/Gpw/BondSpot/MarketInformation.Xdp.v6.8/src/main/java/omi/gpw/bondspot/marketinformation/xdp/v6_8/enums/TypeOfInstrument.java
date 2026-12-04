package omi.gpw.bondspot.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Type of instrument
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TypeOfInstrument {

    /**
     * Index
     */
    INDEX(0, "Index"),

    /**
     * Equity Ordinary Shares
     */
    EQUITY_ORDINARY_SHARES(100, "Equity Ordinary Shares"),

    /**
     * Equity Preferred Shares
     */
    EQUITY_PREFERRED_SHARES(101, "Equity Preferred Shares"),

    /**
     * Equity Preference Shares
     */
    EQUITY_PREFERENCE_SHARES(102, "Equity Preference Shares"),

    /**
     * Equity Convertible Shares
     */
    EQUITY_CONVERTIBLE_SHARES(103, "Equity Convertible Shares"),

    /**
     * Equity Depositary Receipts
     */
    EQUITY_DEPOSITARY_RECEIPTS(104, "Equity Depositary Receipts"),

    /**
     * Equity Unit Trust Units
     */
    EQUITY_UNIT_TRUST_UNITS(105, "Equity Unit Trust Units"),

    /**
     * Equity Investment Trust Shares
     */
    EQUITY_INVESTMENT_TRUST_SHARES(106, "Equity Investment Trust Shares"),

    /**
     * Equity National Fund Certificates
     */
    EQUITY_NATIONAL_FUND_CERTIFICATES(107, "Equity National Fund Certificates"),

    /**
     * Equity Linked Allotment Rights
     */
    EQUITY_LINKED_ALLOTMENT_RIGHTS(108, "Equity Linked Allotment Rights"),

    /**
     * Equity Linked Subscription Rights
     */
    EQUITY_LINKED_SUBSCRIPTION_RIGHTS(109, "Equity Linked Subscription Rights"),

    /**
     * Equity Linked Issue Rights
     */
    EQUITY_LINKED_ISSUE_RIGHTS(110, "Equity Linked Issue Rights"),

    /**
     * Structured Product Cash Certificates
     */
    STRUCTURED_PRODUCT_CASH_CERTIFICATES(111, "Structured Product Cash Certificates"),

    /**
     * Equity Linked Subscription Warrants
     */
    EQUITY_LINKED_SUBSCRIPTION_WARRANTS(112, "Equity Linked Subscription Warrants"),

    /**
     * Bond Bonds
     */
    BOND_BONDS(200, "Bond Bonds"),

    /**
     * Bond Treasury Bonds
     */
    BOND_TREASURY_BONDS(201, "Bond Treasury Bonds"),

    /**
     * Bond Treasury Notes
     */
    BOND_TREASURY_NOTES(202, "Bond Treasury Notes"),

    /**
     * Bond Treasury Bills
     */
    BOND_TREASURY_BILLS(203, "Bond Treasury Bills"),

    /**
     * Bond Municipal Bond
     */
    BOND_MUNICIPAL_BOND(204, "Bond Municipal Bond"),

    /**
     * Bond Corporate Bonds
     */
    BOND_CORPORATE_BONDS(205, "Bond Corporate Bonds"),

    /**
     * Bond Commercial Papers
     */
    BOND_COMMERCIAL_PAPERS(206, "Bond Commercial Papers"),

    /**
     * Bond Convertible Bonds
     */
    BOND_CONVERTIBLE_BONDS(207, "Bond Convertible Bonds"),

    /**
     * Bond Mortgage Backed Bonds
     */
    BOND_MORTGAGE_BACKED_BONDS(208, "Bond Mortgage Backed Bonds"),

    /**
     * Bond Public Mortgage Bonds
     */
    BOND_PUBLIC_MORTGAGE_BONDS(209, "Bond Public Mortgage Bonds"),

    /**
     * Structured Product Cash Structured Bonds
     */
    STRUCTURED_PRODUCT_CASH_STRUCTURED_BONDS(210, "Structured Product Cash Structured Bonds"),

    /**
     * Tracker Etf
     */
    TRACKER_ETF(300, "Tracker Etf"),

    /**
     * Tracker Etn
     */
    TRACKER_ETN(301, "Tracker Etn"),

    /**
     * Tracker Etc
     */
    TRACKER_ETC(302, "Tracker Etc"),

    /**
     * Tracker Etv
     */
    TRACKER_ETV(303, "Tracker Etv"),

    /**
     * Structured Product Warrants
     */
    STRUCTURED_PRODUCT_WARRANTS(400, "Structured Product Warrants"),

    /**
     * Structured Product Warrants With Knock Out
     */
    STRUCTURED_PRODUCT_WARRANTS_WITH_KNOCK_OUT(401, "Structured Product Warrants With Knock Out"),

    /**
     * Structured Product Certificates With Knock Out
     */
    STRUCTURED_PRODUCT_CERTIFICATES_WITH_KNOCK_OUT(402, "Structured Product Certificates With Knock Out"),

    /**
     * Structured Product Leveraged Structured Certificates
     */
    STRUCTURED_PRODUCT_LEVERAGED_STRUCTURED_CERTIFICATES(403, "Structured Product Leveraged Structured Certificates"),

    /**
     * Structured Product Certificates
     */
    STRUCTURED_PRODUCT_CERTIFICATES(404, "Structured Product Certificates"),

    /**
     * Structured Product Structured Bonds
     */
    STRUCTURED_PRODUCT_STRUCTURED_BONDS(410, "Structured Product Structured Bonds"),

    /**
     * Futures Futures
     */
    FUTURES_FUTURES(500, "Futures Futures"),

    /**
     * Options Vanilla Options
     */
    OPTIONS_VANILLA_OPTIONS(600, "Options Vanilla Options"),

    /**
     * Options Binary Options
     */
    OPTIONS_BINARY_OPTIONS(601, "Options Binary Options"),

    /**
     * Participation Unit Index Participation Units
     */
    PARTICIPATION_UNIT_INDEX_PARTICIPATION_UNITS(700, "Participation Unit Index Participation Units");

    private final int wire;

    private final String description;

    TypeOfInstrument(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<TypeOfInstrument> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(INDEX);
            case 100 -> Optional.of(EQUITY_ORDINARY_SHARES);
            case 101 -> Optional.of(EQUITY_PREFERRED_SHARES);
            case 102 -> Optional.of(EQUITY_PREFERENCE_SHARES);
            case 103 -> Optional.of(EQUITY_CONVERTIBLE_SHARES);
            case 104 -> Optional.of(EQUITY_DEPOSITARY_RECEIPTS);
            case 105 -> Optional.of(EQUITY_UNIT_TRUST_UNITS);
            case 106 -> Optional.of(EQUITY_INVESTMENT_TRUST_SHARES);
            case 107 -> Optional.of(EQUITY_NATIONAL_FUND_CERTIFICATES);
            case 108 -> Optional.of(EQUITY_LINKED_ALLOTMENT_RIGHTS);
            case 109 -> Optional.of(EQUITY_LINKED_SUBSCRIPTION_RIGHTS);
            case 110 -> Optional.of(EQUITY_LINKED_ISSUE_RIGHTS);
            case 111 -> Optional.of(STRUCTURED_PRODUCT_CASH_CERTIFICATES);
            case 112 -> Optional.of(EQUITY_LINKED_SUBSCRIPTION_WARRANTS);
            case 200 -> Optional.of(BOND_BONDS);
            case 201 -> Optional.of(BOND_TREASURY_BONDS);
            case 202 -> Optional.of(BOND_TREASURY_NOTES);
            case 203 -> Optional.of(BOND_TREASURY_BILLS);
            case 204 -> Optional.of(BOND_MUNICIPAL_BOND);
            case 205 -> Optional.of(BOND_CORPORATE_BONDS);
            case 206 -> Optional.of(BOND_COMMERCIAL_PAPERS);
            case 207 -> Optional.of(BOND_CONVERTIBLE_BONDS);
            case 208 -> Optional.of(BOND_MORTGAGE_BACKED_BONDS);
            case 209 -> Optional.of(BOND_PUBLIC_MORTGAGE_BONDS);
            case 210 -> Optional.of(STRUCTURED_PRODUCT_CASH_STRUCTURED_BONDS);
            case 300 -> Optional.of(TRACKER_ETF);
            case 301 -> Optional.of(TRACKER_ETN);
            case 302 -> Optional.of(TRACKER_ETC);
            case 303 -> Optional.of(TRACKER_ETV);
            case 400 -> Optional.of(STRUCTURED_PRODUCT_WARRANTS);
            case 401 -> Optional.of(STRUCTURED_PRODUCT_WARRANTS_WITH_KNOCK_OUT);
            case 402 -> Optional.of(STRUCTURED_PRODUCT_CERTIFICATES_WITH_KNOCK_OUT);
            case 403 -> Optional.of(STRUCTURED_PRODUCT_LEVERAGED_STRUCTURED_CERTIFICATES);
            case 404 -> Optional.of(STRUCTURED_PRODUCT_CERTIFICATES);
            case 410 -> Optional.of(STRUCTURED_PRODUCT_STRUCTURED_BONDS);
            case 500 -> Optional.of(FUTURES_FUTURES);
            case 600 -> Optional.of(OPTIONS_VANILLA_OPTIONS);
            case 601 -> Optional.of(OPTIONS_BINARY_OPTIONS);
            case 700 -> Optional.of(PARTICIPATION_UNIT_INDEX_PARTICIPATION_UNITS);
            default -> Optional.empty();
        };
    }
}
