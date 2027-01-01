package omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.messages.application;

import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.InstrumentStatusMarker;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.groups.ComplexMarketDepthLevelEntry;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.groups.ComplexMarketDepthLevelList;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.Codec;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.DecodeException;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.Flyweight;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.Message;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.TextView;

/**
 * Represents the ComplexOrderMarketDepthMessage message from the SolaMulticast protocol.
 *
 * <p>
 * Complex Order Market Depth
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexOrderMarketDepthMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Order Market Depth Message";

    /**
     * The least length of the message in bytes, with no Complex Market Depth Level entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 33;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #complexOrderInstrumentSymbol()} starts, from the message's start.
     */
    public static final int COMPLEX_ORDER_INSTRUMENT_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #instrumentStatusMarker()} starts, from the message's start.
     */
    public static final int INSTRUMENT_STATUS_MARKER_OFFSET = 31;

    /**
     * Where {@link #numberOfLevels()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEVELS_OFFSET = 32;

    /**
     * Where {@link #complexMarketDepthLevel()} starts, from the message's start.
     */
    public static final int COMPLEX_MARKET_DEPTH_LEVEL_OFFSET = 33;

    private final TextView complexOrderInstrumentSymbolView = new TextView(30, (byte) ' ', false, true);

    private final ComplexMarketDepthLevelList complexMarketDepthLevelList = new ComplexMarketDepthLevelList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexOrderMarketDepthMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Complex Market Depth Level entries as {@link #numberOfLevels()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     * @throws DecodeException when the count is not digits
     */
    @Override
    public int byteLength() {
        long length = COMPLEX_MARKET_DEPTH_LEVEL_OFFSET + complexMarketDepthLevelCount() * ComplexMarketDepthLevelEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    private long complexMarketDepthLevelCount() {
        long count = numberOfLevels();
        if (count < 0) {
            throw new DecodeException("Complex Order Market Depth Message counts its Complex Market Depth Level entries in characters that are not digits");
        }
        return count;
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
     * Indicates instrument status
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentStatusMarkerRaw()}
     */
    public InstrumentStatusMarker instrumentStatusMarker() {
        return InstrumentStatusMarker.get(instrumentStatusMarkerRaw());
    }

    /**
     * Indicates instrument status
     *
     * @return the value as it was sent
     */
    public char instrumentStatusMarkerRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_STATUS_MARKER_OFFSET) & 0xFF);
    }

    /**
     * Number of level for the trading instrument
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfLevels() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_LEVELS_OFFSET, 1);
    }

    /**
     * Complex Market Depth Level
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLevels()} counts
     */
    public ComplexMarketDepthLevelList complexMarketDepthLevel() {
        return complexMarketDepthLevelList.wrap(buffer, offset + COMPLEX_MARKET_DEPTH_LEVEL_OFFSET, (int) complexMarketDepthLevelCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("exchangeId=").append(exchangeId());
        builder.append(", complexOrderInstrumentSymbol=").append(complexOrderInstrumentSymbol());
        InstrumentStatusMarker instrumentStatusMarker = instrumentStatusMarker();
        if (instrumentStatusMarker == null) {
            builder.append(", instrumentStatusMarker=").append(instrumentStatusMarkerRaw());
        }
        else {
            builder.append(", instrumentStatusMarker=").append(instrumentStatusMarker.name());
        }
        builder.append(", numberOfLevels=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_LEVELS_OFFSET, 1);
        builder.append(", complexMarketDepthLevel=[");
        ComplexMarketDepthLevelList entries = complexMarketDepthLevel();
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
