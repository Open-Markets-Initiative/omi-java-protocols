package omi.flyweights.siac.cts.output.cta.v2_10.messages.application;

import omi.flyweights.siac.cts.output.cta.v2_10.enums.InitiatingParticipantId;
import omi.flyweights.siac.cts.output.cta.v2_10.enums.InstrumentType;
import omi.flyweights.siac.cts.output.cta.v2_10.enums.ParticipantId;
import omi.flyweights.siac.cts.output.cta.v2_10.enums.Tick;
import omi.flyweights.siac.cts.output.cta.v2_10.types.Codec;
import omi.flyweights.siac.cts.output.cta.v2_10.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v2_10.types.Message;
import omi.flyweights.siac.cts.output.cta.v2_10.types.TextView;

/**
 * Represents the FractionalParticipantEndOfDaySummaryMessage message from the Output protocol.
 *
 * <p>
 * The Participant End of Day Summary messages are transmitted shortly before the ‘Goodnight’ messages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalParticipantEndOfDaySummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Participant End Of Day Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 80;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 0;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 1;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 5;

    /**
     * Where {@link #messageId()} starts, from the message's start.
     */
    public static final int MESSAGE_ID_OFFSET = 9;

    /**
     * Where {@link #transactionId()} starts, from the message's start.
     */
    public static final int TRANSACTION_ID_OFFSET = 10;

    /**
     * Where {@link #participantReferenceNumber()} starts, from the message's start.
     */
    public static final int PARTICIPANT_REFERENCE_NUMBER_OFFSET = 14;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 22;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 33;

    /**
     * Where {@link #initiatingParticipantId()} starts, from the message's start.
     */
    public static final int INITIATING_PARTICIPANT_ID_OFFSET = 34;

    /**
     * Where {@link #previousClosePriceDate()} starts, from the message's start.
     */
    public static final int PREVIOUS_CLOSE_PRICE_DATE_OFFSET = 35;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 39;

    /**
     * The decimal places of {@link #lastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 47;

    /**
     * The decimal places of {@link #highPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 55;

    /**
     * The decimal places of {@link #lowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #openPrice()} starts, from the message's start.
     */
    public static final int OPEN_PRICE_OFFSET = 63;

    /**
     * The decimal places of {@link #openPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPEN_PRICE_DECIMALS = 6;

    /**
     * Where {@link #fractionalTotalVolume()} starts, from the message's start.
     */
    public static final int FRACTIONAL_TOTAL_VOLUME_OFFSET = 71;

    /**
     * The decimal places of {@link #fractionalTotalVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int FRACTIONAL_TOTAL_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #tick()} starts, from the message's start.
     */
    public static final int TICK_OFFSET = 79;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalParticipantEndOfDaySummaryMessage() {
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
     * Participant or Processor that generated the message
     *
     * @return the value, or null when the protocol declares none for {@link #participantIdRaw()}
     */
    public ParticipantId participantId() {
        return ParticipantId.get(participantIdRaw());
    }

    /**
     * Participant or Processor that generated the message
     *
     * @return the value as it was sent
     */
    public char participantIdRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * contains the number of seconds from Epoch 1/1/1970, 00:00:00 UTC
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanosecond portion of the time
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Message ID identifies the individual message within the block beginning with number one
     *
     * @return the value
     */
    public short messageId() {
        return (short) (buffer.getByte(offset + MESSAGE_ID_OFFSET) & 0xFF);
    }

    /**
     * The Transaction Id will be populated by CQS and is Reserved for Internal Use only
     *
     * @return the value
     */
    public long transactionId() {
        return Codec.getIntBE(buffer, offset + TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Participant Reference Number is a pass-thru of the inbound Participant Reference number assigned to a transaction
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * Contains the security symbol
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
     * Participant or Processor that generated the message
     *
     * @return the value, or null when the protocol declares none for {@link #initiatingParticipantIdRaw()}
     */
    public InitiatingParticipantId initiatingParticipantId() {
        return InitiatingParticipantId.get(initiatingParticipantIdRaw());
    }

    /**
     * Participant or Processor that generated the message
     *
     * @return the value as it was sent
     */
    public char initiatingParticipantIdRaw() {
        return (char) (buffer.getByte(offset + INITIATING_PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Represents the date the security last traded
     *
     * @return the value
     */
    public long previousClosePriceDate() {
        return Codec.getIntBE(buffer, offset + PREVIOUS_CLOSE_PRICE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Last Price represents the last price for that security either on a Consolidated or an individual Participant basis at the time it is disseminated
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_DECIMALS
     */
    public long lastPrice() {
        return Codec.getLongBE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * The High Price represents the highest price paid for a security during the trading day
     *
     * @return the raw integer, the value times ten to the power of HIGH_PRICE_DECIMALS
     */
    public long highPrice() {
        return Codec.getLongBE(buffer, offset + HIGH_PRICE_OFFSET);
    }

    /**
     * The Low Price represents the lowest price paid for a security during the trading day
     *
     * @return the raw integer, the value times ten to the power of LOW_PRICE_DECIMALS
     */
    public long lowPrice() {
        return Codec.getLongBE(buffer, offset + LOW_PRICE_OFFSET);
    }

    /**
     * The Open Price represents the first qualifying price paid for a security during the trading day.
     *
     * @return the raw integer, the value times ten to the power of OPEN_PRICE_DECIMALS
     */
    public long openPrice() {
        return Codec.getLongBE(buffer, offset + OPEN_PRICE_OFFSET);
    }

    /**
     * Contains Total Volume of shares traded in a security either on a Consolidated or an individual Participant basis at the time it is disseminated
     *
     * @return the raw integer, the value times ten to the power of FRACTIONAL_TOTAL_VOLUME_DECIMALS
     */
    public long fractionalTotalVolume() {
        return Codec.getLongBE(buffer, offset + FRACTIONAL_TOTAL_VOLUME_OFFSET);
    }

    /**
     * Represents for a Participant the upward, downward or unchanged price movement in a security's trades
     *
     * @return the value, or null when the protocol declares none for {@link #tickRaw()}
     */
    public Tick tick() {
        return Tick.get(tickRaw());
    }

    /**
     * Represents for a Participant the upward, downward or unchanged price movement in a security's trades
     *
     * @return the value as it was sent
     */
    public char tickRaw() {
        return (char) (buffer.getByte(offset + TICK_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ParticipantId participantId = participantId();
        if (participantId == null) {
            builder.append("participantId=").append(participantIdRaw());
        }
        else {
            builder.append("participantId=").append(participantId.name());
        }
        builder.append(", seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", messageId=").append(messageId());
        builder.append(", transactionId=").append(transactionId());
        builder.append(", participantReferenceNumber=").append(participantReferenceNumber());
        builder.append(", securitySymbol=").append(securitySymbol());
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        InitiatingParticipantId initiatingParticipantId = initiatingParticipantId();
        if (initiatingParticipantId == null) {
            builder.append(", initiatingParticipantId=").append(initiatingParticipantIdRaw());
        }
        else {
            builder.append(", initiatingParticipantId=").append(initiatingParticipantId.name());
        }
        builder.append(", previousClosePriceDate=").append(previousClosePriceDate());
        builder.append(", lastPrice=").append(Long.toUnsignedString(lastPrice()));
        builder.append(", highPrice=").append(Long.toUnsignedString(highPrice()));
        builder.append(", lowPrice=").append(Long.toUnsignedString(lowPrice()));
        builder.append(", openPrice=").append(Long.toUnsignedString(openPrice()));
        builder.append(", fractionalTotalVolume=").append(Long.toUnsignedString(fractionalTotalVolume()));
        Tick tick = tick();
        if (tick == null) {
            builder.append(", tick=").append(tickRaw());
        }
        else {
            builder.append(", tick=").append(tick.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
