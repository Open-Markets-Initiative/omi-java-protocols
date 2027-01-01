package omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application;

import omi.flyweights.currenex.currenexforex.esp.cbp.v9.enums.Attributed;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.enums.Side;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Codec;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Flyweight;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Message;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.TextView;

/**
 * Represents the PriceMessage message from the Esp protocol.
 *
 * <p>
 * Price Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #instrumentIndex()} starts, from the message's start.
     */
    public static final int INSTRUMENT_INDEX_OFFSET = 0;

    /**
     * Where {@link #priceId()} starts, from the message's start.
     */
    public static final int PRICE_ID_OFFSET = 2;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 6;

    /**
     * Where {@link #maxAmount()} starts, from the message's start.
     */
    public static final int MAX_AMOUNT_OFFSET = 7;

    /**
     * The decimal places of {@link #maxAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_AMOUNT_DECIMALS = 2;

    /**
     * Where {@link #minAmount()} starts, from the message's start.
     */
    public static final int MIN_AMOUNT_OFFSET = 15;

    /**
     * The decimal places of {@link #minAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_AMOUNT_DECIMALS = 2;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 23;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Where {@link #attributed()} starts, from the message's start.
     */
    public static final int ATTRIBUTED_OFFSET = 27;

    /**
     * Where {@link #priceProvider()} starts, from the message's start.
     */
    public static final int PRICE_PROVIDER_OFFSET = 28;

    private final TextView priceProviderView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PriceMessage() {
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
     * Numeric identifier for currency pair identified by the instrument id
     *
     * @return the value
     */
    public short instrumentIndex() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_INDEX_OFFSET);
    }

    /**
     * Id assigned to the price, unique across all currency pairs for the scope of the session
     *
     * @return the value
     */
    public int priceId() {
        return Codec.getIntBE(buffer, offset + PRICE_ID_OFFSET);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * The maximum amount being offered at this Price
     *
     * @return the raw integer, the value times ten to the power of MAX_AMOUNT_DECIMALS
     */
    public long maxAmount() {
        return Codec.getLongBE(buffer, offset + MAX_AMOUNT_OFFSET);
    }

    /**
     * The minimum amount being offered at this Price
     *
     * @return the raw integer, the value times ten to the power of MIN_AMOUNT_DECIMALS
     */
    public long minAmount() {
        return Codec.getLongBE(buffer, offset + MIN_AMOUNT_OFFSET);
    }

    /**
     * Price rate
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Price rate
     *
     * @return the value, or null when the protocol declares none for {@link #attributedRaw()}
     */
    public Attributed attributed() {
        return Attributed.get(attributedRaw());
    }

    /**
     * Price rate
     *
     * @return the value as it was sent
     */
    public char attributedRaw() {
        return (char) (buffer.getByte(offset + ATTRIBUTED_OFFSET) & 0xFF);
    }

    /**
     * Market maker id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceProvider() {
        return priceProviderView.wrap(buffer, offset + PRICE_PROVIDER_OFFSET);
    }

    /**
     * Market maker id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceProviderRaw() {
        return (Codec.getIntBE(buffer, offset + PRICE_PROVIDER_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentIndex=").append(instrumentIndex());
        builder.append(", priceId=").append(priceId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", maxAmount=").append(maxAmount());
        builder.append(", minAmount=").append(minAmount());
        builder.append(", price=").append(price());
        Attributed attributed = attributed();
        if (attributed == null) {
            builder.append(", attributed=").append(attributedRaw());
        }
        else {
            builder.append(", attributed=").append(attributed.name());
        }
        builder.append(", priceProvider=").append(priceProvider());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
