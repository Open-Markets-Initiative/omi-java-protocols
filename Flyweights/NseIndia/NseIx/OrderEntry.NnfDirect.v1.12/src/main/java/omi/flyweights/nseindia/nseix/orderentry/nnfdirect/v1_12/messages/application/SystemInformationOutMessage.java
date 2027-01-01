package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application;

import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.Auction;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.Normal;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.Oddlot;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.Spot;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Codec;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Flyweight;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Message;

/**
 * Represents the SystemInformationOutMessage message from the OrderEntry protocol.
 *
 * <p>
 * Carries the system information of the trading system, in full or as the partial response to a local database request
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SystemInformationOutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "System Information Out Message";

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
    public SystemInformationOutMessage() {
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
     * Status of the normal market
     *
     * @return the value, or null when the protocol declares none for {@link #stMarketStatusNormalRaw()}
     */
    public Normal stMarketStatusNormal() {
        return Normal.get(stMarketStatusNormalRaw());
    }

    /**
     * Status of the normal market
     *
     * @return the value as it was sent
     */
    public short stMarketStatusNormalRaw() {
        return Codec.getShortBE(buffer, offset + ST_MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Status of the odd lot market
     *
     * @return the value, or null when the protocol declares none for {@link #stMarketStatusOddlotRaw()}
     */
    public Oddlot stMarketStatusOddlot() {
        return Oddlot.get(stMarketStatusOddlotRaw());
    }

    /**
     * Status of the odd lot market
     *
     * @return the value as it was sent
     */
    public short stMarketStatusOddlotRaw() {
        return Codec.getShortBE(buffer, offset + ST_MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Status of the spot market
     *
     * @return the value, or null when the protocol declares none for {@link #stMarketStatusSpotRaw()}
     */
    public Spot stMarketStatusSpot() {
        return Spot.get(stMarketStatusSpotRaw());
    }

    /**
     * Status of the spot market
     *
     * @return the value as it was sent
     */
    public short stMarketStatusSpotRaw() {
        return Codec.getShortBE(buffer, offset + ST_MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Status of the auction market
     *
     * @return the value, or null when the protocol declares none for {@link #stMarketStatusAuctionRaw()}
     */
    public Auction stMarketStatusAuction() {
        return Auction.get(stMarketStatusAuctionRaw());
    }

    /**
     * Status of the auction market
     *
     * @return the value as it was sent
     */
    public short stMarketStatusAuctionRaw() {
        return Codec.getShortBE(buffer, offset + ST_MARKET_STATUS_AUCTION_OFFSET);
    }

    /**
     * Status of the normal market
     *
     * @return the value, or null when the protocol declares none for {@link #stExMarketStatusNormalRaw()}
     */
    public Normal stExMarketStatusNormal() {
        return Normal.get(stExMarketStatusNormalRaw());
    }

    /**
     * Status of the normal market
     *
     * @return the value as it was sent
     */
    public short stExMarketStatusNormalRaw() {
        return Codec.getShortBE(buffer, offset + ST_EX_MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Status of the odd lot market
     *
     * @return the value, or null when the protocol declares none for {@link #stExMarketStatusOddlotRaw()}
     */
    public Oddlot stExMarketStatusOddlot() {
        return Oddlot.get(stExMarketStatusOddlotRaw());
    }

    /**
     * Status of the odd lot market
     *
     * @return the value as it was sent
     */
    public short stExMarketStatusOddlotRaw() {
        return Codec.getShortBE(buffer, offset + ST_EX_MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Status of the spot market
     *
     * @return the value, or null when the protocol declares none for {@link #stExMarketStatusSpotRaw()}
     */
    public Spot stExMarketStatusSpot() {
        return Spot.get(stExMarketStatusSpotRaw());
    }

    /**
     * Status of the spot market
     *
     * @return the value as it was sent
     */
    public short stExMarketStatusSpotRaw() {
        return Codec.getShortBE(buffer, offset + ST_EX_MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Status of the auction market
     *
     * @return the value, or null when the protocol declares none for {@link #stExMarketStatusAuctionRaw()}
     */
    public Auction stExMarketStatusAuction() {
        return Auction.get(stExMarketStatusAuctionRaw());
    }

    /**
     * Status of the auction market
     *
     * @return the value as it was sent
     */
    public short stExMarketStatusAuctionRaw() {
        return Codec.getShortBE(buffer, offset + ST_EX_MARKET_STATUS_AUCTION_OFFSET);
    }

    /**
     * Status of the normal market
     *
     * @return the value, or null when the protocol declares none for {@link #stPlMarketStatusNormalRaw()}
     */
    public Normal stPlMarketStatusNormal() {
        return Normal.get(stPlMarketStatusNormalRaw());
    }

    /**
     * Status of the normal market
     *
     * @return the value as it was sent
     */
    public short stPlMarketStatusNormalRaw() {
        return Codec.getShortBE(buffer, offset + ST_PL_MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Status of the odd lot market
     *
     * @return the value, or null when the protocol declares none for {@link #stPlMarketStatusOddlotRaw()}
     */
    public Oddlot stPlMarketStatusOddlot() {
        return Oddlot.get(stPlMarketStatusOddlotRaw());
    }

    /**
     * Status of the odd lot market
     *
     * @return the value as it was sent
     */
    public short stPlMarketStatusOddlotRaw() {
        return Codec.getShortBE(buffer, offset + ST_PL_MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Status of the spot market
     *
     * @return the value, or null when the protocol declares none for {@link #stPlMarketStatusSpotRaw()}
     */
    public Spot stPlMarketStatusSpot() {
        return Spot.get(stPlMarketStatusSpotRaw());
    }

    /**
     * Status of the spot market
     *
     * @return the value as it was sent
     */
    public short stPlMarketStatusSpotRaw() {
        return Codec.getShortBE(buffer, offset + ST_PL_MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Status of the auction market
     *
     * @return the value, or null when the protocol declares none for {@link #stPlMarketStatusAuctionRaw()}
     */
    public Auction stPlMarketStatusAuction() {
        return Auction.get(stPlMarketStatusAuctionRaw());
    }

    /**
     * Status of the auction market
     *
     * @return the value as it was sent
     */
    public short stPlMarketStatusAuctionRaw() {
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
     * Filler
     *
     * @return the character
     */
    public char cFiller() {
        return (char) (buffer.getByte(offset + C_FILLER_OFFSET) & 0xFF);
    }

    /**
     * Set to a thousand and of no use
     *
     * @return the value
     */
    public int marketIndex() {
        return Codec.getIntBE(buffer, offset + MARKET_INDEX_OFFSET);
    }

    /**
     * Default settlement period for the normal market
     *
     * @return the value
     */
    public short defaultSettlementPeriodNormal() {
        return Codec.getShortBE(buffer, offset + DEFAULT_SETTLEMENT_PERIOD_NORMAL_OFFSET);
    }

    /**
     * Default settlement period for the spot market
     *
     * @return the value
     */
    public short defaultSettlementPeriodSpot() {
        return Codec.getShortBE(buffer, offset + DEFAULT_SETTLEMENT_PERIOD_SPOT_OFFSET);
    }

    /**
     * Default settlement period for the auction market
     *
     * @return the value
     */
    public short defaultSettlementPeriodAuction() {
        return Codec.getShortBE(buffer, offset + DEFAULT_SETTLEMENT_PERIOD_AUCTION_OFFSET);
    }

    /**
     * Default competitor period for an auction
     *
     * @return the value
     */
    public short competitorPeriod() {
        return Codec.getShortBE(buffer, offset + COMPETITOR_PERIOD_OFFSET);
    }

    /**
     * Default solicitor period for an auction
     *
     * @return the value
     */
    public short solicitorPeriod() {
        return Codec.getShortBE(buffer, offset + SOLICITOR_PERIOD_OFFSET);
    }

    /**
     * Warning percentage
     *
     * @return the value
     */
    public short warningPercent() {
        return Codec.getShortBE(buffer, offset + WARNING_PERCENT_OFFSET);
    }

    /**
     * Volume freeze percentage
     *
     * @return the value
     */
    public short volumeFreezePercent() {
        return Codec.getShortBE(buffer, offset + VOLUME_FREEZE_PERCENT_OFFSET);
    }

    /**
     * Snap quote time in seconds
     *
     * @return the value
     */
    public short snapQuoteTime() {
        return Codec.getShortBE(buffer, offset + SNAP_QUOTE_TIME_OFFSET);
    }

    /**
     * Regular lot quantity
     *
     * @return the value
     */
    public int boardLotQuantity() {
        return Codec.getIntBE(buffer, offset + BOARD_LOT_QUANTITY_OFFSET);
    }

    /**
     * Tick size
     *
     * @return the value
     */
    public int tickSize() {
        return Codec.getIntBE(buffer, offset + TICK_SIZE_OFFSET);
    }

    /**
     * Maximum number of days a Gtc order may live
     *
     * @return the value
     */
    public short maximumGtcDays() {
        return Codec.getShortBE(buffer, offset + MAXIMUM_GTC_DAYS_OFFSET);
    }

    /**
     * Order attributes the security is eligible for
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
     * Whether the books are merged
     *
     * @return bit 13 of {@link #stStockEligibleIndicators()}
     */
    public boolean stStockEligibleIndicatorsBooksMerged() {
        return ((stStockEligibleIndicators() >>> 13) & 1L) != 0L;
    }

    /**
     * Eligible for minimum fill orders
     *
     * @return bit 14 of {@link #stStockEligibleIndicators()}
     */
    public boolean stStockEligibleIndicatorsMinimumFill() {
        return ((stStockEligibleIndicators() >>> 14) & 1L) != 0L;
    }

    /**
     * Eligible for all or none orders
     *
     * @return bit 15 of {@link #stStockEligibleIndicators()}
     */
    public boolean stStockEligibleIndicatorsAon() {
        return ((stStockEligibleIndicators() >>> 15) & 1L) != 0L;
    }

    /**
     * Minimum disclosed quantity percentage allowed
     *
     * @return the value
     */
    public short disclosedQuantityPercentAllowed() {
        return Codec.getShortBE(buffer, offset + DISCLOSED_QUANTITY_PERCENT_ALLOWED_OFFSET);
    }

    /**
     * Risk free interest rate
     *
     * @return the value
     */
    public int riskFreeInterestRate() {
        return Codec.getIntBE(buffer, offset + RISK_FREE_INTEREST_RATE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        Normal stMarketStatusNormal = stMarketStatusNormal();
        if (stMarketStatusNormal == null) {
            builder.append("stMarketStatusNormal=").append(stMarketStatusNormalRaw());
        }
        else {
            builder.append("stMarketStatusNormal=").append(stMarketStatusNormal.name());
        }
        Oddlot stMarketStatusOddlot = stMarketStatusOddlot();
        if (stMarketStatusOddlot == null) {
            builder.append(", stMarketStatusOddlot=").append(stMarketStatusOddlotRaw());
        }
        else {
            builder.append(", stMarketStatusOddlot=").append(stMarketStatusOddlot.name());
        }
        Spot stMarketStatusSpot = stMarketStatusSpot();
        if (stMarketStatusSpot == null) {
            builder.append(", stMarketStatusSpot=").append(stMarketStatusSpotRaw());
        }
        else {
            builder.append(", stMarketStatusSpot=").append(stMarketStatusSpot.name());
        }
        Auction stMarketStatusAuction = stMarketStatusAuction();
        if (stMarketStatusAuction == null) {
            builder.append(", stMarketStatusAuction=").append(stMarketStatusAuctionRaw());
        }
        else {
            builder.append(", stMarketStatusAuction=").append(stMarketStatusAuction.name());
        }
        Normal stExMarketStatusNormal = stExMarketStatusNormal();
        if (stExMarketStatusNormal == null) {
            builder.append(", stExMarketStatusNormal=").append(stExMarketStatusNormalRaw());
        }
        else {
            builder.append(", stExMarketStatusNormal=").append(stExMarketStatusNormal.name());
        }
        Oddlot stExMarketStatusOddlot = stExMarketStatusOddlot();
        if (stExMarketStatusOddlot == null) {
            builder.append(", stExMarketStatusOddlot=").append(stExMarketStatusOddlotRaw());
        }
        else {
            builder.append(", stExMarketStatusOddlot=").append(stExMarketStatusOddlot.name());
        }
        Spot stExMarketStatusSpot = stExMarketStatusSpot();
        if (stExMarketStatusSpot == null) {
            builder.append(", stExMarketStatusSpot=").append(stExMarketStatusSpotRaw());
        }
        else {
            builder.append(", stExMarketStatusSpot=").append(stExMarketStatusSpot.name());
        }
        Auction stExMarketStatusAuction = stExMarketStatusAuction();
        if (stExMarketStatusAuction == null) {
            builder.append(", stExMarketStatusAuction=").append(stExMarketStatusAuctionRaw());
        }
        else {
            builder.append(", stExMarketStatusAuction=").append(stExMarketStatusAuction.name());
        }
        Normal stPlMarketStatusNormal = stPlMarketStatusNormal();
        if (stPlMarketStatusNormal == null) {
            builder.append(", stPlMarketStatusNormal=").append(stPlMarketStatusNormalRaw());
        }
        else {
            builder.append(", stPlMarketStatusNormal=").append(stPlMarketStatusNormal.name());
        }
        Oddlot stPlMarketStatusOddlot = stPlMarketStatusOddlot();
        if (stPlMarketStatusOddlot == null) {
            builder.append(", stPlMarketStatusOddlot=").append(stPlMarketStatusOddlotRaw());
        }
        else {
            builder.append(", stPlMarketStatusOddlot=").append(stPlMarketStatusOddlot.name());
        }
        Spot stPlMarketStatusSpot = stPlMarketStatusSpot();
        if (stPlMarketStatusSpot == null) {
            builder.append(", stPlMarketStatusSpot=").append(stPlMarketStatusSpotRaw());
        }
        else {
            builder.append(", stPlMarketStatusSpot=").append(stPlMarketStatusSpot.name());
        }
        Auction stPlMarketStatusAuction = stPlMarketStatusAuction();
        if (stPlMarketStatusAuction == null) {
            builder.append(", stPlMarketStatusAuction=").append(stPlMarketStatusAuctionRaw());
        }
        else {
            builder.append(", stPlMarketStatusAuction=").append(stPlMarketStatusAuction.name());
        }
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
