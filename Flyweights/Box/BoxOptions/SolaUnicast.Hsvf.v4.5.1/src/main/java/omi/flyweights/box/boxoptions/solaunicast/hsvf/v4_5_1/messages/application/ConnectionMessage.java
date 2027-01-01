package omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.messages.application;

import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.GapControl;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.MarketSummaries;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.TypeOfMarketData;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.groups.OptionClassesRequestedEntry;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.groups.OptionClassesRequestedList;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Codec;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.DecodeException;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Flyweight;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Message;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.TextView;

/**
 * Represents the ConnectionMessage message from the SolaUnicast protocol.
 *
 * <p>
 * Connection message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ConnectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Connection Message";

    /**
     * The least length of the message in bytes, with no Option Classes Requested entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 21;

    /**
     * Where {@link #resetSequence()} starts, from the message's start.
     */
    public static final int RESET_SEQUENCE_OFFSET = 0;

    /**
     * Where {@link #systemDefault()} starts, from the message's start.
     */
    public static final int SYSTEM_DEFAULT_OFFSET = 10;

    /**
     * Where {@link #systemValue()} starts, from the message's start.
     */
    public static final int SYSTEM_VALUE_OFFSET = 11;

    /**
     * Where {@link #typeOfMarketData()} starts, from the message's start.
     */
    public static final int TYPE_OF_MARKET_DATA_OFFSET = 12;

    /**
     * Where {@link #complexOrder()} starts, from the message's start.
     */
    public static final int COMPLEX_ORDER_OFFSET = 13;

    /**
     * Where {@link #marketSummaries()} starts, from the message's start.
     */
    public static final int MARKET_SUMMARIES_OFFSET = 14;

    /**
     * Where {@link #gapControl()} starts, from the message's start.
     */
    public static final int GAP_CONTROL_OFFSET = 15;

    /**
     * Where {@link #hsvfProtocol()} starts, from the message's start.
     */
    public static final int HSVF_PROTOCOL_OFFSET = 16;

    /**
     * Where {@link #numberOfOptionClassesRequested()} starts, from the message's start.
     */
    public static final int NUMBER_OF_OPTION_CLASSES_REQUESTED_OFFSET = 18;

    /**
     * Where {@link #optionClassesRequested()} starts, from the message's start.
     */
    public static final int OPTION_CLASSES_REQUESTED_OFFSET = 21;

    private final TextView hsvfProtocolView = new TextView(2, (byte) '0', true, false);

    private final OptionClassesRequestedList optionClassesRequestedList = new OptionClassesRequestedList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ConnectionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Option Classes Requested entries as {@link #numberOfOptionClassesRequested()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     * @throws DecodeException when the count is not digits
     */
    @Override
    public int byteLength() {
        long length = OPTION_CLASSES_REQUESTED_OFFSET + optionClassesRequestedCount() * OptionClassesRequestedEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    private long optionClassesRequestedCount() {
        long count = numberOfOptionClassesRequested();
        if (count < 0) {
            throw new DecodeException("Connection Message counts its Option Classes Requested entries in characters that are not digits");
        }
        return count;
    }

    /**
     * Indicates the last message received.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long resetSequence() {
        return Codec.getDigits(buffer, offset + RESET_SEQUENCE_OFFSET, 10);
    }

    /**
     * Y
     *
     * @return the character
     */
    public char systemDefault() {
        return (char) (buffer.getByte(offset + SYSTEM_DEFAULT_OFFSET) & 0xFF);
    }

    /**
     * N
     *
     * @return the character
     */
    public char systemValue() {
        return (char) (buffer.getByte(offset + SYSTEM_VALUE_OFFSET) & 0xFF);
    }

    /**
     * Market Data Type
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfMarketDataRaw()}
     */
    public TypeOfMarketData typeOfMarketData() {
        return TypeOfMarketData.get(typeOfMarketDataRaw());
    }

    /**
     * Market Data Type
     *
     * @return the value as it was sent
     */
    public char typeOfMarketDataRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_MARKET_DATA_OFFSET) & 0xFF);
    }

    /**
     * Client wants to receive messages on option instruments
     *
     * @return the character
     */
    public char complexOrder() {
        return (char) (buffer.getByte(offset + COMPLEX_ORDER_OFFSET) & 0xFF);
    }

    /**
     * Client wants to receive the market summaries and the Instrument key messages
     *
     * @return the value, or null when the protocol declares none for {@link #marketSummariesRaw()}
     */
    public MarketSummaries marketSummaries() {
        return MarketSummaries.get(marketSummariesRaw());
    }

    /**
     * Client wants to receive the market summaries and the Instrument key messages
     *
     * @return the value as it was sent
     */
    public char marketSummariesRaw() {
        return (char) (buffer.getByte(offset + MARKET_SUMMARIES_OFFSET) & 0xFF);
    }

    /**
     * Receive GAP messages. Applicable only if 'Number of options classes requested' is greater than 000
     *
     * @return the value, or null when the protocol declares none for {@link #gapControlRaw()}
     */
    public GapControl gapControl() {
        return GapControl.get(gapControlRaw());
    }

    /**
     * Receive GAP messages. Applicable only if 'Number of options classes requested' is greater than 000
     *
     * @return the value as it was sent
     */
    public char gapControlRaw() {
        return (char) (buffer.getByte(offset + GAP_CONTROL_OFFSET) & 0xFF);
    }

    /**
     * Current HSVF Protocol version (C7)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView hsvfProtocol() {
        return hsvfProtocolView.wrap(buffer, offset + HSVF_PROTOCOL_OFFSET);
    }

    /**
     * Current HSVF Protocol version (C7)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long hsvfProtocolRaw() {
        return (Codec.getShortBE(buffer, offset + HSVF_PROTOCOL_OFFSET) & 0xFFFFL);
    }

    /**
     * 000: Client wants to receive messages on all option classes, 001 to 999: Client wants to receive messages on XXX (between 001 to 999) option classes
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfOptionClassesRequested() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_OPTION_CLASSES_REQUESTED_OFFSET, 3);
    }

    /**
     * Option classes the client asks for, none when the count is 000
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfOptionClassesRequested()} counts
     */
    public OptionClassesRequestedList optionClassesRequested() {
        return optionClassesRequestedList.wrap(buffer, offset + OPTION_CLASSES_REQUESTED_OFFSET, (int) optionClassesRequestedCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("resetSequence=");
        Codec.appendText(builder, buffer, offset + RESET_SEQUENCE_OFFSET, 10);
        builder.append(", systemDefault=").append(systemDefault());
        builder.append(", systemValue=").append(systemValue());
        TypeOfMarketData typeOfMarketData = typeOfMarketData();
        if (typeOfMarketData == null) {
            builder.append(", typeOfMarketData=").append(typeOfMarketDataRaw());
        }
        else {
            builder.append(", typeOfMarketData=").append(typeOfMarketData.name());
        }
        builder.append(", complexOrder=").append(complexOrder());
        MarketSummaries marketSummaries = marketSummaries();
        if (marketSummaries == null) {
            builder.append(", marketSummaries=").append(marketSummariesRaw());
        }
        else {
            builder.append(", marketSummaries=").append(marketSummaries.name());
        }
        GapControl gapControl = gapControl();
        if (gapControl == null) {
            builder.append(", gapControl=").append(gapControlRaw());
        }
        else {
            builder.append(", gapControl=").append(gapControl.name());
        }
        builder.append(", hsvfProtocol=").append(hsvfProtocol());
        builder.append(", numberOfOptionClassesRequested=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_OPTION_CLASSES_REQUESTED_OFFSET, 3);
        builder.append(", optionClassesRequested=[");
        OptionClassesRequestedList entries = optionClassesRequested();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
