package omi.flyweights.siac.cts.output.cta.v2_11_hft.messages.application;

import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.FinancialStatusIndicator;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.InstrumentType;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.PrimaryListingMarketParticipantId;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.TradeReportingFacilityId;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Codec;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Message;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.TextView;

/**
 * Represents the TradeCorrectionMessage message from the Output protocol.
 *
 * <p>
 * Used to correct CTA eligible Equity, Local Issue or Bond information. To be descoped when Fractional Trade Volume publication is activated
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 146;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 11;

    /**
     * Where {@link #correctedSaleCondition()} starts, from the message's start.
     */
    public static final int CORRECTED_SALE_CONDITION_OFFSET = 12;

    /**
     * Where {@link #correctedTradePrice()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #correctedTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_TRADE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #correctedTradeVolume()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_VOLUME_OFFSET = 24;

    /**
     * Where {@link #correctedSellersSaleDays()} starts, from the message's start.
     */
    public static final int CORRECTED_SELLERS_SALE_DAYS_OFFSET = 28;

    /**
     * Where {@link #correctedStopStockIndicator()} starts, from the message's start.
     */
    public static final int CORRECTED_STOP_STOCK_INDICATOR_OFFSET = 29;

    /**
     * Where {@link #correctedTradeThroughExemptIndicator()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_THROUGH_EXEMPT_INDICATOR_OFFSET = 30;

    /**
     * Where {@link #correctedShortSaleRestrictionIndicator()} starts, from the message's start.
     */
    public static final int CORRECTED_SHORT_SALE_RESTRICTION_INDICATOR_OFFSET = 31;

    /**
     * Where {@link #tradeReportingFacilityId()} starts, from the message's start.
     */
    public static final int TRADE_REPORTING_FACILITY_ID_OFFSET = 32;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 33;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 37;

    /**
     * Where {@link #originalParticipantReferenceNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_PARTICIPANT_REFERENCE_NUMBER_OFFSET = 41;

    /**
     * Where {@link #originalSaleCondition()} starts, from the message's start.
     */
    public static final int ORIGINAL_SALE_CONDITION_OFFSET = 49;

    /**
     * Where {@link #originalTradePrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_PRICE_OFFSET = 53;

    /**
     * The decimal places of {@link #originalTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_TRADE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #originalTradeVolume()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_VOLUME_OFFSET = 61;

    /**
     * Where {@link #originalSellersSaleDays()} starts, from the message's start.
     */
    public static final int ORIGINAL_SELLERS_SALE_DAYS_OFFSET = 65;

    /**
     * Where {@link #originalStopStockIndicator()} starts, from the message's start.
     */
    public static final int ORIGINAL_STOP_STOCK_INDICATOR_OFFSET = 66;

    /**
     * Where {@link #originalTradeThroughExemptIndicator()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_THROUGH_EXEMPT_INDICATOR_OFFSET = 67;

    /**
     * Where {@link #originalShortSaleRestrictionIndicator()} starts, from the message's start.
     */
    public static final int ORIGINAL_SHORT_SALE_RESTRICTION_INDICATOR_OFFSET = 68;

    /**
     * Where {@link #primaryListingMarketParticipantId()} starts, from the message's start.
     */
    public static final int PRIMARY_LISTING_MARKET_PARTICIPANT_ID_OFFSET = 69;

    /**
     * Where {@link #financialStatusIndicator()} starts, from the message's start.
     */
    public static final int FINANCIAL_STATUS_INDICATOR_OFFSET = 70;

    /**
     * Where {@link #consolidatedPreviousClosePriceDate()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_PREVIOUS_CLOSE_PRICE_DATE_OFFSET = 71;

    /**
     * Where {@link #consolidatedLastParticipantId()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LAST_PARTICIPANT_ID_OFFSET = 75;

    /**
     * Where {@link #consolidatedLastPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LAST_PRICE_OFFSET = 76;

    /**
     * The decimal places of {@link #consolidatedLastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedHighPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_HIGH_PRICE_OFFSET = 84;

    /**
     * The decimal places of {@link #consolidatedHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedLowPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LOW_PRICE_OFFSET = 92;

    /**
     * The decimal places of {@link #consolidatedLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedTotalVolume()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_TOTAL_VOLUME_OFFSET = 100;

    /**
     * Where {@link #consolidatedTick()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_TICK_OFFSET = 104;

    /**
     * Where {@link #participantPreviousClosePriceDate()} starts, from the message's start.
     */
    public static final int PARTICIPANT_PREVIOUS_CLOSE_PRICE_DATE_OFFSET = 105;

    /**
     * Where {@link #participantLastPrice()} starts, from the message's start.
     */
    public static final int PARTICIPANT_LAST_PRICE_OFFSET = 109;

    /**
     * The decimal places of {@link #participantLastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #participantHighPrice()} starts, from the message's start.
     */
    public static final int PARTICIPANT_HIGH_PRICE_OFFSET = 117;

    /**
     * The decimal places of {@link #participantHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #participantLowPrice()} starts, from the message's start.
     */
    public static final int PARTICIPANT_LOW_PRICE_OFFSET = 125;

    /**
     * The decimal places of {@link #participantLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #participantOpenPrice()} starts, from the message's start.
     */
    public static final int PARTICIPANT_OPEN_PRICE_OFFSET = 133;

    /**
     * The decimal places of {@link #participantOpenPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_OPEN_PRICE_DECIMALS = 6;

    /**
     * Where {@link #participantTotalVolume()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TOTAL_VOLUME_OFFSET = 141;

    /**
     * Where {@link #participantTick()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TICK_OFFSET = 145;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView correctedSaleConditionView = new TextView(4, (byte) ' ', false, true);

    private final TextView originalSaleConditionView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCorrectionMessage() {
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
     * Identifies the Security Symbol. Left justified, space-filled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Identifies the instrument type relevant to the trade
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Identifies the instrument type relevant to the trade
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Corrected sale condition associated with a trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView correctedSaleCondition() {
        return correctedSaleConditionView.wrap(buffer, offset + CORRECTED_SALE_CONDITION_OFFSET);
    }

    /**
     * Corrected monetary value of an individual share of security. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_TRADE_PRICE_DECIMALS
     */
    public long correctedTradePrice() {
        return Codec.getLongBE(buffer, offset + CORRECTED_TRADE_PRICE_OFFSET);
    }

    /**
     * Corrected total number of shares which traded in a single transaction for an individual security
     *
     * @return the value
     */
    public long correctedTradeVolume() {
        return Codec.getIntBE(buffer, offset + CORRECTED_TRADE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Corrected number of days that may elapse before delivery of the security
     *
     * @return the value
     */
    public short correctedSellersSaleDays() {
        return (short) (buffer.getByte(offset + CORRECTED_SELLERS_SALE_DAYS_OFFSET) & 0xFF);
    }

    /**
     * Corrected stop stock indicator
     *
     * @return the character
     */
    public char correctedStopStockIndicator() {
        return (char) (buffer.getByte(offset + CORRECTED_STOP_STOCK_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Corrected trade through exempt indicator
     *
     * @return the character
     */
    public char correctedTradeThroughExemptIndicator() {
        return (char) (buffer.getByte(offset + CORRECTED_TRADE_THROUGH_EXEMPT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Corrected short sale restriction indicator
     *
     * @return the character
     */
    public char correctedShortSaleRestrictionIndicator() {
        return (char) (buffer.getByte(offset + CORRECTED_SHORT_SALE_RESTRICTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Participant with whom a Trade Reporting Facility (TRF) has been formed. Space-filled
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportingFacilityIdRaw()}
     */
    public TradeReportingFacilityId tradeReportingFacilityId() {
        return TradeReportingFacilityId.get(tradeReportingFacilityIdRaw());
    }

    /**
     * Identifies the Participant with whom a Trade Reporting Facility (TRF) has been formed. Space-filled
     *
     * @return the value as it was sent
     */
    public char tradeReportingFacilityIdRaw() {
        return (char) (buffer.getByte(offset + TRADE_REPORTING_FACILITY_ID_OFFSET) & 0xFF);
    }

    /**
     * Contains The Number Seconds From Epoch 111970000000 Utc
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Nanosecond Portion Of The Time Currently Rounded To The Nearest Microsecond
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contains the Participant Reference Number of transaction to be corrected, cancelled or errored
     *
     * @return the value
     */
    public long originalParticipantReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_PARTICIPANT_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * Original sale condition associated with a trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalSaleCondition() {
        return originalSaleConditionView.wrap(buffer, offset + ORIGINAL_SALE_CONDITION_OFFSET);
    }

    /**
     * Original monetary value of an individual share of security. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_TRADE_PRICE_DECIMALS
     */
    public long originalTradePrice() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_TRADE_PRICE_OFFSET);
    }

    /**
     * Original total number of shares which traded in a single transaction for an individual security
     *
     * @return the value
     */
    public long originalTradeVolume() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_TRADE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Original number of days that may elapse before delivery of the security
     *
     * @return the value
     */
    public short originalSellersSaleDays() {
        return (short) (buffer.getByte(offset + ORIGINAL_SELLERS_SALE_DAYS_OFFSET) & 0xFF);
    }

    /**
     * Original stop stock indicator
     *
     * @return the character
     */
    public char originalStopStockIndicator() {
        return (char) (buffer.getByte(offset + ORIGINAL_STOP_STOCK_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Original trade through exempt indicator
     *
     * @return the character
     */
    public char originalTradeThroughExemptIndicator() {
        return (char) (buffer.getByte(offset + ORIGINAL_TRADE_THROUGH_EXEMPT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Original short sale restriction indicator
     *
     * @return the character
     */
    public char originalShortSaleRestrictionIndicator() {
        return (char) (buffer.getByte(offset + ORIGINAL_SHORT_SALE_RESTRICTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Primary Listing Market of the security symbol
     *
     * @return the value, or null when the protocol declares none for {@link #primaryListingMarketParticipantIdRaw()}
     */
    public PrimaryListingMarketParticipantId primaryListingMarketParticipantId() {
        return PrimaryListingMarketParticipantId.get(primaryListingMarketParticipantIdRaw());
    }

    /**
     * Identifies the Primary Listing Market of the security symbol
     *
     * @return the value as it was sent
     */
    public char primaryListingMarketParticipantIdRaw() {
        return (char) (buffer.getByte(offset + PRIMARY_LISTING_MARKET_PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Identifies the financial status of the security
     *
     * @return the value, or null when the protocol declares none for {@link #financialStatusIndicatorRaw()}
     */
    public FinancialStatusIndicator financialStatusIndicator() {
        return FinancialStatusIndicator.get(financialStatusIndicatorRaw());
    }

    /**
     * Identifies the financial status of the security
     *
     * @return the value as it was sent
     */
    public char financialStatusIndicatorRaw() {
        return (char) (buffer.getByte(offset + FINANCIAL_STATUS_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Consolidated date the security last traded. Represented in seconds since Epoch
     *
     * @return the value
     */
    public long consolidatedPreviousClosePriceDate() {
        return Codec.getIntBE(buffer, offset + CONSOLIDATED_PREVIOUS_CLOSE_PRICE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Consolidated last participant ID
     *
     * @return the character
     */
    public char consolidatedLastParticipantId() {
        return (char) (buffer.getByte(offset + CONSOLIDATED_LAST_PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Consolidated last price. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_LAST_PRICE_DECIMALS
     */
    public long consolidatedLastPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_LAST_PRICE_OFFSET);
    }

    /**
     * Consolidated highest price paid during the trading day. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_HIGH_PRICE_DECIMALS
     */
    public long consolidatedHighPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_HIGH_PRICE_OFFSET);
    }

    /**
     * Consolidated lowest price paid during the trading day. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_LOW_PRICE_DECIMALS
     */
    public long consolidatedLowPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_LOW_PRICE_OFFSET);
    }

    /**
     * Contains the Consolidated Total Volume of shares traded for a security at the time of the trade correction or cancel/error
     *
     * @return the value
     */
    public long consolidatedTotalVolume() {
        return Codec.getIntBE(buffer, offset + CONSOLIDATED_TOTAL_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Consolidated tick direction
     *
     * @return the character
     */
    public char consolidatedTick() {
        return (char) (buffer.getByte(offset + CONSOLIDATED_TICK_OFFSET) & 0xFF);
    }

    /**
     * Participant date the security last traded. Represented in seconds since Epoch
     *
     * @return the value
     */
    public long participantPreviousClosePriceDate() {
        return Codec.getIntBE(buffer, offset + PARTICIPANT_PREVIOUS_CLOSE_PRICE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Participant last price. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of PARTICIPANT_LAST_PRICE_DECIMALS
     */
    public long participantLastPrice() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_LAST_PRICE_OFFSET);
    }

    /**
     * Participant highest price paid during the trading day. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of PARTICIPANT_HIGH_PRICE_DECIMALS
     */
    public long participantHighPrice() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_HIGH_PRICE_OFFSET);
    }

    /**
     * Participant lowest price paid during the trading day. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of PARTICIPANT_LOW_PRICE_DECIMALS
     */
    public long participantLowPrice() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_LOW_PRICE_OFFSET);
    }

    /**
     * Participant first qualifying price paid during the trading day. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of PARTICIPANT_OPEN_PRICE_DECIMALS
     */
    public long participantOpenPrice() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_OPEN_PRICE_OFFSET);
    }

    /**
     * Contains the Participant Total Volume of shares traded for a security at the time of the trade correction or cancel/error
     *
     * @return the value
     */
    public long participantTotalVolume() {
        return Codec.getIntBE(buffer, offset + PARTICIPANT_TOTAL_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Participant tick direction
     *
     * @return the character
     */
    public char participantTick() {
        return (char) (buffer.getByte(offset + PARTICIPANT_TICK_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securitySymbol=").append(securitySymbol());
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        builder.append(", correctedSaleCondition=").append(correctedSaleCondition());
        builder.append(", correctedTradePrice=").append(Long.toUnsignedString(correctedTradePrice()));
        builder.append(", correctedTradeVolume=").append(correctedTradeVolume());
        builder.append(", correctedSellersSaleDays=").append(correctedSellersSaleDays());
        builder.append(", correctedStopStockIndicator=").append(correctedStopStockIndicator());
        builder.append(", correctedTradeThroughExemptIndicator=").append(correctedTradeThroughExemptIndicator());
        builder.append(", correctedShortSaleRestrictionIndicator=").append(correctedShortSaleRestrictionIndicator());
        TradeReportingFacilityId tradeReportingFacilityId = tradeReportingFacilityId();
        if (tradeReportingFacilityId == null) {
            builder.append(", tradeReportingFacilityId=").append(tradeReportingFacilityIdRaw());
        }
        else {
            builder.append(", tradeReportingFacilityId=").append(tradeReportingFacilityId.name());
        }
        builder.append(", seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", originalParticipantReferenceNumber=").append(originalParticipantReferenceNumber());
        builder.append(", originalSaleCondition=").append(originalSaleCondition());
        builder.append(", originalTradePrice=").append(Long.toUnsignedString(originalTradePrice()));
        builder.append(", originalTradeVolume=").append(originalTradeVolume());
        builder.append(", originalSellersSaleDays=").append(originalSellersSaleDays());
        builder.append(", originalStopStockIndicator=").append(originalStopStockIndicator());
        builder.append(", originalTradeThroughExemptIndicator=").append(originalTradeThroughExemptIndicator());
        builder.append(", originalShortSaleRestrictionIndicator=").append(originalShortSaleRestrictionIndicator());
        PrimaryListingMarketParticipantId primaryListingMarketParticipantId = primaryListingMarketParticipantId();
        if (primaryListingMarketParticipantId == null) {
            builder.append(", primaryListingMarketParticipantId=").append(primaryListingMarketParticipantIdRaw());
        }
        else {
            builder.append(", primaryListingMarketParticipantId=").append(primaryListingMarketParticipantId.name());
        }
        FinancialStatusIndicator financialStatusIndicator = financialStatusIndicator();
        if (financialStatusIndicator == null) {
            builder.append(", financialStatusIndicator=").append(financialStatusIndicatorRaw());
        }
        else {
            builder.append(", financialStatusIndicator=").append(financialStatusIndicator.name());
        }
        builder.append(", consolidatedPreviousClosePriceDate=").append(consolidatedPreviousClosePriceDate());
        builder.append(", consolidatedLastParticipantId=").append(consolidatedLastParticipantId());
        builder.append(", consolidatedLastPrice=").append(Long.toUnsignedString(consolidatedLastPrice()));
        builder.append(", consolidatedHighPrice=").append(Long.toUnsignedString(consolidatedHighPrice()));
        builder.append(", consolidatedLowPrice=").append(Long.toUnsignedString(consolidatedLowPrice()));
        builder.append(", consolidatedTotalVolume=").append(consolidatedTotalVolume());
        builder.append(", consolidatedTick=").append(consolidatedTick());
        builder.append(", participantPreviousClosePriceDate=").append(participantPreviousClosePriceDate());
        builder.append(", participantLastPrice=").append(Long.toUnsignedString(participantLastPrice()));
        builder.append(", participantHighPrice=").append(Long.toUnsignedString(participantHighPrice()));
        builder.append(", participantLowPrice=").append(Long.toUnsignedString(participantLowPrice()));
        builder.append(", participantOpenPrice=").append(Long.toUnsignedString(participantOpenPrice()));
        builder.append(", participantTotalVolume=").append(participantTotalVolume());
        builder.append(", participantTick=").append(participantTick());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
