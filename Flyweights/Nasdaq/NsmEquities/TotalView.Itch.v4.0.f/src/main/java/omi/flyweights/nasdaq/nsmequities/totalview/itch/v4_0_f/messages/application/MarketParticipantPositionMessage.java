package omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_0_f.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_0_f.enums.MarketMakerMode;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_0_f.enums.MarketParticipantState;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_0_f.enums.PrimaryMarketMaker;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_0_f.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_0_f.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_0_f.types.Message;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_0_f.types.TextView;

/**
 * Represents the MarketParticipantPositionMessage message from the TotalView protocol.
 *
 * <p>
 * At the start of each trading day, NASDAQ disseminates a spin of market participant position messages. Throughout the day, NASDAQ will send out this message only if NASDAQ Operations changes the status of a market participant firm in an issue.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketParticipantPositionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Participant Position Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 8;

    /**
     * Where {@link #primaryMarketMaker()} starts, from the message's start.
     */
    public static final int PRIMARY_MARKET_MAKER_OFFSET = 14;

    /**
     * Where {@link #marketMakerMode()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_MODE_OFFSET = 15;

    /**
     * Where {@link #marketParticipantState()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_STATE_OFFSET = 16;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView stockView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketParticipantPositionMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the market participant identifier for which the position message is being generated
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Denotes the market participant identifier for which the position message is being generated
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Denotes the security symbol for the issue in NASDAQ Single Book. Refer to Appendix NASDAQ Single Book stock symbol convention information.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in NASDAQ Single Book. Refer to Appendix NASDAQ Single Book stock symbol convention information.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockRaw() {
        return Codec.getUnsigned6BE(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Indicates if the market participant firm qualifies as a Primary Market Maker in accordance with NASDAQ marketplace rules
     *
     * @return the value, or null when the protocol declares none for {@link #primaryMarketMakerRaw()}
     */
    public PrimaryMarketMaker primaryMarketMaker() {
        return PrimaryMarketMaker.get(primaryMarketMakerRaw());
    }

    /**
     * Indicates if the market participant firm qualifies as a Primary Market Maker in accordance with NASDAQ marketplace rules
     *
     * @return the value as it was sent
     */
    public char primaryMarketMakerRaw() {
        return (char) (buffer.getByte(offset + PRIMARY_MARKET_MAKER_OFFSET) & 0xFF);
    }

    /**
     * Indicates the quoting participant’s registration status in relation to SEC Rules 101 and 104 of Regulation M
     *
     * @return the value, or null when the protocol declares none for {@link #marketMakerModeRaw()}
     */
    public MarketMakerMode marketMakerMode() {
        return MarketMakerMode.get(marketMakerModeRaw());
    }

    /**
     * Indicates the quoting participant’s registration status in relation to SEC Rules 101 and 104 of Regulation M
     *
     * @return the value as it was sent
     */
    public char marketMakerModeRaw() {
        return (char) (buffer.getByte(offset + MARKET_MAKER_MODE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the market participant’s current registration status in the issue
     *
     * @return the value, or null when the protocol declares none for {@link #marketParticipantStateRaw()}
     */
    public MarketParticipantState marketParticipantState() {
        return MarketParticipantState.get(marketParticipantStateRaw());
    }

    /**
     * Indicates the market participant’s current registration status in the issue
     *
     * @return the value as it was sent
     */
    public char marketParticipantStateRaw() {
        return (char) (buffer.getByte(offset + MARKET_PARTICIPANT_STATE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", mpid=").append(mpid());
        builder.append(", stock=").append(stock());
        PrimaryMarketMaker primaryMarketMaker = primaryMarketMaker();
        if (primaryMarketMaker == null) {
            builder.append(", primaryMarketMaker=").append(primaryMarketMakerRaw());
        }
        else {
            builder.append(", primaryMarketMaker=").append(primaryMarketMaker.name());
        }
        MarketMakerMode marketMakerMode = marketMakerMode();
        if (marketMakerMode == null) {
            builder.append(", marketMakerMode=").append(marketMakerModeRaw());
        }
        else {
            builder.append(", marketMakerMode=").append(marketMakerMode.name());
        }
        MarketParticipantState marketParticipantState = marketParticipantState();
        if (marketParticipantState == null) {
            builder.append(", marketParticipantState=").append(marketParticipantStateRaw());
        }
        else {
            builder.append(", marketParticipantState=").append(marketParticipantState.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
