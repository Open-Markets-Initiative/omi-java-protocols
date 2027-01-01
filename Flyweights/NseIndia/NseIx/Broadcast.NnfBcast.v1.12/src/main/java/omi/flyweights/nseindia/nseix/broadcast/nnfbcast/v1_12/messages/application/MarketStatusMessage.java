package omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application;

import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.enums.MarketType;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Codec;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Flyweight;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Message;
import omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.types.TextView;

/**
 * Represents the MarketStatusMessage message from the Broadcast protocol.
 *
 * <p>
 * Broadcast when a market opens, closes, enters or leaves pre open or enters or leaves pre close. Transaction Code names which
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 278;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 0;

    /**
     * Where {@link #instrumentName()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NAME_OFFSET = 4;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 10;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 20;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 22;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 26;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 30;

    /**
     * Where {@link #caLevel()} starts, from the message's start.
     */
    public static final int CA_LEVEL_OFFSET = 32;

    /**
     * Where {@link #marketType()} starts, from the message's start.
     */
    public static final int MARKET_TYPE_OFFSET = 34;

    /**
     * Where {@link #stBcastDestination()} starts, from the message's start.
     */
    public static final int ST_BCAST_DESTINATION_OFFSET = 40;

    /**
     * Where {@link #broadcastMessageLength()} starts, from the message's start.
     */
    public static final int BROADCAST_MESSAGE_LENGTH_OFFSET = 42;

    /**
     * Where {@link #marketStatusBroadcastMessage()} starts, from the message's start.
     */
    public static final int MARKET_STATUS_BROADCAST_MESSAGE_OFFSET = 44;

    private final TextView instrumentNameView = new TextView(6, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(2, (byte) ' ', false, true);

    private final TextView optionTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView marketStatusBroadcastMessageView = new TextView(234, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketStatusMessage() {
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
     * Token number of the security, unique for a symbol and series
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntBE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Type of the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentName() {
        return instrumentNameView.wrap(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Type of the instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentNameRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Symbol of the security last traded
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Series of the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView series() {
        return seriesView.wrap(buffer, offset + SERIES_OFFSET);
    }

    /**
     * Series of the security
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long seriesRaw() {
        return (Codec.getShortBE(buffer, offset + SERIES_OFFSET) & 0xFFFFL);
    }

    /**
     * Last date of trading before any corporate action
     *
     * @return the value
     */
    public int expiryDate() {
        return Codec.getIntBE(buffer, offset + EXPIRY_DATE_OFFSET);
    }

    /**
     * Strike price of the contract last traded
     *
     * @return the value
     */
    public int strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Option type of the contract last traded
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionType() {
        return optionTypeView.wrap(buffer, offset + OPTION_TYPE_OFFSET);
    }

    /**
     * Option type of the contract last traded
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long optionTypeRaw() {
        return (Codec.getShortBE(buffer, offset + OPTION_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Corporate action level
     *
     * @return the value
     */
    public short caLevel() {
        return Codec.getShortBE(buffer, offset + CA_LEVEL_OFFSET);
    }

    /**
     * Type of market
     *
     * @return the value, or null when the protocol declares none for {@link #marketTypeRaw()}
     */
    public MarketType marketType() {
        return MarketType.get(marketTypeRaw());
    }

    /**
     * Type of market
     *
     * @return the value as it was sent
     */
    public short marketTypeRaw() {
        return Codec.getShortBE(buffer, offset + MARKET_TYPE_OFFSET);
    }

    /**
     * Destinations the broadcast is intended for
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short stBcastDestination() {
        return Codec.getShortBE(buffer, offset + ST_BCAST_DESTINATION_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 11 of {@link #stBcastDestination()}
     */
    public int stBcastDestinationReserved() {
        return (int) (stBcastDestination() & 0xFFFL);
    }

    /**
     * Whether the message is to be journalled
     *
     * @return bit 12 of {@link #stBcastDestination()}
     */
    public boolean stBcastDestinationJournalingRequired() {
        return ((stBcastDestination() >>> 12) & 1L) != 0L;
    }

    /**
     * Destined for Tandem
     *
     * @return bit 13 of {@link #stBcastDestination()}
     */
    public boolean stBcastDestinationTandem() {
        return ((stBcastDestination() >>> 13) & 1L) != 0L;
    }

    /**
     * Destined for the control workstation
     *
     * @return bit 14 of {@link #stBcastDestination()}
     */
    public boolean stBcastDestinationControlWorkstation() {
        return ((stBcastDestination() >>> 14) & 1L) != 0L;
    }

    /**
     * Destined for the trader workstation
     *
     * @return bit 15 of {@link #stBcastDestination()}
     */
    public boolean stBcastDestinationTraderWorkstation() {
        return ((stBcastDestination() >>> 15) & 1L) != 0L;
    }

    /**
     * Length of the broadcast message
     *
     * @return the value
     */
    public short broadcastMessageLength() {
        return Codec.getShortBE(buffer, offset + BROADCAST_MESSAGE_LENGTH_OFFSET);
    }

    /**
     * Contents of the broadcast message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketStatusBroadcastMessage() {
        return marketStatusBroadcastMessageView.wrap(buffer, offset + MARKET_STATUS_BROADCAST_MESSAGE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("token=").append(token());
        builder.append(", instrumentName=").append(instrumentName());
        builder.append(", symbol=").append(symbol());
        builder.append(", series=").append(series());
        builder.append(", expiryDate=").append(expiryDate());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", optionType=").append(optionType());
        builder.append(", caLevel=").append(caLevel());
        MarketType marketType = marketType();
        if (marketType == null) {
            builder.append(", marketType=").append(marketTypeRaw());
        }
        else {
            builder.append(", marketType=").append(marketType.name());
        }
        builder.append(", stBcastDestination=").append(stBcastDestination());
        builder.append(", broadcastMessageLength=").append(broadcastMessageLength());
        builder.append(", marketStatusBroadcastMessage=").append(marketStatusBroadcastMessage());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
