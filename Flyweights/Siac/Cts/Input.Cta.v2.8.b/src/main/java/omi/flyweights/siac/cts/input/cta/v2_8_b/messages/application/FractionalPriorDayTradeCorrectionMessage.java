package omi.flyweights.siac.cts.input.cta.v2_8_b.messages.application;

import omi.flyweights.siac.cts.input.cta.v2_8_b.enums.InstrumentType;
import omi.flyweights.siac.cts.input.cta.v2_8_b.enums.TradeReportingFacilityId;
import omi.flyweights.siac.cts.input.cta.v2_8_b.types.Codec;
import omi.flyweights.siac.cts.input.cta.v2_8_b.types.Flyweight;
import omi.flyweights.siac.cts.input.cta.v2_8_b.types.Message;
import omi.flyweights.siac.cts.input.cta.v2_8_b.types.TextView;

/**
 * Represents the FractionalPriorDayTradeCorrectionMessage message from the Input protocol.
 *
 * <p>
 * Used to correct a prior day transaction when either the original or corrected volume is a fractional value.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalPriorDayTradeCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Prior Day Trade Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 77;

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
     * Where {@link #correctedPriorDayTradeDateAndTimeSeconds()} starts, from the message's start.
     */
    public static final int CORRECTED_PRIOR_DAY_TRADE_DATE_AND_TIME_SECONDS_OFFSET = 36;

    /**
     * Where {@link #correctedPriorDayTradeDateAndTimeNanoseconds()} starts, from the message's start.
     */
    public static final int CORRECTED_PRIOR_DAY_TRADE_DATE_AND_TIME_NANOSECONDS_OFFSET = 40;

    /**
     * Where {@link #tradeReportingFacilityId()} starts, from the message's start.
     */
    public static final int TRADE_REPORTING_FACILITY_ID_OFFSET = 44;

    /**
     * Where {@link #originalSaleCondition()} starts, from the message's start.
     */
    public static final int ORIGINAL_SALE_CONDITION_OFFSET = 45;

    /**
     * Where {@link #originalTradePrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_PRICE_OFFSET = 49;

    /**
     * The decimal places of {@link #originalTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_TRADE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #originalFractionalTradeVolume()} starts, from the message's start.
     */
    public static final int ORIGINAL_FRACTIONAL_TRADE_VOLUME_OFFSET = 57;

    /**
     * The decimal places of {@link #originalFractionalTradeVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_FRACTIONAL_TRADE_VOLUME_DECIMALS = 6;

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
     * Where {@link #originalPriorDayTradeDateAndTimeSeconds()} starts, from the message's start.
     */
    public static final int ORIGINAL_PRIOR_DAY_TRADE_DATE_AND_TIME_SECONDS_OFFSET = 69;

    /**
     * Where {@link #originalPriorDayTradeDateAndTimeNanoseconds()} starts, from the message's start.
     */
    public static final int ORIGINAL_PRIOR_DAY_TRADE_DATE_AND_TIME_NANOSECONDS_OFFSET = 73;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView correctedSaleConditionView = new TextView(4, (byte) ' ', false, true);

    private final TextView originalSaleConditionView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalPriorDayTradeCorrectionMessage() {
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
     * Left justified, space-filled. Root symbol may be 1 to 6 characters with remaining characters available for possible suffixes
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
     * Corrected Sale Condition. Four positional Category levels per Sale Condition table
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView correctedSaleCondition() {
        return correctedSaleConditionView.wrap(buffer, offset + CORRECTED_SALE_CONDITION_OFFSET);
    }

    /**
     * Corrected Sale Condition. Four positional Category levels per Sale Condition table
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long correctedSaleConditionRaw() {
        return (Codec.getIntBE(buffer, offset + CORRECTED_SALE_CONDITION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Corrected monetary value of an individual share. Implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_TRADE_PRICE_DECIMALS
     */
    public long correctedTradePrice() {
        return Codec.getLongBE(buffer, offset + CORRECTED_TRADE_PRICE_OFFSET);
    }

    /**
     * Corrected total number of shares (represented in fraction) traded. Implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_FRACTIONAL_TRADE_VOLUME_DECIMALS
     */
    public long correctedFractionalTradeVolume() {
        return Codec.getLongBE(buffer, offset + CORRECTED_FRACTIONAL_TRADE_VOLUME_OFFSET);
    }

    /**
     * Corrected Seller's Sale Days. Allowed values 2 through 60. Optional set to zero
     *
     * @return the value
     */
    public short correctedSellersSaleDays() {
        return (short) (buffer.getByte(offset + CORRECTED_SELLERS_SALE_DAYS_OFFSET) & 0xFF);
    }

    /**
     * Corrected Stop Stock Indicator
     *
     * @return the character
     */
    public char correctedStopStockIndicator() {
        return (char) (buffer.getByte(offset + CORRECTED_STOP_STOCK_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Corrected Trade Through Exempt Indicator
     *
     * @return the character
     */
    public char correctedTradeThroughExemptIndicator() {
        return (char) (buffer.getByte(offset + CORRECTED_TRADE_THROUGH_EXEMPT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Corrected Short Sale Restriction Indicator
     *
     * @return the character
     */
    public char correctedShortSaleRestrictionIndicator() {
        return (char) (buffer.getByte(offset + CORRECTED_SHORT_SALE_RESTRICTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of seconds since Unix epoch 1/1/1970 00:00:00 UTC
     *
     * @return the value
     */
    public long correctedPriorDayTradeDateAndTimeSeconds() {
        return Codec.getIntBE(buffer, offset + CORRECTED_PRIOR_DAY_TRADE_DATE_AND_TIME_SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanosecond portion of the timestamp
     *
     * @return the value
     */
    public long correctedPriorDayTradeDateAndTimeNanoseconds() {
        return Codec.getIntBE(buffer, offset + CORRECTED_PRIOR_DAY_TRADE_DATE_AND_TIME_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies the Participant with whom a Trade Reporting Facility (TRF) has been formed. Space-filled when TRF Not Applicable
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportingFacilityIdRaw()}
     */
    public TradeReportingFacilityId tradeReportingFacilityId() {
        return TradeReportingFacilityId.get(tradeReportingFacilityIdRaw());
    }

    /**
     * Identifies the Participant with whom a Trade Reporting Facility (TRF) has been formed. Space-filled when TRF Not Applicable
     *
     * @return the value as it was sent
     */
    public char tradeReportingFacilityIdRaw() {
        return (char) (buffer.getByte(offset + TRADE_REPORTING_FACILITY_ID_OFFSET) & 0xFF);
    }

    /**
     * Original Sale Condition. Four positional Category levels per Sale Condition table
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalSaleCondition() {
        return originalSaleConditionView.wrap(buffer, offset + ORIGINAL_SALE_CONDITION_OFFSET);
    }

    /**
     * Original Sale Condition. Four positional Category levels per Sale Condition table
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long originalSaleConditionRaw() {
        return (Codec.getIntBE(buffer, offset + ORIGINAL_SALE_CONDITION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Original monetary value of an individual share. Implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_TRADE_PRICE_DECIMALS
     */
    public long originalTradePrice() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_TRADE_PRICE_OFFSET);
    }

    /**
     * Original total number of shares (represented in fraction) traded. Implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_FRACTIONAL_TRADE_VOLUME_DECIMALS
     */
    public long originalFractionalTradeVolume() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_FRACTIONAL_TRADE_VOLUME_OFFSET);
    }

    /**
     * Original Seller's Sale Days. Allowed values 2 through 60. Optional set to zero
     *
     * @return the value
     */
    public short originalSellersSaleDays() {
        return (short) (buffer.getByte(offset + ORIGINAL_SELLERS_SALE_DAYS_OFFSET) & 0xFF);
    }

    /**
     * Original Stop Stock Indicator
     *
     * @return the character
     */
    public char originalStopStockIndicator() {
        return (char) (buffer.getByte(offset + ORIGINAL_STOP_STOCK_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Original Trade Through Exempt Indicator
     *
     * @return the character
     */
    public char originalTradeThroughExemptIndicator() {
        return (char) (buffer.getByte(offset + ORIGINAL_TRADE_THROUGH_EXEMPT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Original Short Sale Restriction Indicator
     *
     * @return the character
     */
    public char originalShortSaleRestrictionIndicator() {
        return (char) (buffer.getByte(offset + ORIGINAL_SHORT_SALE_RESTRICTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of seconds since Unix epoch 1/1/1970 00:00:00 UTC
     *
     * @return the value
     */
    public long originalPriorDayTradeDateAndTimeSeconds() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_PRIOR_DAY_TRADE_DATE_AND_TIME_SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanosecond portion of the timestamp
     *
     * @return the value
     */
    public long originalPriorDayTradeDateAndTimeNanoseconds() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_PRIOR_DAY_TRADE_DATE_AND_TIME_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", correctedPriorDayTradeDateAndTimeSeconds=").append(correctedPriorDayTradeDateAndTimeSeconds());
        builder.append(", correctedPriorDayTradeDateAndTimeNanoseconds=").append(correctedPriorDayTradeDateAndTimeNanoseconds());
        TradeReportingFacilityId tradeReportingFacilityId = tradeReportingFacilityId();
        if (tradeReportingFacilityId == null) {
            builder.append(", tradeReportingFacilityId=").append(tradeReportingFacilityIdRaw());
        }
        else {
            builder.append(", tradeReportingFacilityId=").append(tradeReportingFacilityId.name());
        }
        builder.append(", originalSaleCondition=").append(originalSaleCondition());
        builder.append(", originalTradePrice=").append(Long.toUnsignedString(originalTradePrice()));
        builder.append(", originalFractionalTradeVolume=").append(Long.toUnsignedString(originalFractionalTradeVolume()));
        builder.append(", originalSellersSaleDays=").append(originalSellersSaleDays());
        builder.append(", originalStopStockIndicator=").append(originalStopStockIndicator());
        builder.append(", originalTradeThroughExemptIndicator=").append(originalTradeThroughExemptIndicator());
        builder.append(", originalShortSaleRestrictionIndicator=").append(originalShortSaleRestrictionIndicator());
        builder.append(", originalPriorDayTradeDateAndTimeSeconds=").append(originalPriorDayTradeDateAndTimeSeconds());
        builder.append(", originalPriorDayTradeDateAndTimeNanoseconds=").append(originalPriorDayTradeDateAndTimeNanoseconds());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
