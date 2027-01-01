package omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.enums.Indicator;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.types.TextView;

/**
 * Represents the ConsolidatedExecutionOfOrdersMessage message from the Product27 protocol.
 *
 * <p>
 * The message is published when there is a term matching or closing in the electronic system of the BMV or BIVA.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ConsolidatedExecutionOfOrdersMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Consolidated Execution Of Orders Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 4;

    /**
     * Where {@link #date()} starts, from the message's start.
     */
    public static final int DATE_OFFSET = 5;

    /**
     * Where {@link #consecutiveNumber()} starts, from the message's start.
     */
    public static final int CONSECUTIVE_NUMBER_OFFSET = 13;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 21;

    /**
     * Where {@link #consecutiveNumberOfTheTrade()} starts, from the message's start.
     */
    public static final int CONSECUTIVE_NUMBER_OF_THE_TRADE_OFFSET = 29;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 37;

    /**
     * The decimal places of {@link #executionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_PRICE_DECIMALS = 8;

    /**
     * Where {@link #indicator()} starts, from the message's start.
     */
    public static final int INDICATOR_OFFSET = 45;

    /**
     * Where {@link #setsPrice()} starts, from the message's start.
     */
    public static final int SETS_PRICE_OFFSET = 46;

    /**
     * Where {@link #participant()} starts, from the message's start.
     */
    public static final int PARTICIPANT_OFFSET = 47;

    private final TextView participantView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ConsolidatedExecutionOfOrdersMessage() {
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
     * Sole code throughout the life on the instrument
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * M-BMV
     *
     * @return the value, or null when the protocol declares none for {@link #originRaw()}
     */
    public Origin origin() {
        return Origin.get(originRaw());
    }

    /**
     * M-BMV
     *
     * @return the value as it was sent
     */
    public char originRaw() {
        return (char) (buffer.getByte(offset + ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * Date when the order was registered
     *
     * @return the value
     */
    public long date() {
        return Codec.getLongBE(buffer, offset + DATE_OFFSET);
    }

    /**
     * Consecutive Number Assigned to the order when it is recorded
     *
     * @return the value
     */
    public long consecutiveNumber() {
        return Codec.getLongBE(buffer, offset + CONSECUTIVE_NUMBER_OFFSET);
    }

    /**
     * Maximum volume to be traded
     *
     * @return the value
     */
    public long volume() {
        return Codec.getLongBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Numbering stamp per instrument
     *
     * @return the value
     */
    public long consecutiveNumberOfTheTrade() {
        return Codec.getLongBE(buffer, offset + CONSECUTIVE_NUMBER_OF_THE_TRADE_OFFSET);
    }

    /**
     * Price with which the trade was made.
     *
     * @return the raw integer, the value times ten to the power of EXECUTION_PRICE_DECIMALS
     */
    public long executionPrice() {
        return Codec.getLongBE(buffer, offset + EXECUTION_PRICE_OFFSET);
    }

    /**
     * Denotes if the execution must be reflected for the volume calculations: "N" – No, "Y" – Yes In the case of the BMV this field does not apply and will be sent blank.
     *
     * @return the value, or null when the protocol declares none for {@link #indicatorRaw()}
     */
    public Indicator indicator() {
        return Indicator.get(indicatorRaw());
    }

    /**
     * Denotes if the execution must be reflected for the volume calculations: "N" – No, "Y" – Yes In the case of the BMV this field does not apply and will be sent blank.
     *
     * @return the value as it was sent
     */
    public char indicatorRaw() {
        return (char) (buffer.getByte(offset + INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * If the Value is 1, it will be construed as true, in any other case it will be false.
     *
     * @return the character
     */
    public char setsPrice() {
        return (char) (buffer.getByte(offset + SETS_PRICE_OFFSET) & 0xFF);
    }

    /**
     * Short key of the aggressive Brokerage House (only when the order comes from BIVA)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participant() {
        return participantView.wrap(buffer, offset + PARTICIPANT_OFFSET);
    }

    /**
     * Short key of the aggressive Brokerage House (only when the order comes from BIVA)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTICIPANT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        Origin origin = origin();
        if (origin == null) {
            builder.append(", origin=").append(originRaw());
        }
        else {
            builder.append(", origin=").append(origin.name());
        }
        builder.append(", date=").append(date());
        builder.append(", consecutiveNumber=").append(consecutiveNumber());
        builder.append(", volume=").append(volume());
        builder.append(", consecutiveNumberOfTheTrade=").append(consecutiveNumberOfTheTrade());
        builder.append(", executionPrice=").append(executionPrice());
        Indicator indicator = indicator();
        if (indicator == null) {
            builder.append(", indicator=").append(indicatorRaw());
        }
        else {
            builder.append(", indicator=").append(indicator.name());
        }
        builder.append(", setsPrice=").append(setsPrice());
        builder.append(", participant=").append(participant());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
