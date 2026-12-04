package omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application;

import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.PotentialSecurityTradingEvent;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.SecurityTradingStatus;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.Codec;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.Flyweight;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.Message;

/**
 * Represents the AuctionClearingPrice message from the Eobi protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionClearingPrice extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Clearing Price";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 16;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 24;

    /**
     * The decimal places of {@link #lastQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_QTY_DECIMALS = 4;

    /**
     * Where {@link #imbalanceQty()} starts, from the message's start.
     */
    public static final int IMBALANCE_QTY_OFFSET = 32;

    /**
     * The decimal places of {@link #imbalanceQty()}: its raw integer is the value times ten to this power.
     */
    public static final int IMBALANCE_QTY_DECIMALS = 4;

    /**
     * Where {@link #securityTradingStatus()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_STATUS_OFFSET = 40;

    /**
     * Where {@link #potentialSecurityTradingEvent()} starts, from the message's start.
     */
    public static final int POTENTIAL_SECURITY_TRADING_EVENT_OFFSET = 41;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionClearingPrice() {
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
     * Matching-engine transaction time in nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Unique instrument identifier
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Last Px
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Total executed matched quantity of this match event
     *
     * @return the raw integer, the value times ten to the power of LAST_QTY_DECIMALS
     */
    public long lastQty() {
        return Codec.getLongLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * Imbalance Qty
     *
     * @return the raw integer, the value times ten to the power of IMBALANCE_QTY_DECIMALS
     */
    public long imbalanceQty() {
        return Codec.getLongLE(buffer, offset + IMBALANCE_QTY_OFFSET);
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
     * Potential Security Trading Event
     *
     * @return the value, or null when the protocol declares none for {@link #potentialSecurityTradingEventRaw()}
     */
    public PotentialSecurityTradingEvent potentialSecurityTradingEvent() {
        return PotentialSecurityTradingEvent.get(potentialSecurityTradingEventRaw());
    }

    /**
     * Potential Security Trading Event
     *
     * @return the value as it was sent
     */
    public short potentialSecurityTradingEventRaw() {
        return (short) (buffer.getByte(offset + POTENTIAL_SECURITY_TRADING_EVENT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", securityId=").append(securityId());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", imbalanceQty=").append(imbalanceQty());
        SecurityTradingStatus securityTradingStatus = securityTradingStatus();
        if (securityTradingStatus == null) {
            builder.append(", securityTradingStatus=").append(securityTradingStatusRaw());
        }
        else {
            builder.append(", securityTradingStatus=").append(securityTradingStatus.name());
        }
        PotentialSecurityTradingEvent potentialSecurityTradingEvent = potentialSecurityTradingEvent();
        if (potentialSecurityTradingEvent == null) {
            builder.append(", potentialSecurityTradingEvent=").append(potentialSecurityTradingEventRaw());
        }
        else {
            builder.append(", potentialSecurityTradingEvent=").append(potentialSecurityTradingEvent.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
