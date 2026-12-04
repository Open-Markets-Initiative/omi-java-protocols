package omi.flyweights.txse.txseequities.bale.rake.v1_1.enums;

/**
 * Enum TradingSessionStatusRegulatoryHaltReason. Regulatory reasons for trading halts and pauses.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionStatusRegulatoryHaltReason {

    /**
     * Reason not available or not applicable (CTA: Space, UTP: Space).
     */
    REASON_NOT_AVAILABLE((byte) 0),

    /**
     * Trading halted pending release of material news (CTA: P, UTP: T1).
     */
    NEWS_PENDING((byte) 1),

    /**
     * Trading halted for dissemination of material news (CTA: D, UTP: T2).
     */
    NEWS_DISSEMINATION((byte) 2),

    /**
     * Additional information requested by the listing exchange (UTP: T12).
     */
    INFO_REQUESTED((byte) 3),

    /**
     * Order imbalance (CTA: I).
     */
    ORDER_IMBALANCE((byte) 4),

    /**
     * Extraordinary market activity (CTA: A, UTP: T6).
     */
    EXTRAORDINARY_MARKET_ACTIVITY((byte) 5),

    /**
     * Limit Up-Limit Down pause (CTA: M, UTP: LUDP).
     */
    LULD_PAUSE((byte) 6),

    /**
     * Non-compliance with listing standards (UTP: H4).
     */
    NON_COMPLIANCE((byte) 7),

    /**
     * Required filings not current (UTP: H9).
     */
    FILINGS_NOT_CURRENT((byte) 8),

    /**
     * SEC trading suspension (UTP: H10).
     */
    SEC_SUSPENSION((byte) 9),

    /**
     * Regulatory concern from other markets (CTA: C, UTP: H11).
     */
    REGULATORY_CONCERN((byte) 10),

    /**
     * Sub-penny trading violation (CTA: Y).
     */
    SUB_PENNY_TRADING((byte) 11),

    /**
     * ETF-specific halt (CTA: F, UTP: T8).
     */
    ETF((byte) 12),

    /**
     * IPO not yet trading (UTP: IPO1).
     */
    IPO_NOT_TRADING((byte) 13),

    /**
     * Corporate action in progress (CTA: N, UTP: M1).
     */
    CORPORATE_ACTION((byte) 14),

    /**
     * Market-wide circuit breaker Level 1 (CTA: 1, UTP: MWC1).
     */
    CIRCUIT_BREAKER_L1((byte) 15),

    /**
     * Market-wide circuit breaker Level 2 (CTA: 2, UTP: MWC2).
     */
    CIRCUIT_BREAKER_L2((byte) 16),

    /**
     * Market-wide circuit breaker Level 3 (CTA: 3, UTP: MWC3).
     */
    CIRCUIT_BREAKER_L3((byte) 17),

    /**
     * Market-wide circuit breaker halt carried over from previous trading day (UTP: MWC0).
     */
    CIRCUIT_BREAKER_CARRYOVER((byte) 18),

    /**
     * Merger effective (CTA: E).
     */
    MERGER_EFFECTIVE((byte) 19),

    /**
     * New security offering (CTA: O).
     */
    NEW_SECURITY_OFFERING((byte) 20),

    /**
     * Intraday indicative value not available (CTA: F).
     */
    INDICATIVE_VALUE_NOT_AVAILABLE((byte) 21),

    /**
     * Quotation not available (UTP: M2).
     */
    QUOTATION_NOT_AVAILABLE((byte) 22),

    /**
     * Single stock trading pause (UTP: T5).
     */
    SINGLE_STOCK_TRADING_PAUSE((byte) 23),

    /**
     * Non-regulatory halt due to technical or operational reasons (CTA: X, UTP: O1).
     */
    OPERATIONAL((byte) 24),

    /**
     * Limit Up-Limit Down volatility pause - straddle condition (bid/offer crosses a band) (UTP: LUDS).
     */
    LULD_PAUSE_STRADDLE((byte) 25),

    /**
     * News and resumption times announced (UTP: T3).
     */
    NEWS_RESUMPTION_TIMES((byte) 26),

    /**
     * Single stock trading pause (UTP: T7).
     */
    SINGLE_STOCK_TRADING_PAUSE_QUOTING((byte) 27),

    /**
     * Qualifications issues reviewed/resolved; quotations/trading to resume (UTP: R4).
     */
    QUALIFICATIONS_ISSUES_RESOLVED((byte) 28),

    /**
     * Filing requirements satisfied/resolved; quotations/trading to resume (UTP: R9).
     */
    FILING_REQUIREMENTS_SATISFIED((byte) 29),

    /**
     * Issuer news not forthcoming; quotations/trading to resume (UTP: C3).
     */
    ISSUER_NEWS_NOT_FORTHCOMING((byte) 30),

    /**
     * Qualifications halt ended; maintenance requirements met; resume (UTP: C4).
     */
    QUALIFICATIONS_HALT_ENDED((byte) 31),

    /**
     * Qualifications halt concluded; filings met; quotes/trades to resume (UTP: C9).
     */
    QUALIFICATIONS_HALT_CONCLUDED((byte) 32),

    /**
     * Trade halt concluded by other regulatory authority; quotes/trades to resume (UTP: C11).
     */
    REGULATORY_AUTHORITY_HALT_CONCLUDED((byte) 33),

    /**
     * New issue available (UTP: R1).
     */
    NEW_ISSUE_AVAILABLE((byte) 34),

    /**
     * Issue available (UTP: R2).
     */
    ISSUE_AVAILABLE((byte) 35),

    /**
     * IPO security released for quotation (UTP: IPOQ).
     */
    IPO_QUOTATION_RELEASED((byte) 36),

    /**
     * IPO security - positioning window extension (UTP: IPOE).
     */
    IPO_POSITIONING_WINDOW_EXTENSION((byte) 37),

    /**
     * Market-wide circuit breaker quotation resumption (UTP: MWCQ).
     */
    CIRCUIT_BREAKER_QUOTATION_RESUMPTION((byte) 38),

    /**
     * Discretionary halt by the primary listing exchange (CTA: V).
     */
    LISTING_EXCHANGE_DISCRETIONARY((byte) 39);

    private static final TradingSessionStatusRegulatoryHaltReason[] BY_WIRE = new TradingSessionStatusRegulatoryHaltReason[256];

    static {
        for (TradingSessionStatusRegulatoryHaltReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    TradingSessionStatusRegulatoryHaltReason(byte wire) {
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
    public static TradingSessionStatusRegulatoryHaltReason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
