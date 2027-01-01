package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application;

import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.Auction;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.Normal;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.Oddlot;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.Spot;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Codec;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Flyweight;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Message;

/**
 * Represents the PartialSystemInformationResponseMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as PARTIAL_SYSTEM_INFORMATION when the market status the trader sent is not current
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PartialSystemInformationResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Partial System Information Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #normal()} starts, from the message's start.
     */
    public static final int NORMAL_OFFSET = 0;

    /**
     * Where {@link #oddlot()} starts, from the message's start.
     */
    public static final int ODDLOT_OFFSET = 2;

    /**
     * Where {@link #spot()} starts, from the message's start.
     */
    public static final int SPOT_OFFSET = 4;

    /**
     * Where {@link #auction()} starts, from the message's start.
     */
    public static final int AUCTION_OFFSET = 6;

    /**
     * Where {@link #marketIndex()} starts, from the message's start.
     */
    public static final int MARKET_INDEX_OFFSET = 8;

    /**
     * Where {@link #defaultSettlementPeriodNormal()} starts, from the message's start.
     */
    public static final int DEFAULT_SETTLEMENT_PERIOD_NORMAL_OFFSET = 12;

    /**
     * Where {@link #defaultSettlementPeriodSpot()} starts, from the message's start.
     */
    public static final int DEFAULT_SETTLEMENT_PERIOD_SPOT_OFFSET = 14;

    /**
     * Where {@link #defaultSettlementPeriodAuction()} starts, from the message's start.
     */
    public static final int DEFAULT_SETTLEMENT_PERIOD_AUCTION_OFFSET = 16;

    /**
     * Where {@link #competitorPeriod()} starts, from the message's start.
     */
    public static final int COMPETITOR_PERIOD_OFFSET = 18;

    /**
     * Where {@link #solicitorPeriod()} starts, from the message's start.
     */
    public static final int SOLICITOR_PERIOD_OFFSET = 20;

    /**
     * Where {@link #warningPercent()} starts, from the message's start.
     */
    public static final int WARNING_PERCENT_OFFSET = 22;

    /**
     * Where {@link #volumeFreezePercent()} starts, from the message's start.
     */
    public static final int VOLUME_FREEZE_PERCENT_OFFSET = 24;

    /**
     * Where {@link #terminalIdleTime()} starts, from the message's start.
     */
    public static final int TERMINAL_IDLE_TIME_OFFSET = 28;

    /**
     * Where {@link #boardLotQuantity()} starts, from the message's start.
     */
    public static final int BOARD_LOT_QUANTITY_OFFSET = 30;

    /**
     * Where {@link #tickSize()} starts, from the message's start.
     */
    public static final int TICK_SIZE_OFFSET = 34;

    /**
     * The decimal places of {@link #tickSize()}: its raw integer is the value times ten to this power.
     */
    public static final int TICK_SIZE_DECIMALS = 2;

    /**
     * Where {@link #maximumGtcDays()} starts, from the message's start.
     */
    public static final int MAXIMUM_GTC_DAYS_OFFSET = 38;

    /**
     * Where {@link #securityEligibleIndicators()} starts, from the message's start.
     */
    public static final int SECURITY_ELIGIBLE_INDICATORS_OFFSET = 40;

    /**
     * Where {@link #disclosedQuantityPercentAllowed()} starts, from the message's start.
     */
    public static final int DISCLOSED_QUANTITY_PERCENT_ALLOWED_OFFSET = 42;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PartialSystemInformationResponseMessage() {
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
     * Market status of the normal market
     *
     * @return the value, or null when the protocol declares none for {@link #normalRaw()}
     */
    public Normal normal() {
        return Normal.get(normalRaw());
    }

    /**
     * Market status of the normal market
     *
     * @return the value as it was sent
     */
    public short normalRaw() {
        return Codec.getShortBE(buffer, offset + NORMAL_OFFSET);
    }

    /**
     * Market status of the odd lot market
     *
     * @return the value, or null when the protocol declares none for {@link #oddlotRaw()}
     */
    public Oddlot oddlot() {
        return Oddlot.get(oddlotRaw());
    }

    /**
     * Market status of the odd lot market
     *
     * @return the value as it was sent
     */
    public short oddlotRaw() {
        return Codec.getShortBE(buffer, offset + ODDLOT_OFFSET);
    }

    /**
     * Market status of the spot market
     *
     * @return the value, or null when the protocol declares none for {@link #spotRaw()}
     */
    public Spot spot() {
        return Spot.get(spotRaw());
    }

    /**
     * Market status of the spot market
     *
     * @return the value as it was sent
     */
    public short spotRaw() {
        return Codec.getShortBE(buffer, offset + SPOT_OFFSET);
    }

    /**
     * Market status of the auction market
     *
     * @return the value, or null when the protocol declares none for {@link #auctionRaw()}
     */
    public Auction auction() {
        return Auction.get(auctionRaw());
    }

    /**
     * Market status of the auction market
     *
     * @return the value as it was sent
     */
    public short auctionRaw() {
        return Codec.getShortBE(buffer, offset + AUCTION_OFFSET);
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
     * Default settlement period of the normal market
     *
     * @return the value
     */
    public short defaultSettlementPeriodNormal() {
        return Codec.getShortBE(buffer, offset + DEFAULT_SETTLEMENT_PERIOD_NORMAL_OFFSET);
    }

    /**
     * Default settlement period of the spot market
     *
     * @return the value
     */
    public short defaultSettlementPeriodSpot() {
        return Codec.getShortBE(buffer, offset + DEFAULT_SETTLEMENT_PERIOD_SPOT_OFFSET);
    }

    /**
     * Default settlement period of the auction market
     *
     * @return the value
     */
    public short defaultSettlementPeriodAuction() {
        return Codec.getShortBE(buffer, offset + DEFAULT_SETTLEMENT_PERIOD_AUCTION_OFFSET);
    }

    /**
     * Default competitor period for auction
     *
     * @return the value
     */
    public short competitorPeriod() {
        return Codec.getShortBE(buffer, offset + COMPETITOR_PERIOD_OFFSET);
    }

    /**
     * Default solicitor period for auction
     *
     * @return the value
     */
    public short solicitorPeriod() {
        return Codec.getShortBE(buffer, offset + SOLICITOR_PERIOD_OFFSET);
    }

    /**
     * Turnover percentage at which a warning is broadcast to all traders
     *
     * @return the value
     */
    public short warningPercent() {
        return Codec.getShortBE(buffer, offset + WARNING_PERCENT_OFFSET);
    }

    /**
     * Turnover percentage at which the broker is deactivated
     *
     * @return the value
     */
    public short volumeFreezePercent() {
        return Codec.getShortBE(buffer, offset + VOLUME_FREEZE_PERCENT_OFFSET);
    }

    /**
     * Idle time of the trader workstation
     *
     * @return the value
     */
    public short terminalIdleTime() {
        return Codec.getShortBE(buffer, offset + TERMINAL_IDLE_TIME_OFFSET);
    }

    /**
     * Board lot quantity; a regular lot order quantity must be a multiple of it
     *
     * @return the value
     */
    public int boardLotQuantity() {
        return Codec.getIntBE(buffer, offset + BOARD_LOT_QUANTITY_OFFSET);
    }

    /**
     * Tick size; order and trigger prices must be a multiple of it
     *
     * @return the raw integer, the value times ten to the power of TICK_SIZE_DECIMALS
     */
    public int tickSize() {
        return Codec.getIntBE(buffer, offset + TICK_SIZE_OFFSET);
    }

    /**
     * Maximum number of days after which a Good Till Cancelled order is cancelled
     *
     * @return the value
     */
    public short maximumGtcDays() {
        return Codec.getShortBE(buffer, offset + MAXIMUM_GTC_DAYS_OFFSET);
    }

    /**
     * Order attributes the system allows, packed into 2 bytes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short securityEligibleIndicators() {
        return Codec.getShortBE(buffer, offset + SECURITY_ELIGIBLE_INDICATORS_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 12 of {@link #securityEligibleIndicators()}
     */
    public int securityEligibleIndicatorsReserved() {
        return (int) (securityEligibleIndicators() & 0x1FFFL);
    }

    /**
     * Books merged
     *
     * @return bit 13 of {@link #securityEligibleIndicators()}
     */
    public boolean securityEligibleIndicatorsBooksMerged() {
        return ((securityEligibleIndicators() >>> 13) & 1L) != 0L;
    }

    /**
     * Orders have the minimum fill attribute set
     *
     * @return bit 14 of {@link #securityEligibleIndicators()}
     */
    public boolean securityEligibleIndicatorsMinimumFill() {
        return ((securityEligibleIndicators() >>> 14) & 1L) != 0L;
    }

    /**
     * Orders have the all or none attribute set
     *
     * @return bit 15 of {@link #securityEligibleIndicators()}
     */
    public boolean securityEligibleIndicatorsAon() {
        return ((securityEligibleIndicators() >>> 15) & 1L) != 0L;
    }

    /**
     * Disclosed quantity allowed, as a percentage of the total quantity
     *
     * @return the value
     */
    public short disclosedQuantityPercentAllowed() {
        return Codec.getShortBE(buffer, offset + DISCLOSED_QUANTITY_PERCENT_ALLOWED_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        Normal normal = normal();
        if (normal == null) {
            builder.append("normal=").append(normalRaw());
        }
        else {
            builder.append("normal=").append(normal.name());
        }
        Oddlot oddlot = oddlot();
        if (oddlot == null) {
            builder.append(", oddlot=").append(oddlotRaw());
        }
        else {
            builder.append(", oddlot=").append(oddlot.name());
        }
        Spot spot = spot();
        if (spot == null) {
            builder.append(", spot=").append(spotRaw());
        }
        else {
            builder.append(", spot=").append(spot.name());
        }
        Auction auction = auction();
        if (auction == null) {
            builder.append(", auction=").append(auctionRaw());
        }
        else {
            builder.append(", auction=").append(auction.name());
        }
        builder.append(", marketIndex=").append(marketIndex());
        builder.append(", defaultSettlementPeriodNormal=").append(defaultSettlementPeriodNormal());
        builder.append(", defaultSettlementPeriodSpot=").append(defaultSettlementPeriodSpot());
        builder.append(", defaultSettlementPeriodAuction=").append(defaultSettlementPeriodAuction());
        builder.append(", competitorPeriod=").append(competitorPeriod());
        builder.append(", solicitorPeriod=").append(solicitorPeriod());
        builder.append(", warningPercent=").append(warningPercent());
        builder.append(", volumeFreezePercent=").append(volumeFreezePercent());
        builder.append(", terminalIdleTime=").append(terminalIdleTime());
        builder.append(", boardLotQuantity=").append(boardLotQuantity());
        builder.append(", tickSize=").append(tickSize());
        builder.append(", maximumGtcDays=").append(maximumGtcDays());
        builder.append(", securityEligibleIndicators=").append(securityEligibleIndicators());
        builder.append(", disclosedQuantityPercentAllowed=").append(disclosedQuantityPercentAllowed());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
