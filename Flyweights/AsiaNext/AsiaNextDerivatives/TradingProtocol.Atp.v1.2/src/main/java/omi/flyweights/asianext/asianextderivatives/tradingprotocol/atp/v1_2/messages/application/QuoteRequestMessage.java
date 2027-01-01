package omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application;

import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums.Side;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Codec;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Flyweight;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Message;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.TextView;

/**
 * Represents the QuoteRequestMessage message from the TradingProtocol protocol.
 *
 * <p>
 * The Quote Request Message is sent to commence RFQ session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #securityIdLong()} starts, from the message's start.
     */
    public static final int SECURITY_ID_LONG_OFFSET = 0;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 8;

    /**
     * Where {@link #userTag()} starts, from the message's start.
     */
    public static final int USER_TAG_OFFSET = 9;

    /**
     * Where {@link #marketMakerCode1()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_CODE_1_OFFSET = 17;

    /**
     * Where {@link #marketMakerCode2()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_CODE_2_OFFSET = 21;

    /**
     * Where {@link #marketMakerCode3()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_CODE_3_OFFSET = 25;

    /**
     * Where {@link #marketMakerCode4()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_CODE_4_OFFSET = 29;

    /**
     * Where {@link #marketMakerCode5()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_CODE_5_OFFSET = 33;

    private final TextView marketMakerCode1View = new TextView(4, (byte) '\u0000', false, true);

    private final TextView marketMakerCode2View = new TextView(4, (byte) '\u0000', false, true);

    private final TextView marketMakerCode3View = new TextView(4, (byte) '\u0000', false, true);

    private final TextView marketMakerCode4View = new TextView(4, (byte) '\u0000', false, true);

    private final TextView marketMakerCode5View = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteRequestMessage() {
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
     * Numeric security identifier
     *
     * @return the value
     */
    public long securityIdLong() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of contracts
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * 1 = Buy Order, 2 = Sell Order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * 1 = Buy Order, 2 = Sell Order
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Free form tag assigned by trading Member
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long userTag() {
        return Codec.getLongLE(buffer, offset + USER_TAG_OFFSET);
    }

    /**
     * Market Maker code of recipient of Quote Request
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMakerCode1() {
        return marketMakerCode1View.wrap(buffer, offset + MARKET_MAKER_CODE_1_OFFSET);
    }

    /**
     * Market Maker code of recipient of Quote Request
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketMakerCode1Raw() {
        return (Codec.getIntBE(buffer, offset + MARKET_MAKER_CODE_1_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Market Maker code of recipient of Quote Request
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMakerCode2() {
        return marketMakerCode2View.wrap(buffer, offset + MARKET_MAKER_CODE_2_OFFSET);
    }

    /**
     * Market Maker code of recipient of Quote Request
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketMakerCode2Raw() {
        return (Codec.getIntBE(buffer, offset + MARKET_MAKER_CODE_2_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Market Maker code of recipient of Quote Request
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMakerCode3() {
        return marketMakerCode3View.wrap(buffer, offset + MARKET_MAKER_CODE_3_OFFSET);
    }

    /**
     * Market Maker code of recipient of Quote Request
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketMakerCode3Raw() {
        return (Codec.getIntBE(buffer, offset + MARKET_MAKER_CODE_3_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Market Maker code of recipient of Quote Request
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMakerCode4() {
        return marketMakerCode4View.wrap(buffer, offset + MARKET_MAKER_CODE_4_OFFSET);
    }

    /**
     * Market Maker code of recipient of Quote Request
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketMakerCode4Raw() {
        return (Codec.getIntBE(buffer, offset + MARKET_MAKER_CODE_4_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Market Maker code of recipient of Quote Request
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMakerCode5() {
        return marketMakerCode5View.wrap(buffer, offset + MARKET_MAKER_CODE_5_OFFSET);
    }

    /**
     * Market Maker code of recipient of Quote Request
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketMakerCode5Raw() {
        return (Codec.getIntBE(buffer, offset + MARKET_MAKER_CODE_5_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityIdLong=").append(securityIdLong());
        builder.append(", quantity=").append(quantity());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", userTag=").append(Long.toUnsignedString(userTag()));
        builder.append(", marketMakerCode1=").append(marketMakerCode1());
        builder.append(", marketMakerCode2=").append(marketMakerCode2());
        builder.append(", marketMakerCode3=").append(marketMakerCode3());
        builder.append(", marketMakerCode4=").append(marketMakerCode4());
        builder.append(", marketMakerCode5=").append(marketMakerCode5());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
