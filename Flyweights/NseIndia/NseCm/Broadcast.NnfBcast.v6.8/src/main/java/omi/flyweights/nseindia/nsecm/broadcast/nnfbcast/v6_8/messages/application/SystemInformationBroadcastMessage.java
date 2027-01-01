package omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application;

import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.Codec;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.Flyweight;
import omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.Message;

/**
 * Represents the SystemInformationBroadcastMessage message from the Broadcast protocol.
 *
 * <p>
 * Sent when any global operating parameter or the status of a market is changed
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SystemInformationBroadcastMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "System Information Broadcast Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 54;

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
     * Where {@link #callAuction1()} starts, from the message's start.
     */
    public static final int CALL_AUCTION_1_OFFSET = 8;

    /**
     * Where {@link #callAuction2()} starts, from the message's start.
     */
    public static final int CALL_AUCTION_2_OFFSET = 10;

    /**
     * Where {@link #marketIndex()} starts, from the message's start.
     */
    public static final int MARKET_INDEX_OFFSET = 12;

    /**
     * Where {@link #defaultSettlementPeriod()} starts, from the message's start.
     */
    public static final int DEFAULT_SETTLEMENT_PERIOD_OFFSET = 16;

    /**
     * Where {@link #secondDefaultSettlementPeriod()} starts, from the message's start.
     */
    public static final int SECOND_DEFAULT_SETTLEMENT_PERIOD_OFFSET = 18;

    /**
     * Where {@link #thirdDefaultSettlementPeriod()} starts, from the message's start.
     */
    public static final int THIRD_DEFAULT_SETTLEMENT_PERIOD_OFFSET = 20;

    /**
     * Where {@link #competitorPeriod()} starts, from the message's start.
     */
    public static final int COMPETITOR_PERIOD_OFFSET = 22;

    /**
     * Where {@link #solicitorPeriod()} starts, from the message's start.
     */
    public static final int SOLICITOR_PERIOD_OFFSET = 24;

    /**
     * Where {@link #warningPercent()} starts, from the message's start.
     */
    public static final int WARNING_PERCENT_OFFSET = 26;

    /**
     * Where {@link #volumeFreezePercent()} starts, from the message's start.
     */
    public static final int VOLUME_FREEZE_PERCENT_OFFSET = 28;

    /**
     * Where {@link #terminalIdleTime()} starts, from the message's start.
     */
    public static final int TERMINAL_IDLE_TIME_OFFSET = 32;

    /**
     * Where {@link #boardLotQuantity()} starts, from the message's start.
     */
    public static final int BOARD_LOT_QUANTITY_OFFSET = 34;

    /**
     * Where {@link #tickSize()} starts, from the message's start.
     */
    public static final int TICK_SIZE_OFFSET = 38;

    /**
     * Where {@link #maximumGtcDays()} starts, from the message's start.
     */
    public static final int MAXIMUM_GTC_DAYS_OFFSET = 42;

    /**
     * Where {@link #securityEligibleIndicator()} starts, from the message's start.
     */
    public static final int SECURITY_ELIGIBLE_INDICATOR_OFFSET = 44;

    /**
     * Where {@link #disclosedQuantityPercentAllowed()} starts, from the message's start.
     */
    public static final int DISCLOSED_QUANTITY_PERCENT_ALLOWED_OFFSET = 46;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SystemInformationBroadcastMessage() {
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
    public short normal() {
        return Codec.getShortBE(buffer, offset + NORMAL_OFFSET);
    }

    /**
     * Oddlot
     *
     * @return the value
     */
    public short oddlot() {
        return Codec.getShortBE(buffer, offset + ODDLOT_OFFSET);
    }

    /**
     * Spot
     *
     * @return the value
     */
    public short spot() {
        return Codec.getShortBE(buffer, offset + SPOT_OFFSET);
    }

    /**
     * Auction
     *
     * @return the value
     */
    public short auction() {
        return Codec.getShortBE(buffer, offset + AUCTION_OFFSET);
    }

    /**
     * Call auction1 market
     *
     * @return the value
     */
    public short callAuction1() {
        return Codec.getShortBE(buffer, offset + CALL_AUCTION_1_OFFSET);
    }

    /**
     * Call auction2 market
     *
     * @return the value
     */
    public short callAuction2() {
        return Codec.getShortBE(buffer, offset + CALL_AUCTION_2_OFFSET);
    }

    /**
     * This field contains the current market index
     *
     * @return the value
     */
    public int marketIndex() {
        return Codec.getIntBE(buffer, offset + MARKET_INDEX_OFFSET);
    }

    /**
     * Default Settlement Period
     *
     * @return the value
     */
    public short defaultSettlementPeriod() {
        return Codec.getShortBE(buffer, offset + DEFAULT_SETTLEMENT_PERIOD_OFFSET);
    }

    /**
     * Default Settlement Period
     *
     * @return the value
     */
    public short secondDefaultSettlementPeriod() {
        return Codec.getShortBE(buffer, offset + SECOND_DEFAULT_SETTLEMENT_PERIOD_OFFSET);
    }

    /**
     * Default Settlement Period
     *
     * @return the value
     */
    public short thirdDefaultSettlementPeriod() {
        return Codec.getShortBE(buffer, offset + THIRD_DEFAULT_SETTLEMENT_PERIOD_OFFSET);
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
     * This field contains the warning percentage
     *
     * @return the value
     */
    public short warningPercent() {
        return Codec.getShortBE(buffer, offset + WARNING_PERCENT_OFFSET);
    }

    /**
     * This field contains the volume freeze percentage
     *
     * @return the value
     */
    public short volumeFreezePercent() {
        return Codec.getShortBE(buffer, offset + VOLUME_FREEZE_PERCENT_OFFSET);
    }

    /**
     * This field contains the idle time of the TWS terminal
     *
     * @return the value
     */
    public short terminalIdleTime() {
        return Codec.getShortBE(buffer, offset + TERMINAL_IDLE_TIME_OFFSET);
    }

    /**
     * Regular lot size.
     *
     * @return the value
     */
    public int boardLotQuantity() {
        return Codec.getIntBE(buffer, offset + BOARD_LOT_QUANTITY_OFFSET);
    }

    /**
     * Tick size or minimum spread size.
     *
     * @return the value
     */
    public int tickSize() {
        return Codec.getIntBE(buffer, offset + TICK_SIZE_OFFSET);
    }

    /**
     * Maximum Gtc Days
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
    public byte securityEligibleIndicator() {
        return buffer.getByte(offset + SECURITY_ELIGIBLE_INDICATOR_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 4 of {@link #securityEligibleIndicator()}
     */
    public int securityEligibleIndicatorReserved() {
        return (int) (securityEligibleIndicator() & 0x1FL);
    }

    /**
     * Books of the security are merged
     *
     * @return bit 5 of {@link #securityEligibleIndicator()}
     */
    public boolean securityEligibleIndicatorBooksMerged() {
        return ((securityEligibleIndicator() >>> 5) & 1L) != 0L;
    }

    /**
     * Minimum Fill attribute is allowed in orders of this security
     *
     * @return bit 6 of {@link #securityEligibleIndicator()}
     */
    public boolean securityEligibleIndicatorMinimumFill() {
        return ((securityEligibleIndicator() >>> 6) & 1L) != 0L;
    }

    /**
     * All Or None attribute is allowed in orders of this security
     *
     * @return bit 7 of {@link #securityEligibleIndicator()}
     */
    public boolean securityEligibleIndicatorAon() {
        return ((securityEligibleIndicator() >>> 7) & 1L) != 0L;
    }

    /**
     * Disclosed Quantity Percent Allowed
     *
     * @return the value
     */
    public short disclosedQuantityPercentAllowed() {
        return Codec.getShortBE(buffer, offset + DISCLOSED_QUANTITY_PERCENT_ALLOWED_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("normal=").append(normal());
        builder.append(", oddlot=").append(oddlot());
        builder.append(", spot=").append(spot());
        builder.append(", auction=").append(auction());
        builder.append(", callAuction1=").append(callAuction1());
        builder.append(", callAuction2=").append(callAuction2());
        builder.append(", marketIndex=").append(marketIndex());
        builder.append(", defaultSettlementPeriod=").append(defaultSettlementPeriod());
        builder.append(", secondDefaultSettlementPeriod=").append(secondDefaultSettlementPeriod());
        builder.append(", thirdDefaultSettlementPeriod=").append(thirdDefaultSettlementPeriod());
        builder.append(", competitorPeriod=").append(competitorPeriod());
        builder.append(", solicitorPeriod=").append(solicitorPeriod());
        builder.append(", warningPercent=").append(warningPercent());
        builder.append(", volumeFreezePercent=").append(volumeFreezePercent());
        builder.append(", terminalIdleTime=").append(terminalIdleTime());
        builder.append(", boardLotQuantity=").append(boardLotQuantity());
        builder.append(", tickSize=").append(tickSize());
        builder.append(", maximumGtcDays=").append(maximumGtcDays());
        builder.append(", securityEligibleIndicator=").append(securityEligibleIndicator());
        builder.append(", disclosedQuantityPercentAllowed=").append(disclosedQuantityPercentAllowed());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
