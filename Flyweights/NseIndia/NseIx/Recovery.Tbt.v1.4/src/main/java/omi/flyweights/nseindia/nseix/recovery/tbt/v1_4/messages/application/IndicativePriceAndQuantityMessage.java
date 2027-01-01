package omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.messages.application;

import omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.enums.Identifier;
import omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.types.Codec;
import omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.types.Flyweight;
import omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.types.Message;

/**
 * Represents the IndicativePriceAndQuantityMessage message from the Recovery protocol.
 *
 * <p>
 * Indicative equilibrium price and quantity, sent for contracts with pre-open and pre-close sessions, only between the preopen or preclose and the preopen end or preclose end statuses, when the indicative price and quantity are determined or updated during order collection (section 6.6).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndicativePriceAndQuantityMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Indicative Price And Quantity Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 21;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 8;

    /**
     * Where {@link #identifier()} starts, from the message's start.
     */
    public static final int IDENTIFIER_OFFSET = 12;

    /**
     * Where {@link #indicativePrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #indicativePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICATIVE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #indicativeQuantity()} starts, from the message's start.
     */
    public static final int INDICATIVE_QUANTITY_OFFSET = 17;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndicativePriceAndQuantityMessage() {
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
     * Time in nanoseconds from 01-Jan-1980 00:00:00
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Unique Contract Identifier
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntLE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Whether the open price or the close price is being determined: 'O' Indicative open price, 'C' Indicative close price
     *
     * @return the value, or null when the protocol declares none for {@link #identifierRaw()}
     */
    public Identifier identifier() {
        return Identifier.get(identifierRaw());
    }

    /**
     * Whether the open price or the close price is being determined: 'O' Indicative open price, 'C' Indicative close price
     *
     * @return the value as it was sent
     */
    public char identifierRaw() {
        return (char) (buffer.getByte(offset + IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * Indicative open or close price, in multiples of the tick size; divided by 10000 for converting into USD
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_PRICE_DECIMALS
     */
    public int indicativePrice() {
        return Codec.getIntLE(buffer, offset + INDICATIVE_PRICE_OFFSET);
    }

    /**
     * Indicative equilibrium quantity which shall be traded at the indicative open or close price
     *
     * @return the value
     */
    public int indicativeQuantity() {
        return Codec.getIntLE(buffer, offset + INDICATIVE_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", token=").append(token());
        Identifier identifier = identifier();
        if (identifier == null) {
            builder.append(", identifier=").append(identifierRaw());
        }
        else {
            builder.append(", identifier=").append(identifier.name());
        }
        builder.append(", indicativePrice=").append(indicativePrice());
        builder.append(", indicativeQuantity=").append(indicativeQuantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
