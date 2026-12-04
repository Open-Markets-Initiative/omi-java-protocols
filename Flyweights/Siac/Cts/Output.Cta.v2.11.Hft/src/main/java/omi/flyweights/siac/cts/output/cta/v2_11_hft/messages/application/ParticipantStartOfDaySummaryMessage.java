package omi.flyweights.siac.cts.output.cta.v2_11_hft.messages.application;

import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.InstrumentType;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Codec;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Message;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.TextView;

/**
 * Represents the ParticipantStartOfDaySummaryMessage message from the Output protocol.
 *
 * <p>
 * Provides, by security, Participant previous close price and previous close price date information for CTA eligible Equity, Local Issues and Bonds
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ParticipantStartOfDaySummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Participant Start Of Day Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 11;

    /**
     * Where {@link #payloadParticipantId()} starts, from the message's start.
     */
    public static final int PAYLOAD_PARTICIPANT_ID_OFFSET = 12;

    /**
     * Where {@link #previousClosePriceDate()} starts, from the message's start.
     */
    public static final int PREVIOUS_CLOSE_PRICE_DATE_OFFSET = 13;

    /**
     * Where {@link #previousClosePrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_CLOSE_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #previousClosePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_CLOSE_PRICE_DECIMALS = 6;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ParticipantStartOfDaySummaryMessage() {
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
     * Identifies the Security Symbol. Left justified, space-filled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Identifies the instrument type relevant to the trade
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Identifies the instrument type relevant to the trade
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Participant ID carried in the message payload (distinct from the message-header Participant ID).
     *
     * @return the character
     */
    public char payloadParticipantId() {
        return (char) (buffer.getByte(offset + PAYLOAD_PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Represents the date the security last traded. Represented in seconds since Epoch
     *
     * @return the value
     */
    public long previousClosePriceDate() {
        return Codec.getIntBE(buffer, offset + PREVIOUS_CLOSE_PRICE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Represents the last qualifying price paid for a security during the trading day. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_CLOSE_PRICE_DECIMALS
     */
    public long previousClosePrice() {
        return Codec.getLongBE(buffer, offset + PREVIOUS_CLOSE_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securitySymbol=").append(securitySymbol());
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        builder.append(", payloadParticipantId=").append(payloadParticipantId());
        builder.append(", previousClosePriceDate=").append(previousClosePriceDate());
        builder.append(", previousClosePrice=").append(Long.toUnsignedString(previousClosePrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
