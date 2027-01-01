package omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.messages.application;

import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.types.Codec;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.types.Flyweight;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.types.Message;

/**
 * Represents the PartialSystemInformationMessage message from the OrderEntry protocol.
 *
 * <p>
 * 7321 MS_SYSTEM_INFO_DATA 106 I Confidential Currency Derivatives Trading System - Protocol for Non-Neat Front End, carried in the MS_SYSTEM_INFO_DATA structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PartialSystemInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Partial System Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 66;

    /**
     * Where {@link #stMarketStatusNormal()} starts, from the message's start.
     */
    public static final int ST_MARKET_STATUS_NORMAL_OFFSET = 0;

    /**
     * Where {@link #stMarketStatusOddlot()} starts, from the message's start.
     */
    public static final int ST_MARKET_STATUS_ODDLOT_OFFSET = 2;

    /**
     * Where {@link #stMarketStatusSpot()} starts, from the message's start.
     */
    public static final int ST_MARKET_STATUS_SPOT_OFFSET = 4;

    /**
     * Where {@link #stMarketStatusAuction()} starts, from the message's start.
     */
    public static final int ST_MARKET_STATUS_AUCTION_OFFSET = 6;

    /**
     * Where {@link #stExMarketStatusNormal()} starts, from the message's start.
     */
    public static final int ST_EX_MARKET_STATUS_NORMAL_OFFSET = 8;

    /**
     * Where {@link #stExMarketStatusOddlot()} starts, from the message's start.
     */
    public static final int ST_EX_MARKET_STATUS_ODDLOT_OFFSET = 10;

    /**
     * Where {@link #stExMarketStatusSpot()} starts, from the message's start.
     */
    public static final int ST_EX_MARKET_STATUS_SPOT_OFFSET = 12;

    /**
     * Where {@link #stExMarketStatusAuction()} starts, from the message's start.
     */
    public static final int ST_EX_MARKET_STATUS_AUCTION_OFFSET = 14;

    /**
     * Where {@link #stPlMarketStatusNormal()} starts, from the message's start.
     */
    public static final int ST_PL_MARKET_STATUS_NORMAL_OFFSET = 16;

    /**
     * Where {@link #stPlMarketStatusOddlot()} starts, from the message's start.
     */
    public static final int ST_PL_MARKET_STATUS_ODDLOT_OFFSET = 18;

    /**
     * Where {@link #stPlMarketStatusSpot()} starts, from the message's start.
     */
    public static final int ST_PL_MARKET_STATUS_SPOT_OFFSET = 20;

    /**
     * Where {@link #stPlMarketStatusAuction()} starts, from the message's start.
     */
    public static final int ST_PL_MARKET_STATUS_AUCTION_OFFSET = 22;

    /**
     * Where {@link #updatePortfolio()} starts, from the message's start.
     */
    public static final int UPDATE_PORTFOLIO_OFFSET = 24;

    /**
     * Where {@link #cFiller()} starts, from the message's start.
     */
    public static final int C_FILLER_OFFSET = 25;

    /**
     * Where {@link #marketIndex()} starts, from the message's start.
     */
    public static final int MARKET_INDEX_OFFSET = 26;

    /**
     * Where {@link #defaultSettlementPeriodNormal()} starts, from the message's start.
     */
    public static final int DEFAULT_SETTLEMENT_PERIOD_NORMAL_OFFSET = 30;

    /**
     * Where {@link #defaultSettlementPeriodSpot()} starts, from the message's start.
     */
    public static final int DEFAULT_SETTLEMENT_PERIOD_SPOT_OFFSET = 32;

    /**
     * Where {@link #defaultSettlementPeriodAuction()} starts, from the message's start.
     */
    public static final int DEFAULT_SETTLEMENT_PERIOD_AUCTION_OFFSET = 34;

    /**
     * Where {@link #competitorPeriod()} starts, from the message's start.
     */
    public static final int COMPETITOR_PERIOD_OFFSET = 36;

    /**
     * Where {@link #solicitorPeriod()} starts, from the message's start.
     */
    public static final int SOLICITOR_PERIOD_OFFSET = 38;

    /**
     * Where {@link #warningPercent()} starts, from the message's start.
     */
    public static final int WARNING_PERCENT_OFFSET = 40;

    /**
     * Where {@link #volumeFreezePercent()} starts, from the message's start.
     */
    public static final int VOLUME_FREEZE_PERCENT_OFFSET = 42;

    /**
     * Where {@link #snapQuoteTime()} starts, from the message's start.
     */
    public static final int SNAP_QUOTE_TIME_OFFSET = 44;

    /**
     * Where {@link #boardLotQuantity()} starts, from the message's start.
     */
    public static final int BOARD_LOT_QUANTITY_OFFSET = 48;

    /**
     * Where {@link #tickSize()} starts, from the message's start.
     */
    public static final int TICK_SIZE_OFFSET = 52;

    /**
     * Where {@link #maximumGtcDays()} starts, from the message's start.
     */
    public static final int MAXIMUM_GTC_DAYS_OFFSET = 56;

    /**
     * Where {@link #stStockEligibleIndicators()} starts, from the message's start.
     */
    public static final int ST_STOCK_ELIGIBLE_INDICATORS_OFFSET = 58;

    /**
     * Where {@link #disclosedQuantityPercentAllowed()} starts, from the message's start.
     */
    public static final int DISCLOSED_QUANTITY_PERCENT_ALLOWED_OFFSET = 60;

    /**
     * Where {@link #riskFreeInterestRate()} starts, from the message's start.
     */
    public static final int RISK_FREE_INTEREST_RATE_OFFSET = 62;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PartialSystemInformationMessage() {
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
     * Normal
     *
     * @return the value
     */
    public short stMarketStatusNormal() {
        return Codec.getShortBE(buffer, offset + ST_MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Oddlot
     *
     * @return the value
     */
    public short stMarketStatusOddlot() {
        return Codec.getShortBE(buffer, offset + ST_MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Spot
     *
     * @return the value
     */
    public short stMarketStatusSpot() {
        return Codec.getShortBE(buffer, offset + ST_MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Auction
     *
     * @return the value
     */
    public short stMarketStatusAuction() {
        return Codec.getShortBE(buffer, offset + ST_MARKET_STATUS_AUCTION_OFFSET);
    }

    /**
     * Normal
     *
     * @return the value
     */
    public short stExMarketStatusNormal() {
        return Codec.getShortBE(buffer, offset + ST_EX_MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Oddlot
     *
     * @return the value
     */
    public short stExMarketStatusOddlot() {
        return Codec.getShortBE(buffer, offset + ST_EX_MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Spot
     *
     * @return the value
     */
    public short stExMarketStatusSpot() {
        return Codec.getShortBE(buffer, offset + ST_EX_MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Auction
     *
     * @return the value
     */
    public short stExMarketStatusAuction() {
        return Codec.getShortBE(buffer, offset + ST_EX_MARKET_STATUS_AUCTION_OFFSET);
    }

    /**
     * Normal
     *
     * @return the value
     */
    public short stPlMarketStatusNormal() {
        return Codec.getShortBE(buffer, offset + ST_PL_MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Oddlot
     *
     * @return the value
     */
    public short stPlMarketStatusOddlot() {
        return Codec.getShortBE(buffer, offset + ST_PL_MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Spot
     *
     * @return the value
     */
    public short stPlMarketStatusSpot() {
        return Codec.getShortBE(buffer, offset + ST_PL_MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Auction
     *
     * @return the value
     */
    public short stPlMarketStatusAuction() {
        return Codec.getShortBE(buffer, offset + ST_PL_MARKET_STATUS_AUCTION_OFFSET);
    }

    /**
     * Not used
     *
     * @return the character
     */
    public char updatePortfolio() {
        return (char) (buffer.getByte(offset + UPDATE_PORTFOLIO_OFFSET) & 0xFF);
    }

    /**
     * cFiller
     *
     * @return the character
     */
    public char cFiller() {
        return (char) (buffer.getByte(offset + C_FILLER_OFFSET) & 0xFF);
    }

    /**
     * This value will be set to thousand and of no use
     *
     * @return the value
     */
    public int marketIndex() {
        return Codec.getIntBE(buffer, offset + MARKET_INDEX_OFFSET);
    }

    /**
     * DefaultSettlementPeriod (Normal)
     *
     * @return the value
     */
    public short defaultSettlementPeriodNormal() {
        return Codec.getShortBE(buffer, offset + DEFAULT_SETTLEMENT_PERIOD_NORMAL_OFFSET);
    }

    /**
     * DefaultSettlementPeriod (Spot)
     *
     * @return the value
     */
    public short defaultSettlementPeriodSpot() {
        return Codec.getShortBE(buffer, offset + DEFAULT_SETTLEMENT_PERIOD_SPOT_OFFSET);
    }

    /**
     * DefaultSettlementPeriod (Auction)
     *
     * @return the value
     */
    public short defaultSettlementPeriodAuction() {
        return Codec.getShortBE(buffer, offset + DEFAULT_SETTLEMENT_PERIOD_AUCTION_OFFSET);
    }

    /**
     * This field contains the default competitor period for auction
     *
     * @return the value
     */
    public short competitorPeriod() {
        return Codec.getShortBE(buffer, offset + COMPETITOR_PERIOD_OFFSET);
    }

    /**
     * This field contains the default solicitor period for auction
     *
     * @return the value
     */
    public short solicitorPeriod() {
        return Codec.getShortBE(buffer, offset + SOLICITOR_PERIOD_OFFSET);
    }

    /**
     * This field contains the warning percentage. (Refer to Turnover Limit Exceeded or Broker Reactivated in Chapter 9) Note: - If a broker exceeds his turnover by this value in percent, then a warning message is broadcast to all traders
     *
     * @return the value
     */
    public short warningPercent() {
        return Codec.getShortBE(buffer, offset + WARNING_PERCENT_OFFSET);
    }

    /**
     * VolumeFreezePercent
     *
     * @return the value
     */
    public short volumeFreezePercent() {
        return Codec.getShortBE(buffer, offset + VOLUME_FREEZE_PERCENT_OFFSET);
    }

    /**
     * This field contains the snap quote time
     *
     * @return the value
     */
    public short snapQuoteTime() {
        return Codec.getShortBE(buffer, offset + SNAP_QUOTE_TIME_OFFSET);
    }

    /**
     * This field contains the board lot quantity
     *
     * @return the value
     */
    public int boardLotQuantity() {
        return Codec.getIntBE(buffer, offset + BOARD_LOT_QUANTITY_OFFSET);
    }

    /**
     * This field contains the tick size
     *
     * @return the value
     */
    public int tickSize() {
        return Codec.getIntBE(buffer, offset + TICK_SIZE_OFFSET);
    }

    /**
     * This field contains the maximum number of days after which a Good Till Canceled order will be canceled
     *
     * @return the value
     */
    public short maximumGtcDays() {
        return Codec.getShortBE(buffer, offset + MAXIMUM_GTC_DAYS_OFFSET);
    }

    /**
     * St Stock Eligible Indicators
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short stStockEligibleIndicators() {
        return Codec.getShortBE(buffer, offset + ST_STOCK_ELIGIBLE_INDICATORS_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 12 of {@link #stStockEligibleIndicators()}
     */
    public int stStockEligibleIndicatorsReserved() {
        return (int) (stStockEligibleIndicators() & 0x1FFFL);
    }

    /**
     * BooksMerged
     *
     * @return bit 13 of {@link #stStockEligibleIndicators()}
     */
    public boolean stStockEligibleIndicatorsBooksMerged() {
        return ((stStockEligibleIndicators() >>> 13) & 1L) != 0L;
    }

    /**
     * This is not used
     *
     * @return bit 14 of {@link #stStockEligibleIndicators()}
     */
    public boolean stStockEligibleIndicatorsMinimumFill() {
        return ((stStockEligibleIndicators() >>> 14) & 1L) != 0L;
    }

    /**
     * 1 All Or None
     *
     * @return bit 15 of {@link #stStockEligibleIndicators()}
     */
    public boolean stStockEligibleIndicatorsAon() {
        return ((stStockEligibleIndicators() >>> 15) & 1L) != 0L;
    }

    /**
     * DisclosedQuantityPercentAllowed
     *
     * @return the value
     */
    public short disclosedQuantityPercentAllowed() {
        return Codec.getShortBE(buffer, offset + DISCLOSED_QUANTITY_PERCENT_ALLOWED_OFFSET);
    }

    /**
     * This field contains the risk free interest rate
     *
     * @return the value
     */
    public int riskFreeInterestRate() {
        return Codec.getIntBE(buffer, offset + RISK_FREE_INTEREST_RATE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stMarketStatusNormal=").append(stMarketStatusNormal());
        builder.append(", stMarketStatusOddlot=").append(stMarketStatusOddlot());
        builder.append(", stMarketStatusSpot=").append(stMarketStatusSpot());
        builder.append(", stMarketStatusAuction=").append(stMarketStatusAuction());
        builder.append(", stExMarketStatusNormal=").append(stExMarketStatusNormal());
        builder.append(", stExMarketStatusOddlot=").append(stExMarketStatusOddlot());
        builder.append(", stExMarketStatusSpot=").append(stExMarketStatusSpot());
        builder.append(", stExMarketStatusAuction=").append(stExMarketStatusAuction());
        builder.append(", stPlMarketStatusNormal=").append(stPlMarketStatusNormal());
        builder.append(", stPlMarketStatusOddlot=").append(stPlMarketStatusOddlot());
        builder.append(", stPlMarketStatusSpot=").append(stPlMarketStatusSpot());
        builder.append(", stPlMarketStatusAuction=").append(stPlMarketStatusAuction());
        builder.append(", updatePortfolio=").append(updatePortfolio());
        builder.append(", cFiller=").append(cFiller());
        builder.append(", marketIndex=").append(marketIndex());
        builder.append(", defaultSettlementPeriodNormal=").append(defaultSettlementPeriodNormal());
        builder.append(", defaultSettlementPeriodSpot=").append(defaultSettlementPeriodSpot());
        builder.append(", defaultSettlementPeriodAuction=").append(defaultSettlementPeriodAuction());
        builder.append(", competitorPeriod=").append(competitorPeriod());
        builder.append(", solicitorPeriod=").append(solicitorPeriod());
        builder.append(", warningPercent=").append(warningPercent());
        builder.append(", volumeFreezePercent=").append(volumeFreezePercent());
        builder.append(", snapQuoteTime=").append(snapQuoteTime());
        builder.append(", boardLotQuantity=").append(boardLotQuantity());
        builder.append(", tickSize=").append(tickSize());
        builder.append(", maximumGtcDays=").append(maximumGtcDays());
        builder.append(", stStockEligibleIndicators=").append(stStockEligibleIndicators());
        builder.append(", disclosedQuantityPercentAllowed=").append(disclosedQuantityPercentAllowed());
        builder.append(", riskFreeInterestRate=").append(riskFreeInterestRate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
