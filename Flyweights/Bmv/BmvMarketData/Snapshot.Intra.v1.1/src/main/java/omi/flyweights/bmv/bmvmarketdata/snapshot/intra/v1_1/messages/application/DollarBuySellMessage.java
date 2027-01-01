package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.TextView;

/**
 * Represents the DollarBuySellMessage message from the Snapshot protocol.
 *
 * <p>
 * Dollar Buy/Sell
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DollarBuySellMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dollar Buy Sell Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #postureDate()} starts, from the message's start.
     */
    public static final int POSTURE_DATE_OFFSET = 0;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 8;

    /**
     * Where {@link #dollarSide()} starts, from the message's start.
     */
    public static final int DOLLAR_SIDE_OFFSET = 13;

    /**
     * Where {@link #dollarBuy()} starts, from the message's start.
     */
    public static final int DOLLAR_BUY_OFFSET = 14;

    /**
     * The decimal places of {@link #dollarBuy()}: its raw integer is the value times ten to this power.
     */
    public static final int DOLLAR_BUY_DECIMALS = 8;

    /**
     * Where {@link #dollarSell()} starts, from the message's start.
     */
    public static final int DOLLAR_SELL_OFFSET = 22;

    /**
     * The decimal places of {@link #dollarSell()}: its raw integer is the value times ten to this power.
     */
    public static final int DOLLAR_SELL_DECIMALS = 8;

    /**
     * Where {@link #lastDeal()} starts, from the message's start.
     */
    public static final int LAST_DEAL_OFFSET = 30;

    /**
     * The decimal places of {@link #lastDeal()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_DEAL_DECIMALS = 8;

    private final TextView currencyView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DollarBuySellMessage() {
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
     * Posture Date
     *
     * @return the value
     */
    public long postureDate() {
        return Codec.getLongBE(buffer, offset + POSTURE_DATE_OFFSET);
    }

    /**
     * Currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned5BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Side (Document label: Side)
     *
     * @return the character
     */
    public char dollarSide() {
        return (char) (buffer.getByte(offset + DOLLAR_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Buy
     *
     * @return the raw integer, the value times ten to the power of DOLLAR_BUY_DECIMALS
     */
    public long dollarBuy() {
        return Codec.getLongBE(buffer, offset + DOLLAR_BUY_OFFSET);
    }

    /**
     * Sell
     *
     * @return the raw integer, the value times ten to the power of DOLLAR_SELL_DECIMALS
     */
    public long dollarSell() {
        return Codec.getLongBE(buffer, offset + DOLLAR_SELL_OFFSET);
    }

    /**
     * Last Deal
     *
     * @return the raw integer, the value times ten to the power of LAST_DEAL_DECIMALS
     */
    public long lastDeal() {
        return Codec.getLongBE(buffer, offset + LAST_DEAL_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("postureDate=").append(postureDate());
        builder.append(", currency=").append(currency());
        builder.append(", dollarSide=").append(dollarSide());
        builder.append(", dollarBuy=").append(dollarBuy());
        builder.append(", dollarSell=").append(dollarSell());
        builder.append(", lastDeal=").append(lastDeal());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
