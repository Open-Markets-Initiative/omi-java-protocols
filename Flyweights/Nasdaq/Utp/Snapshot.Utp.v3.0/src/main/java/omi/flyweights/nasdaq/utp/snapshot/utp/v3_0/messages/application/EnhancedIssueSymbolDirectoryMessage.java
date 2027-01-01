package omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.messages.application;

import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums.Authenticity;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums.FinancialStatusIndicator;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums.IssueType;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums.MarketCenterOriginator;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums.MarketTier;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums.MpiTick;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums.RegShoAction;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums.ShortSaleThresholdIndicator;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums.TradingState;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.types.Codec;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.types.Flyweight;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.types.Message;
import omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.types.TextView;

/**
 * Represents the EnhancedIssueSymbolDirectoryMessage message from the Snapshot protocol.
 *
 * <p>
 * Enhanced Issue Symbol Directory Message — introduced in v3.0 alongside the existing Issue Symbol Directory Message (Type B) to support the SEC MPI Tick Rule (Nov 2026) and Extended Operational Hours (Dec 6, 2026). Adds ETP/IPO/MPI/Trading-State/Halt-Reason/Reg-SHO fields and two RESERVED prior-close prices.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EnhancedIssueSymbolDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Enhanced Issue Symbol Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 114;

    /**
     * Where {@link #marketCenterOriginator()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_OFFSET = 0;

    /**
     * Where {@link #subMarketCenterId()} starts, from the message's start.
     */
    public static final int SUB_MARKET_CENTER_ID_OFFSET = 1;

    /**
     * Where {@link #sipTimestamp()} starts, from the message's start.
     */
    public static final int SIP_TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 10;

    /**
     * Where {@link #participantToken()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TOKEN_OFFSET = 18;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 26;

    /**
     * Where {@link #oldSymbol()} starts, from the message's start.
     */
    public static final int OLD_SYMBOL_OFFSET = 37;

    /**
     * Where {@link #issueName()} starts, from the message's start.
     */
    public static final int ISSUE_NAME_OFFSET = 48;

    /**
     * Where {@link #issueType()} starts, from the message's start.
     */
    public static final int ISSUE_TYPE_OFFSET = 78;

    /**
     * Where {@link #issueSubtype()} starts, from the message's start.
     */
    public static final int ISSUE_SUBTYPE_OFFSET = 79;

    /**
     * Where {@link #marketTier()} starts, from the message's start.
     */
    public static final int MARKET_TIER_OFFSET = 81;

    /**
     * Where {@link #authenticity()} starts, from the message's start.
     */
    public static final int AUTHENTICITY_OFFSET = 82;

    /**
     * Where {@link #shortSaleThresholdIndicator()} starts, from the message's start.
     */
    public static final int SHORT_SALE_THRESHOLD_INDICATOR_OFFSET = 83;

    /**
     * Where {@link #roundLotSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_SIZE_OFFSET = 84;

    /**
     * Where {@link #financialStatusIndicator()} starts, from the message's start.
     */
    public static final int FINANCIAL_STATUS_INDICATOR_OFFSET = 86;

    /**
     * Where {@link #etpIndicator()} starts, from the message's start.
     */
    public static final int ETP_INDICATOR_OFFSET = 87;

    /**
     * Where {@link #newIssueIndicator()} starts, from the message's start.
     */
    public static final int NEW_ISSUE_INDICATOR_OFFSET = 88;

    /**
     * Where {@link #mpiTick()} starts, from the message's start.
     */
    public static final int MPI_TICK_OFFSET = 89;

    /**
     * Where {@link #tradingState()} starts, from the message's start.
     */
    public static final int TRADING_STATE_OFFSET = 90;

    /**
     * Where {@link #haltReason()} starts, from the message's start.
     */
    public static final int HALT_REASON_OFFSET = 91;

    /**
     * Where {@link #regShoAction()} starts, from the message's start.
     */
    public static final int REG_SHO_ACTION_OFFSET = 97;

    /**
     * Where {@link #consolidatedPriorDayClosePrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_PRIOR_DAY_CLOSE_PRICE_OFFSET = 98;

    /**
     * The decimal places of {@link #consolidatedPriorDayClosePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_PRIOR_DAY_CLOSE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #listingMarketOfficialPriorDayClosePrice()} starts, from the message's start.
     */
    public static final int LISTING_MARKET_OFFICIAL_PRIOR_DAY_CLOSE_PRICE_OFFSET = 106;

    /**
     * The decimal places of {@link #listingMarketOfficialPriorDayClosePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LISTING_MARKET_OFFICIAL_PRIOR_DAY_CLOSE_PRICE_DECIMALS = 6;

    private final TextView symbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView oldSymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView issueNameView = new TextView(30, (byte) ' ', false, true);

    private final TextView issueSubtypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView haltReasonView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EnhancedIssueSymbolDirectoryMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Market Center Originator ID
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterOriginatorRaw()}
     */
    public MarketCenterOriginator marketCenterOriginator() {
        return MarketCenterOriginator.get(marketCenterOriginatorRaw());
    }

    /**
     * Market Center Originator ID
     *
     * @return the value as it was sent
     */
    public char marketCenterOriginatorRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_ORIGINATOR_OFFSET) & 0xFF);
    }

    /**
     * Sub-Market Center ID
     *
     * @return the value, or null when the protocol declares none for {@link #subMarketCenterIdRaw()}
     */
    public SubMarketCenterId subMarketCenterId() {
        return SubMarketCenterId.get(subMarketCenterIdRaw());
    }

    /**
     * Sub-Market Center ID
     *
     * @return the value as it was sent
     */
    public char subMarketCenterIdRaw() {
        return (char) (buffer.getByte(offset + SUB_MARKET_CENTER_ID_OFFSET) & 0xFF);
    }

    /**
     * SIP Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sipTimestamp() {
        return Codec.getLongBE(buffer, offset + SIP_TIMESTAMP_OFFSET);
    }

    /**
     * Participant Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Participant Token
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long participantToken() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_TOKEN_OFFSET);
    }

    /**
     * Security Identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Old Security Identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView oldSymbol() {
        return oldSymbolView.wrap(buffer, offset + OLD_SYMBOL_OFFSET);
    }

    /**
     * Issue Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueName() {
        return issueNameView.wrap(buffer, offset + ISSUE_NAME_OFFSET);
    }

    /**
     * Issue Type
     *
     * @return the value, or null when the protocol declares none for {@link #issueTypeRaw()}
     */
    public IssueType issueType() {
        return IssueType.get(issueTypeRaw());
    }

    /**
     * Issue Type
     *
     * @return the value as it was sent
     */
    public char issueTypeRaw() {
        return (char) (buffer.getByte(offset + ISSUE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Issue Subtype
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueSubtype() {
        return issueSubtypeView.wrap(buffer, offset + ISSUE_SUBTYPE_OFFSET);
    }

    /**
     * Issue Subtype
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueSubtypeRaw() {
        return (Codec.getShortBE(buffer, offset + ISSUE_SUBTYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Market Tier
     *
     * @return the value, or null when the protocol declares none for {@link #marketTierRaw()}
     */
    public MarketTier marketTier() {
        return MarketTier.get(marketTierRaw());
    }

    /**
     * Market Tier
     *
     * @return the value as it was sent
     */
    public char marketTierRaw() {
        return (char) (buffer.getByte(offset + MARKET_TIER_OFFSET) & 0xFF);
    }

    /**
     * Authenticity
     *
     * @return the value, or null when the protocol declares none for {@link #authenticityRaw()}
     */
    public Authenticity authenticity() {
        return Authenticity.get(authenticityRaw());
    }

    /**
     * Authenticity
     *
     * @return the value as it was sent
     */
    public char authenticityRaw() {
        return (char) (buffer.getByte(offset + AUTHENTICITY_OFFSET) & 0xFF);
    }

    /**
     * Short Sale Threshold Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #shortSaleThresholdIndicatorRaw()}
     */
    public ShortSaleThresholdIndicator shortSaleThresholdIndicator() {
        return ShortSaleThresholdIndicator.get(shortSaleThresholdIndicatorRaw());
    }

    /**
     * Short Sale Threshold Indicator
     *
     * @return the value as it was sent
     */
    public char shortSaleThresholdIndicatorRaw() {
        return (char) (buffer.getByte(offset + SHORT_SALE_THRESHOLD_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Round Lot Size (00001 to 99999)
     *
     * @return the value
     */
    public int roundLotSize() {
        return Codec.getShortBE(buffer, offset + ROUND_LOT_SIZE_OFFSET) & 0xFFFF;
    }

    /**
     * Financial Status Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #financialStatusIndicatorRaw()}
     */
    public FinancialStatusIndicator financialStatusIndicator() {
        return FinancialStatusIndicator.get(financialStatusIndicatorRaw());
    }

    /**
     * Financial Status Indicator
     *
     * @return the value as it was sent
     */
    public char financialStatusIndicatorRaw() {
        return (char) (buffer.getByte(offset + FINANCIAL_STATUS_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Exchange Traded Product (ETP) Indicator
     *
     * @return the character
     */
    public char etpIndicator() {
        return (char) (buffer.getByte(offset + ETP_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * New Issue Indicator (IPO status)
     *
     * @return the character
     */
    public char newIssueIndicator() {
        return (char) (buffer.getByte(offset + NEW_ISSUE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * MPI Tick Rule. All symbols carry Penny MPI until Half-Penny MPI is introduced Nov 2026 per SEC mandate.
     *
     * @return the value, or null when the protocol declares none for {@link #mpiTickRaw()}
     */
    public MpiTick mpiTick() {
        return MpiTick.get(mpiTickRaw());
    }

    /**
     * MPI Tick Rule. All symbols carry Penny MPI until Half-Penny MPI is introduced Nov 2026 per SEC mandate.
     *
     * @return the value as it was sent
     */
    public char mpiTickRaw() {
        return (char) (buffer.getByte(offset + MPI_TICK_OFFSET) & 0xFF);
    }

    /**
     * Trading State (halted / trading) at the time of dissemination
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStateRaw()}
     */
    public TradingState tradingState() {
        return TradingState.get(tradingStateRaw());
    }

    /**
     * Trading State (halted / trading) at the time of dissemination
     *
     * @return the value as it was sent
     */
    public char tradingStateRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATE_OFFSET) & 0xFF);
    }

    /**
     * Reason for Halt, when Trading State indicates halted
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView haltReason() {
        return haltReasonView.wrap(buffer, offset + HALT_REASON_OFFSET);
    }

    /**
     * Reason for Halt, when Trading State indicates halted
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long haltReasonRaw() {
        return Codec.getUnsigned6BE(buffer, offset + HALT_REASON_OFFSET);
    }

    /**
     * Reg SHO Action (SEC Rule 201)
     *
     * @return the value, or null when the protocol declares none for {@link #regShoActionRaw()}
     */
    public RegShoAction regShoAction() {
        return RegShoAction.get(regShoActionRaw());
    }

    /**
     * Reg SHO Action (SEC Rule 201)
     *
     * @return the value as it was sent
     */
    public char regShoActionRaw() {
        return (char) (buffer.getByte(offset + REG_SHO_ACTION_OFFSET) & 0xFF);
    }

    /**
     * RESERVED. Consolidated prior day's close, adjusted if needed. Populated beginning December 6, 2026 when supported by the Listing Market.
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_PRIOR_DAY_CLOSE_PRICE_DECIMALS
     */
    public long consolidatedPriorDayClosePrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_PRIOR_DAY_CLOSE_PRICE_OFFSET);
    }

    /**
     * RESERVED. Listing Market's official prior day's close, adjusted if needed. Populated beginning December 6, 2026 when supported by the Listing Market.
     *
     * @return the raw integer, the value times ten to the power of LISTING_MARKET_OFFICIAL_PRIOR_DAY_CLOSE_PRICE_DECIMALS
     */
    public long listingMarketOfficialPriorDayClosePrice() {
        return Codec.getLongBE(buffer, offset + LISTING_MARKET_OFFICIAL_PRIOR_DAY_CLOSE_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MarketCenterOriginator marketCenterOriginator = marketCenterOriginator();
        if (marketCenterOriginator == null) {
            builder.append("marketCenterOriginator=").append(marketCenterOriginatorRaw());
        }
        else {
            builder.append("marketCenterOriginator=").append(marketCenterOriginator.name());
        }
        SubMarketCenterId subMarketCenterId = subMarketCenterId();
        if (subMarketCenterId == null) {
            builder.append(", subMarketCenterId=").append(subMarketCenterIdRaw());
        }
        else {
            builder.append(", subMarketCenterId=").append(subMarketCenterId.name());
        }
        builder.append(", sipTimestamp=").append(sipTimestamp());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", participantToken=").append(Long.toUnsignedString(participantToken()));
        builder.append(", symbol=").append(symbol());
        builder.append(", oldSymbol=").append(oldSymbol());
        builder.append(", issueName=").append(issueName());
        IssueType issueType = issueType();
        if (issueType == null) {
            builder.append(", issueType=").append(issueTypeRaw());
        }
        else {
            builder.append(", issueType=").append(issueType.name());
        }
        builder.append(", issueSubtype=").append(issueSubtype());
        MarketTier marketTier = marketTier();
        if (marketTier == null) {
            builder.append(", marketTier=").append(marketTierRaw());
        }
        else {
            builder.append(", marketTier=").append(marketTier.name());
        }
        Authenticity authenticity = authenticity();
        if (authenticity == null) {
            builder.append(", authenticity=").append(authenticityRaw());
        }
        else {
            builder.append(", authenticity=").append(authenticity.name());
        }
        ShortSaleThresholdIndicator shortSaleThresholdIndicator = shortSaleThresholdIndicator();
        if (shortSaleThresholdIndicator == null) {
            builder.append(", shortSaleThresholdIndicator=").append(shortSaleThresholdIndicatorRaw());
        }
        else {
            builder.append(", shortSaleThresholdIndicator=").append(shortSaleThresholdIndicator.name());
        }
        builder.append(", roundLotSize=").append(roundLotSize());
        FinancialStatusIndicator financialStatusIndicator = financialStatusIndicator();
        if (financialStatusIndicator == null) {
            builder.append(", financialStatusIndicator=").append(financialStatusIndicatorRaw());
        }
        else {
            builder.append(", financialStatusIndicator=").append(financialStatusIndicator.name());
        }
        builder.append(", etpIndicator=").append(etpIndicator());
        builder.append(", newIssueIndicator=").append(newIssueIndicator());
        MpiTick mpiTick = mpiTick();
        if (mpiTick == null) {
            builder.append(", mpiTick=").append(mpiTickRaw());
        }
        else {
            builder.append(", mpiTick=").append(mpiTick.name());
        }
        TradingState tradingState = tradingState();
        if (tradingState == null) {
            builder.append(", tradingState=").append(tradingStateRaw());
        }
        else {
            builder.append(", tradingState=").append(tradingState.name());
        }
        builder.append(", haltReason=").append(haltReason());
        RegShoAction regShoAction = regShoAction();
        if (regShoAction == null) {
            builder.append(", regShoAction=").append(regShoActionRaw());
        }
        else {
            builder.append(", regShoAction=").append(regShoAction.name());
        }
        builder.append(", consolidatedPriorDayClosePrice=").append(Long.toUnsignedString(consolidatedPriorDayClosePrice()));
        builder.append(", listingMarketOfficialPriorDayClosePrice=").append(Long.toUnsignedString(listingMarketOfficialPriorDayClosePrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
