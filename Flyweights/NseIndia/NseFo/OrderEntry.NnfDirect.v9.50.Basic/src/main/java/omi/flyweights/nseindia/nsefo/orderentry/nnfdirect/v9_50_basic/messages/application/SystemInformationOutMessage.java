package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.messages.application;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums.ExMarketStatusAuction;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums.ExMarketStatusNormal;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums.ExMarketStatusOddlot;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums.ExMarketStatusSpot;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums.MarketStatusAuction;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums.MarketStatusNormal;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums.MarketStatusOddlot;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums.MarketStatusSpot;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums.PlMarketStatusAuction;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums.PlMarketStatusNormal;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums.PlMarketStatusOddlot;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums.PlMarketStatusSpot;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Codec;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Flyweight;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Message;

/**
 * Represents the SystemInformationOutMessage message from the OrderEntry protocol.
 *
 * <p>
 * Carries the system information of the trading system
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
     * Where {@link #marketStatusNormal()} starts, from the message's start.
     */
    public static final int MARKET_STATUS_NORMAL_OFFSET = 0;

    /**
     * Where {@link #marketStatusOddlot()} starts, from the message's start.
     */
    public static final int MARKET_STATUS_ODDLOT_OFFSET = 2;

    /**
     * Where {@link #marketStatusSpot()} starts, from the message's start.
     */
    public static final int MARKET_STATUS_SPOT_OFFSET = 4;

    /**
     * Where {@link #marketStatusAuction()} starts, from the message's start.
     */
    public static final int MARKET_STATUS_AUCTION_OFFSET = 6;

    /**
     * Where {@link #exMarketStatusNormal()} starts, from the message's start.
     */
    public static final int EX_MARKET_STATUS_NORMAL_OFFSET = 8;

    /**
     * Where {@link #exMarketStatusOddlot()} starts, from the message's start.
     */
    public static final int EX_MARKET_STATUS_ODDLOT_OFFSET = 10;

    /**
     * Where {@link #exMarketStatusSpot()} starts, from the message's start.
     */
    public static final int EX_MARKET_STATUS_SPOT_OFFSET = 12;

    /**
     * Where {@link #exMarketStatusAuction()} starts, from the message's start.
     */
    public static final int EX_MARKET_STATUS_AUCTION_OFFSET = 14;

    /**
     * Where {@link #plMarketStatusNormal()} starts, from the message's start.
     */
    public static final int PL_MARKET_STATUS_NORMAL_OFFSET = 16;

    /**
     * Where {@link #plMarketStatusOddlot()} starts, from the message's start.
     */
    public static final int PL_MARKET_STATUS_ODDLOT_OFFSET = 18;

    /**
     * Where {@link #plMarketStatusSpot()} starts, from the message's start.
     */
    public static final int PL_MARKET_STATUS_SPOT_OFFSET = 20;

    /**
     * Where {@link #plMarketStatusAuction()} starts, from the message's start.
     */
    public static final int PL_MARKET_STATUS_AUCTION_OFFSET = 22;

    /**
     * Where {@link #updatePortfolio()} starts, from the message's start.
     */
    public static final int UPDATE_PORTFOLIO_OFFSET = 24;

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
     * @return the value, or null when the protocol declares none for {@link #marketStatusNormalRaw()}
     */
    public MarketStatusNormal marketStatusNormal() {
        return MarketStatusNormal.get(marketStatusNormalRaw());
    }

    /**
     * Status of the normal market
     *
     * @return the value as it was sent
     */
    public short marketStatusNormalRaw() {
        return Codec.getShortBE(buffer, offset + MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Status of the odd lot market
     *
     * @return the value, or null when the protocol declares none for {@link #marketStatusOddlotRaw()}
     */
    public MarketStatusOddlot marketStatusOddlot() {
        return MarketStatusOddlot.get(marketStatusOddlotRaw());
    }

    /**
     * Status of the odd lot market
     *
     * @return the value as it was sent
     */
    public short marketStatusOddlotRaw() {
        return Codec.getShortBE(buffer, offset + MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Status of the spot market
     *
     * @return the value, or null when the protocol declares none for {@link #marketStatusSpotRaw()}
     */
    public MarketStatusSpot marketStatusSpot() {
        return MarketStatusSpot.get(marketStatusSpotRaw());
    }

    /**
     * Status of the spot market
     *
     * @return the value as it was sent
     */
    public short marketStatusSpotRaw() {
        return Codec.getShortBE(buffer, offset + MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Status of the auction market
     *
     * @return the value, or null when the protocol declares none for {@link #marketStatusAuctionRaw()}
     */
    public MarketStatusAuction marketStatusAuction() {
        return MarketStatusAuction.get(marketStatusAuctionRaw());
    }

    /**
     * Status of the auction market
     *
     * @return the value as it was sent
     */
    public short marketStatusAuctionRaw() {
        return Codec.getShortBE(buffer, offset + MARKET_STATUS_AUCTION_OFFSET);
    }

    /**
     * Status of the normal market
     *
     * @return the value, or null when the protocol declares none for {@link #exMarketStatusNormalRaw()}
     */
    public ExMarketStatusNormal exMarketStatusNormal() {
        return ExMarketStatusNormal.get(exMarketStatusNormalRaw());
    }

    /**
     * Status of the normal market
     *
     * @return the value as it was sent
     */
    public short exMarketStatusNormalRaw() {
        return Codec.getShortBE(buffer, offset + EX_MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Status of the odd lot market
     *
     * @return the value, or null when the protocol declares none for {@link #exMarketStatusOddlotRaw()}
     */
    public ExMarketStatusOddlot exMarketStatusOddlot() {
        return ExMarketStatusOddlot.get(exMarketStatusOddlotRaw());
    }

    /**
     * Status of the odd lot market
     *
     * @return the value as it was sent
     */
    public short exMarketStatusOddlotRaw() {
        return Codec.getShortBE(buffer, offset + EX_MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Status of the spot market
     *
     * @return the value, or null when the protocol declares none for {@link #exMarketStatusSpotRaw()}
     */
    public ExMarketStatusSpot exMarketStatusSpot() {
        return ExMarketStatusSpot.get(exMarketStatusSpotRaw());
    }

    /**
     * Status of the spot market
     *
     * @return the value as it was sent
     */
    public short exMarketStatusSpotRaw() {
        return Codec.getShortBE(buffer, offset + EX_MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Status of the auction market
     *
     * @return the value, or null when the protocol declares none for {@link #exMarketStatusAuctionRaw()}
     */
    public ExMarketStatusAuction exMarketStatusAuction() {
        return ExMarketStatusAuction.get(exMarketStatusAuctionRaw());
    }

    /**
     * Status of the auction market
     *
     * @return the value as it was sent
     */
    public short exMarketStatusAuctionRaw() {
        return Codec.getShortBE(buffer, offset + EX_MARKET_STATUS_AUCTION_OFFSET);
    }

    /**
     * Status of the normal market
     *
     * @return the value, or null when the protocol declares none for {@link #plMarketStatusNormalRaw()}
     */
    public PlMarketStatusNormal plMarketStatusNormal() {
        return PlMarketStatusNormal.get(plMarketStatusNormalRaw());
    }

    /**
     * Status of the normal market
     *
     * @return the value as it was sent
     */
    public short plMarketStatusNormalRaw() {
        return Codec.getShortBE(buffer, offset + PL_MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Status of the odd lot market
     *
     * @return the value, or null when the protocol declares none for {@link #plMarketStatusOddlotRaw()}
     */
    public PlMarketStatusOddlot plMarketStatusOddlot() {
        return PlMarketStatusOddlot.get(plMarketStatusOddlotRaw());
    }

    /**
     * Status of the odd lot market
     *
     * @return the value as it was sent
     */
    public short plMarketStatusOddlotRaw() {
        return Codec.getShortBE(buffer, offset + PL_MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Status of the spot market
     *
     * @return the value, or null when the protocol declares none for {@link #plMarketStatusSpotRaw()}
     */
    public PlMarketStatusSpot plMarketStatusSpot() {
        return PlMarketStatusSpot.get(plMarketStatusSpotRaw());
    }

    /**
     * Status of the spot market
     *
     * @return the value as it was sent
     */
    public short plMarketStatusSpotRaw() {
        return Codec.getShortBE(buffer, offset + PL_MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Status of the auction market
     *
     * @return the value, or null when the protocol declares none for {@link #plMarketStatusAuctionRaw()}
     */
    public PlMarketStatusAuction plMarketStatusAuction() {
        return PlMarketStatusAuction.get(plMarketStatusAuctionRaw());
    }

    /**
     * Status of the auction market
     *
     * @return the value as it was sent
     */
    public short plMarketStatusAuctionRaw() {
        return Codec.getShortBE(buffer, offset + PL_MARKET_STATUS_AUCTION_OFFSET);
    }

    /**
     * Whether the portfolio is to be updated
     *
     * @return the character
     */
    public char updatePortfolio() {
        return (char) (buffer.getByte(offset + UPDATE_PORTFOLIO_OFFSET) & 0xFF);
    }

    /**
     * Current market index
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
     * Competitor period
     *
     * @return the value
     */
    public short competitorPeriod() {
        return Codec.getShortBE(buffer, offset + COMPETITOR_PERIOD_OFFSET);
    }

    /**
     * Solicitor period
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
     * Snap quote time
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
    public boolean stStockEligibleIndicatorsEligibleAon() {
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
        MarketStatusNormal marketStatusNormal = marketStatusNormal();
        if (marketStatusNormal == null) {
            builder.append("marketStatusNormal=").append(marketStatusNormalRaw());
        }
        else {
            builder.append("marketStatusNormal=").append(marketStatusNormal.name());
        }
        MarketStatusOddlot marketStatusOddlot = marketStatusOddlot();
        if (marketStatusOddlot == null) {
            builder.append(", marketStatusOddlot=").append(marketStatusOddlotRaw());
        }
        else {
            builder.append(", marketStatusOddlot=").append(marketStatusOddlot.name());
        }
        MarketStatusSpot marketStatusSpot = marketStatusSpot();
        if (marketStatusSpot == null) {
            builder.append(", marketStatusSpot=").append(marketStatusSpotRaw());
        }
        else {
            builder.append(", marketStatusSpot=").append(marketStatusSpot.name());
        }
        MarketStatusAuction marketStatusAuction = marketStatusAuction();
        if (marketStatusAuction == null) {
            builder.append(", marketStatusAuction=").append(marketStatusAuctionRaw());
        }
        else {
            builder.append(", marketStatusAuction=").append(marketStatusAuction.name());
        }
        ExMarketStatusNormal exMarketStatusNormal = exMarketStatusNormal();
        if (exMarketStatusNormal == null) {
            builder.append(", exMarketStatusNormal=").append(exMarketStatusNormalRaw());
        }
        else {
            builder.append(", exMarketStatusNormal=").append(exMarketStatusNormal.name());
        }
        ExMarketStatusOddlot exMarketStatusOddlot = exMarketStatusOddlot();
        if (exMarketStatusOddlot == null) {
            builder.append(", exMarketStatusOddlot=").append(exMarketStatusOddlotRaw());
        }
        else {
            builder.append(", exMarketStatusOddlot=").append(exMarketStatusOddlot.name());
        }
        ExMarketStatusSpot exMarketStatusSpot = exMarketStatusSpot();
        if (exMarketStatusSpot == null) {
            builder.append(", exMarketStatusSpot=").append(exMarketStatusSpotRaw());
        }
        else {
            builder.append(", exMarketStatusSpot=").append(exMarketStatusSpot.name());
        }
        ExMarketStatusAuction exMarketStatusAuction = exMarketStatusAuction();
        if (exMarketStatusAuction == null) {
            builder.append(", exMarketStatusAuction=").append(exMarketStatusAuctionRaw());
        }
        else {
            builder.append(", exMarketStatusAuction=").append(exMarketStatusAuction.name());
        }
        PlMarketStatusNormal plMarketStatusNormal = plMarketStatusNormal();
        if (plMarketStatusNormal == null) {
            builder.append(", plMarketStatusNormal=").append(plMarketStatusNormalRaw());
        }
        else {
            builder.append(", plMarketStatusNormal=").append(plMarketStatusNormal.name());
        }
        PlMarketStatusOddlot plMarketStatusOddlot = plMarketStatusOddlot();
        if (plMarketStatusOddlot == null) {
            builder.append(", plMarketStatusOddlot=").append(plMarketStatusOddlotRaw());
        }
        else {
            builder.append(", plMarketStatusOddlot=").append(plMarketStatusOddlot.name());
        }
        PlMarketStatusSpot plMarketStatusSpot = plMarketStatusSpot();
        if (plMarketStatusSpot == null) {
            builder.append(", plMarketStatusSpot=").append(plMarketStatusSpotRaw());
        }
        else {
            builder.append(", plMarketStatusSpot=").append(plMarketStatusSpot.name());
        }
        PlMarketStatusAuction plMarketStatusAuction = plMarketStatusAuction();
        if (plMarketStatusAuction == null) {
            builder.append(", plMarketStatusAuction=").append(plMarketStatusAuctionRaw());
        }
        else {
            builder.append(", plMarketStatusAuction=").append(plMarketStatusAuction.name());
        }
        builder.append(", updatePortfolio=").append(updatePortfolio());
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
