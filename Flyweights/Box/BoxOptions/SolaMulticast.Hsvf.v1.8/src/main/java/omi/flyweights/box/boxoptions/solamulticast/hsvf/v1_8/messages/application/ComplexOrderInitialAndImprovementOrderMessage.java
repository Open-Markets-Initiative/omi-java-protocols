package omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.messages.application;

import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.enums.AuctionType;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.enums.DeletionType;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.enums.OrderSide;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.types.Codec;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.types.Flyweight;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.types.Message;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.types.TextView;

/**
 * Represents the ComplexOrderInitialAndImprovementOrderMessage message from the SolaMulticast protocol.
 *
 * <p>
 * Initial and Improvement Order (Complex Order) / Exposed Order (Complex Order)
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexOrderInitialAndImprovementOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Order Initial And Improvement Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #complexOrderInstrumentSymbol()} starts, from the message's start.
     */
    public static final int COMPLEX_ORDER_INSTRUMENT_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #deletionType()} starts, from the message's start.
     */
    public static final int DELETION_TYPE_OFFSET = 31;

    /**
     * Where {@link #orderSequenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_SEQUENCE_NUMBER_OFFSET = 32;

    /**
     * Where {@link #orderSide()} starts, from the message's start.
     */
    public static final int ORDER_SIDE_OFFSET = 38;

    /**
     * Where {@link #improvementPhaseSequentialNumber()} starts, from the message's start.
     */
    public static final int IMPROVEMENT_PHASE_SEQUENTIAL_NUMBER_OFFSET = 39;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 45;

    private final TextView complexOrderInstrumentSymbolView = new TextView(30, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexOrderInitialAndImprovementOrderMessage() {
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
     * Q by default
     *
     * @return the character
     */
    public char exchangeId() {
        return (char) (buffer.getByte(offset + EXCHANGE_ID_OFFSET) & 0xFF);
    }

    /**
     * Complex Order Instrument symbol. The individual legs are defined in message type JS.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexOrderInstrumentSymbol() {
        return complexOrderInstrumentSymbolView.wrap(buffer, offset + COMPLEX_ORDER_INSTRUMENT_SYMBOL_OFFSET);
    }

    /**
     * Deletion Type
     *
     * @return the value, or null when the protocol declares none for {@link #deletionTypeRaw()}
     */
    public DeletionType deletionType() {
        return DeletionType.get(deletionTypeRaw());
    }

    /**
     * Deletion Type
     *
     * @return the value as it was sent
     */
    public char deletionTypeRaw() {
        return (char) (buffer.getByte(offset + DELETION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Allocated by the Central trading engine at each valid order entry
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long orderSequenceNumber() {
        return Codec.getDigits(buffer, offset + ORDER_SEQUENCE_NUMBER_OFFSET, 6);
    }

    /**
     * The must be filled side
     *
     * @return the value, or null when the protocol declares none for {@link #orderSideRaw()}
     */
    public OrderSide orderSide() {
        return OrderSide.get(orderSideRaw());
    }

    /**
     * The must be filled side
     *
     * @return the value as it was sent
     */
    public char orderSideRaw() {
        return (char) (buffer.getByte(offset + ORDER_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the number of an Improvement Phase. Sequential number unique per Instrument and per trading day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long improvementPhaseSequentialNumber() {
        return Codec.getDigits(buffer, offset + IMPROVEMENT_PHASE_SEQUENTIAL_NUMBER_OFFSET, 6);
    }

    /**
     * Indicating the auction type
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Indicating the auction type
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("exchangeId=").append(exchangeId());
        builder.append(", complexOrderInstrumentSymbol=").append(complexOrderInstrumentSymbol());
        DeletionType deletionType = deletionType();
        if (deletionType == null) {
            builder.append(", deletionType=").append(deletionTypeRaw());
        }
        else {
            builder.append(", deletionType=").append(deletionType.name());
        }
        builder.append(", orderSequenceNumber=");
        Codec.appendText(builder, buffer, offset + ORDER_SEQUENCE_NUMBER_OFFSET, 6);
        OrderSide orderSide = orderSide();
        if (orderSide == null) {
            builder.append(", orderSide=").append(orderSideRaw());
        }
        else {
            builder.append(", orderSide=").append(orderSide.name());
        }
        builder.append(", improvementPhaseSequentialNumber=");
        Codec.appendText(builder, buffer, offset + IMPROVEMENT_PHASE_SEQUENTIAL_NUMBER_OFFSET, 6);
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
