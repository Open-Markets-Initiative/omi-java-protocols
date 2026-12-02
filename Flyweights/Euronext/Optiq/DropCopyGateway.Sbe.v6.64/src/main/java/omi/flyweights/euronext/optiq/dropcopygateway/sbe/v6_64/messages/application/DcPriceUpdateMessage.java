package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.messages.application;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.enums.Emm;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.enums.ImbalanceQtySide;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.enums.PriceType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.types.Message;

/**
 * Represents the DcPriceUpdateMessage message from the DropCopyGateway protocol.
 *
 * <p>
 * DCPriceUpdateMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcPriceUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Price Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 67;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #produceTime()} starts, from the message's start.
     */
    public static final int PRODUCE_TIME_OFFSET = 4;

    /**
     * Where {@link #consumeTime()} starts, from the message's start.
     */
    public static final int CONSUME_TIME_OFFSET = 12;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 20;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 21;

    /**
     * Where {@link #eventTime()} starts, from the message's start.
     */
    public static final int EVENT_TIME_OFFSET = 29;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 37;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 38;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 42;

    /**
     * Where {@link #quantityOptional()} starts, from the message's start.
     */
    public static final int QUANTITY_OPTIONAL_OFFSET = 50;

    /**
     * Where {@link #imbalanceQty()} starts, from the message's start.
     */
    public static final int IMBALANCE_QTY_OFFSET = 58;

    /**
     * Where {@link #imbalanceQtySide()} starts, from the message's start.
     */
    public static final int IMBALANCE_QTY_SIDE_OFFSET = 66;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcPriceUpdateMessage() {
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
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * produceTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long produceTime() {
        return Codec.getLongLE(buffer, offset + PRODUCE_TIME_OFFSET);
    }

    /**
     * consumeTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long consumeTime() {
        return Codec.getLongLE(buffer, offset + CONSUME_TIME_OFFSET);
    }

    /**
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * eventId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long eventId() {
        return Codec.getLongLE(buffer, offset + EVENT_ID_OFFSET);
    }

    /**
     * eventTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long eventTime() {
        return Codec.getLongLE(buffer, offset + EVENT_TIME_OFFSET);
    }

    /**
     * priceType
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * priceType
     *
     * @return the value as it was sent
     */
    public short priceTypeRaw() {
        return (short) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * price
     *
     * @return the value
     */
    public long priceOptional() {
        return Codec.getLongLE(buffer, offset + PRICE_OPTIONAL_OFFSET);
    }

    /**
     * quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantityOptional() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OPTIONAL_OFFSET);
    }

    /**
     * imbalanceQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long imbalanceQty() {
        return Codec.getLongLE(buffer, offset + IMBALANCE_QTY_OFFSET);
    }

    /**
     * imbalanceQtySide
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceQtySideRaw()}
     */
    public ImbalanceQtySide imbalanceQtySide() {
        return ImbalanceQtySide.get(imbalanceQtySideRaw());
    }

    /**
     * imbalanceQtySide
     *
     * @return the value as it was sent
     */
    public short imbalanceQtySideRaw() {
        return (short) (buffer.getByte(offset + IMBALANCE_QTY_SIDE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", produceTime=").append(produceTime());
        builder.append(", consumeTime=").append(consumeTime());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", eventId=").append(Long.toUnsignedString(eventId()));
        builder.append(", eventTime=").append(eventTime());
        PriceType priceType = priceType();
        if (priceType == null) {
            builder.append(", priceType=").append(priceTypeRaw());
        }
        else {
            builder.append(", priceType=").append(priceType.name());
        }
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", priceOptional=").append(priceOptional());
        builder.append(", quantityOptional=").append(Long.toUnsignedString(quantityOptional()));
        builder.append(", imbalanceQty=").append(Long.toUnsignedString(imbalanceQty()));
        ImbalanceQtySide imbalanceQtySide = imbalanceQtySide();
        if (imbalanceQtySide == null) {
            builder.append(", imbalanceQtySide=").append(imbalanceQtySideRaw());
        }
        else {
            builder.append(", imbalanceQtySide=").append(imbalanceQtySide.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
