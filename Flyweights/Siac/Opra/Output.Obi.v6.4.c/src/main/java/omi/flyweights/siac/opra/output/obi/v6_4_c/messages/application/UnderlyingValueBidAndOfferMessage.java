package omi.flyweights.siac.opra.output.obi.v6_4_c.messages.application;

import omi.flyweights.siac.opra.output.obi.v6_4_c.enums.IndexValueDenominatorCode;
import omi.flyweights.siac.opra.output.obi.v6_4_c.types.Codec;
import omi.flyweights.siac.opra.output.obi.v6_4_c.types.Flyweight;
import omi.flyweights.siac.opra.output.obi.v6_4_c.types.Message;
import omi.flyweights.siac.opra.output.obi.v6_4_c.types.TextView;

/**
 * Represents the UnderlyingValueBidAndOfferMessage message from the Output protocol.
 *
 * <p>
 * Underlying value bid and offer message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UnderlyingValueBidAndOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Underlying Value Bid And Offer Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #messageIndicator()} starts, from the message's start.
     */
    public static final int MESSAGE_INDICATOR_OFFSET = 0;

    /**
     * Where {@link #transactionId()} starts, from the message's start.
     */
    public static final int TRANSACTION_ID_OFFSET = 1;

    /**
     * Where {@link #participantReferenceNumber()} starts, from the message's start.
     */
    public static final int PARTICIPANT_REFERENCE_NUMBER_OFFSET = 5;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 9;

    /**
     * Where {@link #indexValueDenominatorCode()} starts, from the message's start.
     */
    public static final int INDEX_VALUE_DENOMINATOR_CODE_OFFSET = 15;

    /**
     * Where {@link #bidIndexValue()} starts, from the message's start.
     */
    public static final int BID_INDEX_VALUE_OFFSET = 16;

    /**
     * Where {@link #offerIndexValue()} starts, from the message's start.
     */
    public static final int OFFER_INDEX_VALUE_OFFSET = 20;

    private final TextView securitySymbolView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UnderlyingValueBidAndOfferMessage() {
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
     * Message identifier
     *
     * @return the character
     */
    public char messageIndicator() {
        return (char) (buffer.getByte(offset + MESSAGE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Reserved for Internal Use only
     *
     * @return the value
     */
    public long transactionId() {
        return Codec.getIntBE(buffer, offset + TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The PRN is for optional use by the Participant
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getIntBE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies the unique symbol assigned to the underlying security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Identifies the unique symbol assigned to the underlying security.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * The Index Value Denominator Code field indicates the position of the floating decimal point within either the Index Value, Bid Index Value, or Offer Index Value fields.
     *
     * @return the value, or null when the protocol declares none for {@link #indexValueDenominatorCodeRaw()}
     */
    public IndexValueDenominatorCode indexValueDenominatorCode() {
        return IndexValueDenominatorCode.get(indexValueDenominatorCodeRaw());
    }

    /**
     * The Index Value Denominator Code field indicates the position of the floating decimal point within either the Index Value, Bid Index Value, or Offer Index Value fields.
     *
     * @return the value as it was sent
     */
    public char indexValueDenominatorCodeRaw() {
        return (char) (buffer.getByte(offset + INDEX_VALUE_DENOMINATOR_CODE_OFFSET) & 0xFF);
    }

    /**
     * The Bid Index Value represents the value of the index’s calculation formula using the current bid values of the component securities.
     *
     * @return the value
     */
    public int bidIndexValue() {
        return Codec.getIntBE(buffer, offset + BID_INDEX_VALUE_OFFSET);
    }

    /**
     * The Offer Index Value represents the value of the index’s calculation formula using the current Offer values of the component securities.
     *
     * @return the value
     */
    public int offerIndexValue() {
        return Codec.getIntBE(buffer, offset + OFFER_INDEX_VALUE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageIndicator=").append(messageIndicator());
        builder.append(", transactionId=").append(transactionId());
        builder.append(", participantReferenceNumber=").append(participantReferenceNumber());
        builder.append(", securitySymbol=").append(securitySymbol());
        IndexValueDenominatorCode indexValueDenominatorCode = indexValueDenominatorCode();
        if (indexValueDenominatorCode == null) {
            builder.append(", indexValueDenominatorCode=").append(indexValueDenominatorCodeRaw());
        }
        else {
            builder.append(", indexValueDenominatorCode=").append(indexValueDenominatorCode.name());
        }
        builder.append(", bidIndexValue=").append(bidIndexValue());
        builder.append(", offerIndexValue=").append(offerIndexValue());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
