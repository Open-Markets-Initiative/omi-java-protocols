package omi.flyweights.siac.opra.input.obi.v5_1_a.messages.application;

import omi.flyweights.siac.opra.input.obi.v5_1_a.enums.IndexValueDenominatorCode;
import omi.flyweights.siac.opra.input.obi.v5_1_a.enums.SessionIndicator;
import omi.flyweights.siac.opra.input.obi.v5_1_a.types.Codec;
import omi.flyweights.siac.opra.input.obi.v5_1_a.types.Flyweight;
import omi.flyweights.siac.opra.input.obi.v5_1_a.types.Message;
import omi.flyweights.siac.opra.input.obi.v5_1_a.types.TextView;

/**
 * Represents the UnderlyingValueBidAndOfferMessage message from the Input protocol.
 *
 * <p>
 * Underlying Value Bid and Offer message containing the Last Sale Bid Offer Index Value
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
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #sessionIndicator()} starts, from the message's start.
     */
    public static final int SESSION_INDICATOR_OFFSET = 0;

    /**
     * Where {@link #participantReferenceNumber()} starts, from the message's start.
     */
    public static final int PARTICIPANT_REFERENCE_NUMBER_OFFSET = 1;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 5;

    /**
     * Where {@link #indexValueDenominatorCode()} starts, from the message's start.
     */
    public static final int INDEX_VALUE_DENOMINATOR_CODE_OFFSET = 11;

    /**
     * Where {@link #bidIndexValue()} starts, from the message's start.
     */
    public static final int BID_INDEX_VALUE_OFFSET = 12;

    /**
     * Where {@link #offerIndexValue()} starts, from the message's start.
     */
    public static final int OFFER_INDEX_VALUE_OFFSET = 16;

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
     * Session Indicator value on messages from Participant to OPRA. 0x00 for regular trading session, 0x01 to 0x05 for Pre-Market trading session (Global Trading Hours).
     *
     * @return the value, or null when the protocol declares none for {@link #sessionIndicatorRaw()}
     */
    public SessionIndicator sessionIndicator() {
        return SessionIndicator.get(sessionIndicatorRaw());
    }

    /**
     * Session Indicator value on messages from Participant to OPRA. 0x00 for regular trading session, 0x01 to 0x05 for Pre-Market trading session (Global Trading Hours).
     *
     * @return the value as it was sent
     */
    public short sessionIndicatorRaw() {
        return (short) (buffer.getByte(offset + SESSION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Optional reference number for use by the Participant. Does not need to be unique on a per security basis.
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getIntBE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The security symbol is used for Equity and Index options. It identifies the unique symbol assigned to the underlying security. Left justified, space filled.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * The security symbol is used for Equity and Index options. It identifies the unique symbol assigned to the underlying security. Left justified, space filled.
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
     * Indicates the position of the floating decimal point within the Index Value field.
     *
     * @return the value, or null when the protocol declares none for {@link #indexValueDenominatorCodeRaw()}
     */
    public IndexValueDenominatorCode indexValueDenominatorCode() {
        return IndexValueDenominatorCode.get(indexValueDenominatorCodeRaw());
    }

    /**
     * Indicates the position of the floating decimal point within the Index Value field.
     *
     * @return the value as it was sent
     */
    public char indexValueDenominatorCodeRaw() {
        return (char) (buffer.getByte(offset + INDEX_VALUE_DENOMINATOR_CODE_OFFSET) & 0xFF);
    }

    /**
     * Index value using current bid values of component securities.
     *
     * @return the value
     */
    public int bidIndexValue() {
        return Codec.getIntBE(buffer, offset + BID_INDEX_VALUE_OFFSET);
    }

    /**
     * Index value using current offer values of component securities.
     *
     * @return the value
     */
    public int offerIndexValue() {
        return Codec.getIntBE(buffer, offset + OFFER_INDEX_VALUE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        SessionIndicator sessionIndicator = sessionIndicator();
        if (sessionIndicator == null) {
            builder.append("sessionIndicator=").append(sessionIndicatorRaw());
        }
        else {
            builder.append("sessionIndicator=").append(sessionIndicator.name());
        }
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
