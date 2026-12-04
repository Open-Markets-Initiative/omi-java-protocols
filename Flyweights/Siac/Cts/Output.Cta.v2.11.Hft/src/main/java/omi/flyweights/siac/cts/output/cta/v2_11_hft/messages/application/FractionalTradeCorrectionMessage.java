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
 * Represents the FractionalTradeCorrectionMessage message from the Output protocol.
 *
 * <p>
 * Used to correct CTA eligible Equity, Local Issue or Bond information. Volume is represented as a fractional value
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalTradeCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Trade Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 162;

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
     * Where {@link #correctedFractionalTradeVolume()} starts, from the message's start.
     */
    public static final int CORRECTED_FRACTIONAL_TRADE_VOLUME_OFFSET = 24;

    /**
     * The decimal places of {@link #correctedFractionalTradeVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_FRACTIONAL_TRADE_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #correctedSellersSaleDays()} starts, from the message's start.
     */
    public static final int CORRECTED_SELLERS_SALE_DAYS_OFFSET = 32;

    /**
     * Where {@link #correctedStopStockIndicator()} starts, from the message's start.
     */
    public static final int CORRECTED_STOP_STOCK_INDICATOR_OFFSET = 33;

    /**
     * Where {@link #correctedTradeThroughExemptIndicator()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_THROUGH_EXEMPT_INDICATOR_OFFSET = 34;

    /**
     * Where {@link #correctedShortSaleRestrictionIndicator()} starts, from the message's start.
     */
    public static final int CORRECTED_SHORT_SALE_RESTRICTION_INDICATOR_OFFSET = 35;

    /**
     * Where {@link #tradeReportingFacilityId()} starts, from the message's start.
     */
    public static final int TRADE_REPORTING_FACILITY_ID_OFFSET = 36;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 37;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 41;

    /**
     * Where {@link #originalParticipantReferenceNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_PARTICIPANT_REFERENCE_NUMBER_OFFSET = 45;

    /**
     * Where {@link #originalSaleCondition()} starts, from the message's start.
     */
    public static final int ORIGINAL_SALE_CONDITION_OFFSET = 53;

    /**
     * Where {@link #originalTradePrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_PRICE_OFFSET = 57;

    /**
     * The decimal places of {@link #originalTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_TRADE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #originalFractionalTradeVolume()} starts, from the message's start.
     */
    public static final int ORIGINAL_FRACTIONAL_TRADE_VOLUME_OFFSET = 65;

    /**
     * The decimal places of {@link #originalFractionalTradeVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_FRACTIONAL_TRADE_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #originalSellersSaleDays()} starts, from the message's start.
     */
    public static final int ORIGINAL_SELLERS_SALE_DAYS_OFFSET = 73;

    /**
     * Where {@link #originalStopStockIndicator()} starts, from the message's start.
     */
    public static final int ORIGINAL_STOP_STOCK_INDICATOR_OFFSET = 74;

    /**
     * Where {@link #originalTradeThroughExemptIndicator()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_THROUGH_EXEMPT_INDICATOR_OFFSET = 75;

    /**
     * Where {@link #originalShortSaleRestrictionIndicator()} starts, from the message's start.
     */
    public static final int ORIGINAL_SHORT_SALE_RESTRICTION_INDICATOR_OFFSET = 76;

    /**
     * Where {@link #primaryListingMarketParticipantId()} starts, from the message's start.
     */
    public static final int PRIMARY_LISTING_MARKET_PARTICIPANT_ID_OFFSET = 77;

    /**
     * Where {@link #financialStatusIndicator()} starts, from the message's start.
     */
    public static final int FINANCIAL_STATUS_INDICATOR_OFFSET = 78;

    /**
     * Where {@link #consolidatedPreviousClosePriceDate()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_PREVIOUS_CLOSE_PRICE_DATE_OFFSET = 79;

    /**
     * Where {@link #consolidatedLastParticipantId()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LAST_PARTICIPANT_ID_OFFSET = 83;

    /**
     * Where {@link #consolidatedLastPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LAST_PRICE_OFFSET = 84;

    /**
     * The decimal places of {@link #consolidatedLastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedHighPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_HIGH_PRICE_OFFSET = 92;

    /**
     * The decimal places of {@link #consolidatedHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedLowPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LOW_PRICE_OFFSET = 100;

    /**
     * The decimal places of {@link #consolidatedLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedFractionalTotalVolume()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_FRACTIONAL_TOTAL_VOLUME_OFFSET = 108;

    /**
     * The decimal places of {@link #consolidatedFractionalTotalVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_FRACTIONAL_TOTAL_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #consolidatedTick()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_TICK_OFFSET = 116;

    /**
     * Where {@link #participantPreviousClosePriceDate()} starts, from the message's start.
     */
    public static final int PARTICIPANT_PREVIOUS_CLOSE_PRICE_DATE_OFFSET = 117;

    /**
     * Where {@link #participantLastPrice()} starts, from the message's start.
     */
    public static final int PARTICIPANT_LAST_PRICE_OFFSET = 121;

    /**
     * The decimal places of {@link #participantLastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #participantHighPrice()} starts, from the message's start.
     */
    public static final int PARTICIPANT_HIGH_PRICE_OFFSET = 129;

    /**
     * The decimal places of {@link #participantHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #participantLowPrice()} starts, from the message's start.
     */
    public static final int PARTICIPANT_LOW_PRICE_OFFSET = 137;

    /**
     * The decimal places of {@link #participantLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #participantOpenPrice()} starts, from the message's start.
     */
    public static final int PARTICIPANT_OPEN_PRICE_OFFSET = 145;

    /**
     * The decimal places of {@link #participantOpenPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_OPEN_PRICE_DECIMALS = 6;

    /**
     * Where {@link #participantFractionalTotalVolume()} starts, from the message's start.
     */
    public static final int PARTICIPANT_FRACTIONAL_TOTAL_VOLUME_OFFSET = 153;

    /**
     * The decimal places of {@link #participantFractionalTotalVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPANT_FRACTIONAL_TOTAL_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #participantTick()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TICK_OFFSET = 161;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView correctedSaleConditionView = new TextView(4, (byte) ' ', false, true);

    private final TextView originalSaleConditionView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalTradeCorrectionMessage() {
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
     * Corrected total number of shares which traded in a single transaction. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_FRACTIONAL_TRADE_VOLUME_DECIMALS
     */
    public long correctedFractionalTradeVolume() {
        return Codec.getLongBE(buffer, offset + CORRECTED_FRACTIONAL_TRADE_VOLUME_OFFSET);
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
     * Original total number of shares which traded in a single transaction. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_FRACTIONAL_TRADE_VOLUME_DECIMALS
     */
    public long originalFractionalTradeVolume() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_FRACTIONAL_TRADE_VOLUME_OFFSET);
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
     * Consolidated total volume of shares traded. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_FRACTIONAL_TOTAL_VOLUME_DECIMALS
     */
    public long consolidatedFractionalTotalVolume() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_FRACTIONAL_TOTAL_VOLUME_OFFSET);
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
     * Participant total volume of shares traded. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of PARTICIPANT_FRACTIONAL_TOTAL_VOLUME_DECIMALS
     */
    public long participantFractionalTotalVolume() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_FRACTIONAL_TOTAL_VOLUME_OFFSET);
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
        builder.append(", correctedFractionalTradeVolume=").append(Long.toUnsignedString(correctedFractionalTradeVolume()));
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
        builder.append(", originalFractionalTradeVolume=").append(Long.toUnsignedString(originalFractionalTradeVolume()));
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
        builder.append(", consolidatedFractionalTotalVolume=").append(Long.toUnsignedString(consolidatedFractionalTotalVolume()));
        builder.append(", consolidatedTick=").append(consolidatedTick());
        builder.append(", participantPreviousClosePriceDate=").append(participantPreviousClosePriceDate());
        builder.append(", participantLastPrice=").append(Long.toUnsignedString(participantLastPrice()));
        builder.append(", participantHighPrice=").append(Long.toUnsignedString(participantHighPrice()));
        builder.append(", participantLowPrice=").append(Long.toUnsignedString(participantLowPrice()));
        builder.append(", participantOpenPrice=").append(Long.toUnsignedString(participantOpenPrice()));
        builder.append(", participantFractionalTotalVolume=").append(Long.toUnsignedString(participantFractionalTotalVolume()));
        builder.append(", participantTick=").append(participantTick());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
