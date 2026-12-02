package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.AuctionOrigin;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.BonusWarrantsWithActiveBonus;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.ExemptionSituation;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.NonAvailabilityReason;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.SecurityTradingStatus;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.StaticRangeType;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Message;

/**
 * Represents the SecurityStatusMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Message sent by the server to inform on the status of one security
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 115;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 4;

    /**
     * Where {@link #transactionDateAndTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_DATE_AND_TIME_OFFSET = 8;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #staticPrice()} starts, from the message's start.
     */
    public static final int STATIC_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #staticPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STATIC_PRICE_DECIMALS = 6;

    /**
     * Where {@link #dynamicPriceOscilationPercentage()} starts, from the message's start.
     */
    public static final int DYNAMIC_PRICE_OSCILATION_PERCENTAGE_OFFSET = 32;

    /**
     * The decimal places of {@link #dynamicPriceOscilationPercentage()}: its raw integer is the value times ten to this power.
     */
    public static final int DYNAMIC_PRICE_OSCILATION_PERCENTAGE_DECIMALS = 4;

    /**
     * Where {@link #dynamicRangeMultiplier()} starts, from the message's start.
     */
    public static final int DYNAMIC_RANGE_MULTIPLIER_OFFSET = 40;

    /**
     * Where {@link #auctionTriggerPrice()} starts, from the message's start.
     */
    public static final int AUCTION_TRIGGER_PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #auctionTriggerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_TRIGGER_PRICE_DECIMALS = 6;

    /**
     * Where {@link #auctionEndTime()} starts, from the message's start.
     */
    public static final int AUCTION_END_TIME_OFFSET = 49;

    /**
     * Where {@link #liquidativeValueDate()} starts, from the message's start.
     */
    public static final int LIQUIDATIVE_VALUE_DATE_OFFSET = 57;

    /**
     * Where {@link #bonusWarrantsWithActiveBonus()} starts, from the message's start.
     */
    public static final int BONUS_WARRANTS_WITH_ACTIVE_BONUS_OFFSET = 61;

    /**
     * Where {@link #securityTradingStatus()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_STATUS_OFFSET = 62;

    /**
     * Where {@link #auctionOrigin()} starts, from the message's start.
     */
    public static final int AUCTION_ORIGIN_OFFSET = 63;

    /**
     * Where {@link #nonAvailabilityReason()} starts, from the message's start.
     */
    public static final int NON_AVAILABILITY_REASON_OFFSET = 64;

    /**
     * Where {@link #exemptionSituation()} starts, from the message's start.
     */
    public static final int EXEMPTION_SITUATION_OFFSET = 65;

    /**
     * Where {@link #blockOscilationPercentage()} starts, from the message's start.
     */
    public static final int BLOCK_OSCILATION_PERCENTAGE_OFFSET = 66;

    /**
     * The decimal places of {@link #blockOscilationPercentage()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_OSCILATION_PERCENTAGE_DECIMALS = 4;

    /**
     * Where {@link #highLimitPrice()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PRICE_OFFSET = 74;

    /**
     * The decimal places of {@link #highLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PRICE_DECIMALS = 6;

    /**
     * Where {@link #lowLimitPrice()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PRICE_OFFSET = 82;

    /**
     * The decimal places of {@link #lowLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PRICE_DECIMALS = 6;

    /**
     * Where {@link #liquidativeValue()} starts, from the message's start.
     */
    public static final int LIQUIDATIVE_VALUE_OFFSET = 90;

    /**
     * The decimal places of {@link #liquidativeValue()}: its raw integer is the value times ten to this power.
     */
    public static final int LIQUIDATIVE_VALUE_DECIMALS = 6;

    /**
     * Where {@link #staticRangeType()} starts, from the message's start.
     */
    public static final int STATIC_RANGE_TYPE_OFFSET = 98;

    /**
     * Where {@link #orderStaticRange()} starts, from the message's start.
     */
    public static final int ORDER_STATIC_RANGE_OFFSET = 99;

    /**
     * The decimal places of {@link #orderStaticRange()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_STATIC_RANGE_DECIMALS = 6;

    /**
     * Where {@link #blockStaticRange()} starts, from the message's start.
     */
    public static final int BLOCK_STATIC_RANGE_OFFSET = 107;

    /**
     * The decimal places of {@link #blockStaticRange()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_STATIC_RANGE_DECIMALS = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityStatusMessage() {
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
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument (or Book) code
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Transaction Date and Time in nanoseconds since 1-jan-1970 UTC
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionDateAndTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_DATE_AND_TIME_OFFSET);
    }

    /**
     * Reference price
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS
     */
    public long referencePrice() {
        return Codec.getLongLE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    /**
     * Static Price
     *
     * @return the raw integer, the value times ten to the power of STATIC_PRICE_DECIMALS
     */
    public long staticPrice() {
        return Codec.getLongLE(buffer, offset + STATIC_PRICE_OFFSET);
    }

    /**
     * Percentage of dynamic range
     *
     * @return the raw integer, the value times ten to the power of DYNAMIC_PRICE_OSCILATION_PERCENTAGE_DECIMALS
     */
    public long dynamicPriceOscilationPercentage() {
        return Codec.getLongLE(buffer, offset + DYNAMIC_PRICE_OSCILATION_PERCENTAGE_OFFSET);
    }

    /**
     * Dynamic Range Multiplier
     *
     * @return the value
     */
    public short dynamicRangeMultiplier() {
        return (short) (buffer.getByte(offset + DYNAMIC_RANGE_MULTIPLIER_OFFSET) & 0xFF);
    }

    /**
     * Auction Trigger Price
     *
     * @return the raw integer, the value times ten to the power of AUCTION_TRIGGER_PRICE_DECIMALS
     */
    public long auctionTriggerPrice() {
        return Codec.getLongLE(buffer, offset + AUCTION_TRIGGER_PRICE_OFFSET);
    }

    /**
     * Actual UTC time for the end of the auction
     *
     * @return nanoseconds since the Unix epoch
     */
    public long auctionEndTime() {
        return Codec.getLongLE(buffer, offset + AUCTION_END_TIME_OFFSET);
    }

    /**
     * Date of the Net Asset Value
     *
     * @return the value
     */
    public int liquidativeValueDate() {
        return Codec.getIntLE(buffer, offset + LIQUIDATIVE_VALUE_DATE_OFFSET);
    }

    /**
     * Indicates whether the bonus is active or not (bonus)
     *
     * @return the value, or null when the protocol declares none for {@link #bonusWarrantsWithActiveBonusRaw()}
     */
    public BonusWarrantsWithActiveBonus bonusWarrantsWithActiveBonus() {
        return BonusWarrantsWithActiveBonus.get(bonusWarrantsWithActiveBonusRaw());
    }

    /**
     * Indicates whether the bonus is active or not (bonus)
     *
     * @return the value as it was sent
     */
    public short bonusWarrantsWithActiveBonusRaw() {
        return (short) (buffer.getByte(offset + BONUS_WARRANTS_WITH_ACTIVE_BONUS_OFFSET) & 0xFF);
    }

    /**
     * Security Trading Status
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusRaw()}
     */
    public SecurityTradingStatus securityTradingStatus() {
        return SecurityTradingStatus.get(securityTradingStatusRaw());
    }

    /**
     * Security Trading Status
     *
     * @return the value as it was sent
     */
    public short securityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Auction type
     *
     * @return the value, or null when the protocol declares none for {@link #auctionOriginRaw()}
     */
    public AuctionOrigin auctionOrigin() {
        return AuctionOrigin.get(auctionOriginRaw());
    }

    /**
     * Auction type
     *
     * @return the value as it was sent
     */
    public short auctionOriginRaw() {
        return (short) (buffer.getByte(offset + AUCTION_ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * Reason security halted
     *
     * @return the value, or null when the protocol declares none for {@link #nonAvailabilityReasonRaw()}
     */
    public NonAvailabilityReason nonAvailabilityReason() {
        return NonAvailabilityReason.get(nonAvailabilityReasonRaw());
    }

    /**
     * Reason security halted
     *
     * @return the value as it was sent
     */
    public short nonAvailabilityReasonRaw() {
        return (short) (buffer.getByte(offset + NON_AVAILABILITY_REASON_OFFSET) & 0xFF);
    }

    /**
     * Type of exemption
     *
     * @return the value, or null when the protocol declares none for {@link #exemptionSituationRaw()}
     */
    public ExemptionSituation exemptionSituation() {
        return ExemptionSituation.get(exemptionSituationRaw());
    }

    /**
     * Type of exemption
     *
     * @return the value as it was sent
     */
    public char exemptionSituationRaw() {
        return (char) (buffer.getByte(offset + EXEMPTION_SITUATION_OFFSET) & 0xFF);
    }

    /**
     * Price fluctuation on bid/ask spread midpoint for agreed blocks
     *
     * @return the raw integer, the value times ten to the power of BLOCK_OSCILATION_PERCENTAGE_DECIMALS
     */
    public long blockOscilationPercentage() {
        return Codec.getLongLE(buffer, offset + BLOCK_OSCILATION_PERCENTAGE_OFFSET);
    }

    /**
     * High limit price
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PRICE_DECIMALS
     */
    public long highLimitPrice() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PRICE_OFFSET);
    }

    /**
     * Low limit price
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PRICE_DECIMALS
     */
    public long lowLimitPrice() {
        return Codec.getLongLE(buffer, offset + LOW_LIMIT_PRICE_OFFSET);
    }

    /**
     * Net Asset Value
     *
     * @return the raw integer, the value times ten to the power of LIQUIDATIVE_VALUE_DECIMALS
     */
    public long liquidativeValue() {
        return Codec.getLongLE(buffer, offset + LIQUIDATIVE_VALUE_OFFSET);
    }

    /**
     * Static range type
     *
     * @return the value, or null when the protocol declares none for {@link #staticRangeTypeRaw()}
     */
    public StaticRangeType staticRangeType() {
        return StaticRangeType.get(staticRangeTypeRaw());
    }

    /**
     * Static range type
     *
     * @return the value as it was sent
     */
    public char staticRangeTypeRaw() {
        return (char) (buffer.getByte(offset + STATIC_RANGE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Percentage of static range
     *
     * @return the raw integer, the value times ten to the power of ORDER_STATIC_RANGE_DECIMALS
     */
    public long orderStaticRange() {
        return Codec.getLongLE(buffer, offset + ORDER_STATIC_RANGE_OFFSET);
    }

    /**
     * Static range for parametrised blocks
     *
     * @return the raw integer, the value times ten to the power of BLOCK_STATIC_RANGE_DECIMALS
     */
    public long blockStaticRange() {
        return Codec.getLongLE(buffer, offset + BLOCK_STATIC_RANGE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", referencePrice=").append(referencePrice());
        builder.append(", staticPrice=").append(staticPrice());
        builder.append(", dynamicPriceOscilationPercentage=").append(dynamicPriceOscilationPercentage());
        builder.append(", dynamicRangeMultiplier=").append(dynamicRangeMultiplier());
        builder.append(", auctionTriggerPrice=").append(auctionTriggerPrice());
        builder.append(", auctionEndTime=").append(auctionEndTime());
        builder.append(", liquidativeValueDate=").append(liquidativeValueDate());
        BonusWarrantsWithActiveBonus bonusWarrantsWithActiveBonus = bonusWarrantsWithActiveBonus();
        if (bonusWarrantsWithActiveBonus == null) {
            builder.append(", bonusWarrantsWithActiveBonus=").append(bonusWarrantsWithActiveBonusRaw());
        }
        else {
            builder.append(", bonusWarrantsWithActiveBonus=").append(bonusWarrantsWithActiveBonus.name());
        }
        SecurityTradingStatus securityTradingStatus = securityTradingStatus();
        if (securityTradingStatus == null) {
            builder.append(", securityTradingStatus=").append(securityTradingStatusRaw());
        }
        else {
            builder.append(", securityTradingStatus=").append(securityTradingStatus.name());
        }
        AuctionOrigin auctionOrigin = auctionOrigin();
        if (auctionOrigin == null) {
            builder.append(", auctionOrigin=").append(auctionOriginRaw());
        }
        else {
            builder.append(", auctionOrigin=").append(auctionOrigin.name());
        }
        NonAvailabilityReason nonAvailabilityReason = nonAvailabilityReason();
        if (nonAvailabilityReason == null) {
            builder.append(", nonAvailabilityReason=").append(nonAvailabilityReasonRaw());
        }
        else {
            builder.append(", nonAvailabilityReason=").append(nonAvailabilityReason.name());
        }
        ExemptionSituation exemptionSituation = exemptionSituation();
        if (exemptionSituation == null) {
            builder.append(", exemptionSituation=").append(exemptionSituationRaw());
        }
        else {
            builder.append(", exemptionSituation=").append(exemptionSituation.name());
        }
        builder.append(", blockOscilationPercentage=").append(blockOscilationPercentage());
        builder.append(", highLimitPrice=").append(highLimitPrice());
        builder.append(", lowLimitPrice=").append(lowLimitPrice());
        builder.append(", liquidativeValue=").append(liquidativeValue());
        StaticRangeType staticRangeType = staticRangeType();
        if (staticRangeType == null) {
            builder.append(", staticRangeType=").append(staticRangeTypeRaw());
        }
        else {
            builder.append(", staticRangeType=").append(staticRangeType.name());
        }
        builder.append(", orderStaticRange=").append(orderStaticRange());
        builder.append(", blockStaticRange=").append(blockStaticRange());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
