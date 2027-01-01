package omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.messages.application;

import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.AuctionSide;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.AuctionType;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.DebitOrCredit;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Message;

/**
 * Represents the ComplexAuctionNotificationMessage message from the Orders protocol.
 *
 * <p>
 * When a Complex Order Live Auction (COLA) or PIXL/Solicitation auction starts for a strategy of an underlying, a COLA/PIXL/Solicitation notification message containing the auction information will be sent.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexAuctionNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Auction Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 0;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 4;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 8;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 12;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #auctionSide()} starts, from the message's start.
     */
    public static final int AUCTION_SIDE_OFFSET = 21;

    /**
     * Where {@link #debitOrCredit()} starts, from the message's start.
     */
    public static final int DEBIT_OR_CREDIT_OFFSET = 22;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 23;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexAuctionNotificationMessage() {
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
     * Seconds portion of the timestamp
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * PHLX Strategy ID assigned daily, valid while there are any open complex orders for the day
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntBE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Uniquely identifies the Auction for the trading day. Presently the Auction ID will be zero for non-PIXL auctions.
     *
     * @return the value
     */
    public long auctionId() {
        return Codec.getIntBE(buffer, offset + AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of Auction:
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Type of Auction:
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price at which auction is started. For PIXL auctions, price is zero. The price at which an exposed order is available for execution.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the side of the auction:
     *
     * @return the value, or null when the protocol declares none for {@link #auctionSideRaw()}
     */
    public AuctionSide auctionSide() {
        return AuctionSide.get(auctionSideRaw());
    }

    /**
     * Indicates the side of the auction:
     *
     * @return the value as it was sent
     */
    public char auctionSideRaw() {
        return (char) (buffer.getByte(offset + AUCTION_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Price Debit or Credit value
     *
     * @return the value, or null when the protocol declares none for {@link #debitOrCreditRaw()}
     */
    public DebitOrCredit debitOrCredit() {
        return DebitOrCredit.get(debitOrCreditRaw());
    }

    /**
     * Price Debit or Credit value
     *
     * @return the value as it was sent
     */
    public char debitOrCreditRaw() {
        return (char) (buffer.getByte(offset + DEBIT_OR_CREDIT_OFFSET) & 0xFF);
    }

    /**
     * Total volume available in COLA/PIXL/Solicitation. This field will be 0 under certain conditions for COLA when the strategy is opening.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", strategyId=").append(strategyId());
        builder.append(", auctionId=").append(auctionId());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", price=").append(price());
        AuctionSide auctionSide = auctionSide();
        if (auctionSide == null) {
            builder.append(", auctionSide=").append(auctionSideRaw());
        }
        else {
            builder.append(", auctionSide=").append(auctionSide.name());
        }
        DebitOrCredit debitOrCredit = debitOrCredit();
        if (debitOrCredit == null) {
            builder.append(", debitOrCredit=").append(debitOrCreditRaw());
        }
        else {
            builder.append(", debitOrCredit=").append(debitOrCredit.name());
        }
        builder.append(", volume=").append(volume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
