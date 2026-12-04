package omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application;

import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.BidOrdType;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.OfferOrdType;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.PotentialSecurityTradingEvent;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.Codec;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.Flyweight;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.Message;

/**
 * Represents the AuctionBbo message from the Eobi protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionBbo extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Bbo";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #bidPx()} starts, from the message's start.
     */
    public static final int BID_PX_OFFSET = 16;

    /**
     * The decimal places of {@link #bidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_DECIMALS = 8;

    /**
     * Where {@link #offerPx()} starts, from the message's start.
     */
    public static final int OFFER_PX_OFFSET = 24;

    /**
     * The decimal places of {@link #offerPx()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PX_DECIMALS = 8;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 32;

    /**
     * The decimal places of {@link #bidSize()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_SIZE_DECIMALS = 4;

    /**
     * Where {@link #offerSize()} starts, from the message's start.
     */
    public static final int OFFER_SIZE_OFFSET = 40;

    /**
     * The decimal places of {@link #offerSize()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_SIZE_DECIMALS = 4;

    /**
     * Where {@link #potentialSecurityTradingEvent()} starts, from the message's start.
     */
    public static final int POTENTIAL_SECURITY_TRADING_EVENT_OFFSET = 48;

    /**
     * Where {@link #bidOrdType()} starts, from the message's start.
     */
    public static final int BID_ORD_TYPE_OFFSET = 49;

    /**
     * Where {@link #offerOrdType()} starts, from the message's start.
     */
    public static final int OFFER_ORD_TYPE_OFFSET = 50;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionBbo() {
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
     * Bid Px
     *
     * @return the raw integer, the value times ten to the power of BID_PX_DECIMALS
     */
    public long bidPx() {
        return Codec.getLongLE(buffer, offset + BID_PX_OFFSET);
    }

    /**
     * Offer Px
     *
     * @return the raw integer, the value times ten to the power of OFFER_PX_DECIMALS
     */
    public long offerPx() {
        return Codec.getLongLE(buffer, offset + OFFER_PX_OFFSET);
    }

    /**
     * Bid Size
     *
     * @return the raw integer, the value times ten to the power of BID_SIZE_DECIMALS
     */
    public long bidSize() {
        return Codec.getLongLE(buffer, offset + BID_SIZE_OFFSET);
    }

    /**
     * Offer Size
     *
     * @return the raw integer, the value times ten to the power of OFFER_SIZE_DECIMALS
     */
    public long offerSize() {
        return Codec.getLongLE(buffer, offset + OFFER_SIZE_OFFSET);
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

    /**
     * Bid Ord Type
     *
     * @return the value, or null when the protocol declares none for {@link #bidOrdTypeRaw()}
     */
    public BidOrdType bidOrdType() {
        return BidOrdType.get(bidOrdTypeRaw());
    }

    /**
     * Bid Ord Type
     *
     * @return the value as it was sent
     */
    public short bidOrdTypeRaw() {
        return (short) (buffer.getByte(offset + BID_ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Offer Ord Type
     *
     * @return the value, or null when the protocol declares none for {@link #offerOrdTypeRaw()}
     */
    public OfferOrdType offerOrdType() {
        return OfferOrdType.get(offerOrdTypeRaw());
    }

    /**
     * Offer Ord Type
     *
     * @return the value as it was sent
     */
    public short offerOrdTypeRaw() {
        return (short) (buffer.getByte(offset + OFFER_ORD_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", securityId=").append(securityId());
        builder.append(", bidPx=").append(bidPx());
        builder.append(", offerPx=").append(offerPx());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", offerSize=").append(offerSize());
        PotentialSecurityTradingEvent potentialSecurityTradingEvent = potentialSecurityTradingEvent();
        if (potentialSecurityTradingEvent == null) {
            builder.append(", potentialSecurityTradingEvent=").append(potentialSecurityTradingEventRaw());
        }
        else {
            builder.append(", potentialSecurityTradingEvent=").append(potentialSecurityTradingEvent.name());
        }
        BidOrdType bidOrdType = bidOrdType();
        if (bidOrdType == null) {
            builder.append(", bidOrdType=").append(bidOrdTypeRaw());
        }
        else {
            builder.append(", bidOrdType=").append(bidOrdType.name());
        }
        OfferOrdType offerOrdType = offerOrdType();
        if (offerOrdType == null) {
            builder.append(", offerOrdType=").append(offerOrdTypeRaw());
        }
        else {
            builder.append(", offerOrdType=").append(offerOrdType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
