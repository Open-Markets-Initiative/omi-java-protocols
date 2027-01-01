package omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.messages.application;

import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.enums.Authenticity;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.enums.ExchangeTradedProductFlag;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.enums.FinancialStatusIndicator;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.enums.IssueType;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.enums.MarketCenterOriginator;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.enums.MarketTier;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.enums.MinimumPriceIncrement;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.enums.NewIssueIndicator;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.enums.RegShoAction;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.enums.ShortSaleThresholdIndicator;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.enums.TradingActionStateIndicator;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.types.Codec;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.types.Flyweight;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.types.Message;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_c.types.TextView;

/**
 * Represents the EnhancedSymbolDirectoryMessage message from the Output protocol.
 *
 * <p>
 * Enhanced Symbol Directory Message, sent alongside the Current Symbol Directory Message, adding ETP, new issue, MPI tick, trading state, halt reason and Reg SHO fields
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EnhancedSymbolDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Enhanced Symbol Directory Message";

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
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 26;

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
     * Where {@link #exchangeTradedProductFlag()} starts, from the message's start.
     */
    public static final int EXCHANGE_TRADED_PRODUCT_FLAG_OFFSET = 87;

    /**
     * Where {@link #newIssueIndicator()} starts, from the message's start.
     */
    public static final int NEW_ISSUE_INDICATOR_OFFSET = 88;

    /**
     * Where {@link #minimumPriceIncrement()} starts, from the message's start.
     */
    public static final int MINIMUM_PRICE_INCREMENT_OFFSET = 89;

    /**
     * Where {@link #tradingActionStateIndicator()} starts, from the message's start.
     */
    public static final int TRADING_ACTION_STATE_INDICATOR_OFFSET = 90;

    /**
     * Where {@link #reasonForHalt()} starts, from the message's start.
     */
    public static final int REASON_FOR_HALT_OFFSET = 91;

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

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    private final TextView oldSymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView issueNameView = new TextView(30, (byte) ' ', false, true);

    private final TextView issueSubtypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView reasonForHaltView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EnhancedSymbolDirectoryMessage() {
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
     * UTP participant or system that originated the message
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterOriginatorRaw()}
     */
    public MarketCenterOriginator marketCenterOriginator() {
        return MarketCenterOriginator.get(marketCenterOriginatorRaw());
    }

    /**
     * UTP participant or system that originated the message
     *
     * @return the value as it was sent
     */
    public char marketCenterOriginatorRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_ORIGINATOR_OFFSET) & 0xFF);
    }

    /**
     * Used for reporting trades originated by FINRA ADF or a FINRA TRF
     *
     * @return the value, or null when the protocol declares none for {@link #subMarketCenterIdRaw()}
     */
    public SubMarketCenterId subMarketCenterId() {
        return SubMarketCenterId.get(subMarketCenterIdRaw());
    }

    /**
     * Used for reporting trades originated by FINRA ADF or a FINRA TRF
     *
     * @return the value as it was sent
     */
    public char subMarketCenterIdRaw() {
        return (char) (buffer.getByte(offset + SUB_MARKET_CENTER_ID_OFFSET) & 0xFF);
    }

    /**
     * Time the outbound message is produced by the SIP, nanoseconds since Epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sipTimestamp() {
        return Codec.getLongBE(buffer, offset + SIP_TIMESTAMP_OFFSET);
    }

    /**
     * Participant-provided timestamp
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
     * Security symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Old Symbol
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
     * @return the value, or null when the protocol declares none for {@link #exchangeTradedProductFlagRaw()}
     */
    public ExchangeTradedProductFlag exchangeTradedProductFlag() {
        return ExchangeTradedProductFlag.get(exchangeTradedProductFlagRaw());
    }

    /**
     * Exchange Traded Product (ETP) Indicator
     *
     * @return the value as it was sent
     */
    public char exchangeTradedProductFlagRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_TRADED_PRODUCT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * New Issue Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #newIssueIndicatorRaw()}
     */
    public NewIssueIndicator newIssueIndicator() {
        return NewIssueIndicator.get(newIssueIndicatorRaw());
    }

    /**
     * New Issue Indicator
     *
     * @return the value as it was sent
     */
    public char newIssueIndicatorRaw() {
        return (char) (buffer.getByte(offset + NEW_ISSUE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * MPI Tick Rule
     *
     * @return the value, or null when the protocol declares none for {@link #minimumPriceIncrementRaw()}
     */
    public MinimumPriceIncrement minimumPriceIncrement() {
        return MinimumPriceIncrement.get(minimumPriceIncrementRaw());
    }

    /**
     * MPI Tick Rule
     *
     * @return the value as it was sent
     */
    public char minimumPriceIncrementRaw() {
        return (char) (buffer.getByte(offset + MINIMUM_PRICE_INCREMENT_OFFSET) & 0xFF);
    }

    /**
     * Trading Action Code
     *
     * @return the value, or null when the protocol declares none for {@link #tradingActionStateIndicatorRaw()}
     */
    public TradingActionStateIndicator tradingActionStateIndicator() {
        return TradingActionStateIndicator.get(tradingActionStateIndicatorRaw());
    }

    /**
     * Trading Action Code
     *
     * @return the value as it was sent
     */
    public char tradingActionStateIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRADING_ACTION_STATE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Reason for Halt
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reasonForHalt() {
        return reasonForHaltView.wrap(buffer, offset + REASON_FOR_HALT_OFFSET);
    }

    /**
     * Reason for Halt
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reasonForHaltRaw() {
        return Codec.getUnsigned6BE(buffer, offset + REASON_FOR_HALT_OFFSET);
    }

    /**
     * Reg SHO Action Rule 201
     *
     * @return the value, or null when the protocol declares none for {@link #regShoActionRaw()}
     */
    public RegShoAction regShoAction() {
        return RegShoAction.get(regShoActionRaw());
    }

    /**
     * Reg SHO Action Rule 201
     *
     * @return the value as it was sent
     */
    public char regShoActionRaw() {
        return (char) (buffer.getByte(offset + REG_SHO_ACTION_OFFSET) & 0xFF);
    }

    /**
     * RESERVED Consolidated Prior Day Close Price
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_PRIOR_DAY_CLOSE_PRICE_DECIMALS
     */
    public long consolidatedPriorDayClosePrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_PRIOR_DAY_CLOSE_PRICE_OFFSET);
    }

    /**
     * RESERVED Listing Market Official Prior Day Close Price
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
        builder.append(", symbolLong=").append(symbolLong());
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
        ExchangeTradedProductFlag exchangeTradedProductFlag = exchangeTradedProductFlag();
        if (exchangeTradedProductFlag == null) {
            builder.append(", exchangeTradedProductFlag=").append(exchangeTradedProductFlagRaw());
        }
        else {
            builder.append(", exchangeTradedProductFlag=").append(exchangeTradedProductFlag.name());
        }
        NewIssueIndicator newIssueIndicator = newIssueIndicator();
        if (newIssueIndicator == null) {
            builder.append(", newIssueIndicator=").append(newIssueIndicatorRaw());
        }
        else {
            builder.append(", newIssueIndicator=").append(newIssueIndicator.name());
        }
        MinimumPriceIncrement minimumPriceIncrement = minimumPriceIncrement();
        if (minimumPriceIncrement == null) {
            builder.append(", minimumPriceIncrement=").append(minimumPriceIncrementRaw());
        }
        else {
            builder.append(", minimumPriceIncrement=").append(minimumPriceIncrement.name());
        }
        TradingActionStateIndicator tradingActionStateIndicator = tradingActionStateIndicator();
        if (tradingActionStateIndicator == null) {
            builder.append(", tradingActionStateIndicator=").append(tradingActionStateIndicatorRaw());
        }
        else {
            builder.append(", tradingActionStateIndicator=").append(tradingActionStateIndicator.name());
        }
        builder.append(", reasonForHalt=").append(reasonForHalt());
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
