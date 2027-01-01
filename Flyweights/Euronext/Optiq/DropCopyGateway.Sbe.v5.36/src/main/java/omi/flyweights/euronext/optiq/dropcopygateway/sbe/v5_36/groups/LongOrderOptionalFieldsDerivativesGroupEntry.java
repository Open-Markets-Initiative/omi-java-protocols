package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.groups;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.enums.MessagePriceNotation;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Long Order Optional Fields Derivatives Group.
 *
 * <p>
 * OptionalFieldsDerivatives
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LongOrderOptionalFieldsDerivativesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #evaluatedPrice()} starts, from the entry's start.
     */
    public static final int EVALUATED_PRICE_OFFSET = 0;

    /**
     * Where {@link #messagePriceNotation()} starts, from the entry's start.
     */
    public static final int MESSAGE_PRICE_NOTATION_OFFSET = 8;

    /**
     * Where {@link #finalSymbolIndex()} starts, from the entry's start.
     */
    public static final int FINAL_SYMBOL_INDEX_OFFSET = 9;

    /**
     * Where {@link #finalExecutionId()} starts, from the entry's start.
     */
    public static final int FINAL_EXECUTION_ID_OFFSET = 13;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LongOrderOptionalFieldsDerivativesGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * evaluatedPrice
     *
     * @return the value
     */
    public long evaluatedPrice() {
        return Codec.getLongLE(buffer, offset + EVALUATED_PRICE_OFFSET);
    }

    /**
     * messagePriceNotation
     *
     * @return the value, or null when the protocol declares none for {@link #messagePriceNotationRaw()}
     */
    public MessagePriceNotation messagePriceNotation() {
        return MessagePriceNotation.get(messagePriceNotationRaw());
    }

    /**
     * messagePriceNotation
     *
     * @return the value as it was sent
     */
    public short messagePriceNotationRaw() {
        return (short) (buffer.getByte(offset + MESSAGE_PRICE_NOTATION_OFFSET) & 0xFF);
    }

    /**
     * finalSymbolIndex
     *
     * @return the value
     */
    public long finalSymbolIndex() {
        return Codec.getIntLE(buffer, offset + FINAL_SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * finalExecutionID
     *
     * @return the value
     */
    public long finalExecutionId() {
        return Codec.getIntLE(buffer, offset + FINAL_EXECUTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("evaluatedPrice=").append(evaluatedPrice());
        MessagePriceNotation messagePriceNotation = messagePriceNotation();
        if (messagePriceNotation == null) {
            builder.append(", messagePriceNotation=").append(messagePriceNotationRaw());
        }
        else {
            builder.append(", messagePriceNotation=").append(messagePriceNotation.name());
        }
        builder.append(", finalSymbolIndex=").append(finalSymbolIndex());
        builder.append(", finalExecutionId=").append(finalExecutionId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
