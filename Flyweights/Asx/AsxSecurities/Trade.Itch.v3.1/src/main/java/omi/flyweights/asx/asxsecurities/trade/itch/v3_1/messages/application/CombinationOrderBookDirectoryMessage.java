package omi.flyweights.asx.asxsecurities.trade.itch.v3_1.messages.application;

import omi.flyweights.asx.asxsecurities.trade.itch.v3_1.enums.FinancialProduct;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_1.enums.LegSide;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_1.types.Codec;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_1.types.Flyweight;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_1.types.Message;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_1.types.TextView;

/**
 * Represents the CombinationOrderBookDirectoryMessage message from the Trade protocol.
 *
 * <p>
 * The Combination Order Book Directory is a specialised directory message used for combinations. It represents both standard combinations defined by ASX, and tailor-made combinations created by customers.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CombinationOrderBookDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Combination Order Book Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 260;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #longName()} starts, from the message's start.
     */
    public static final int LONG_NAME_OFFSET = 40;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 72;

    /**
     * Where {@link #financialProduct()} starts, from the message's start.
     */
    public static final int FINANCIAL_PRODUCT_OFFSET = 84;

    /**
     * Where {@link #tradingCurrency()} starts, from the message's start.
     */
    public static final int TRADING_CURRENCY_OFFSET = 85;

    /**
     * Where {@link #numberOfDecimalsInPrice()} starts, from the message's start.
     */
    public static final int NUMBER_OF_DECIMALS_IN_PRICE_OFFSET = 88;

    /**
     * Where {@link #numberOfDecimalsInNominalValue()} starts, from the message's start.
     */
    public static final int NUMBER_OF_DECIMALS_IN_NOMINAL_VALUE_OFFSET = 90;

    /**
     * Where {@link #oddLotSize()} starts, from the message's start.
     */
    public static final int ODD_LOT_SIZE_OFFSET = 92;

    /**
     * Where {@link #roundLotSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_SIZE_OFFSET = 96;

    /**
     * Where {@link #blockLotSize()} starts, from the message's start.
     */
    public static final int BLOCK_LOT_SIZE_OFFSET = 100;

    /**
     * Where {@link #nominalValue()} starts, from the message's start.
     */
    public static final int NOMINAL_VALUE_OFFSET = 104;

    /**
     * Where {@link #leg1LegSymbol()} starts, from the message's start.
     */
    public static final int LEG_1_LEG_SYMBOL_OFFSET = 112;

    /**
     * Where {@link #leg1LegSide()} starts, from the message's start.
     */
    public static final int LEG_1_LEG_SIDE_OFFSET = 144;

    /**
     * Where {@link #leg1LegRatio()} starts, from the message's start.
     */
    public static final int LEG_1_LEG_RATIO_OFFSET = 145;

    /**
     * Where {@link #leg2LegSymbol()} starts, from the message's start.
     */
    public static final int LEG_2_LEG_SYMBOL_OFFSET = 149;

    /**
     * Where {@link #leg2LegSide()} starts, from the message's start.
     */
    public static final int LEG_2_LEG_SIDE_OFFSET = 181;

    /**
     * Where {@link #leg2LegRatio()} starts, from the message's start.
     */
    public static final int LEG_2_LEG_RATIO_OFFSET = 182;

    /**
     * Where {@link #leg3LegSymbol()} starts, from the message's start.
     */
    public static final int LEG_3_LEG_SYMBOL_OFFSET = 186;

    /**
     * Where {@link #leg3LegSide()} starts, from the message's start.
     */
    public static final int LEG_3_LEG_SIDE_OFFSET = 218;

    /**
     * Where {@link #leg3LegRatio()} starts, from the message's start.
     */
    public static final int LEG_3_LEG_RATIO_OFFSET = 219;

    /**
     * Where {@link #leg4LegSymbol()} starts, from the message's start.
     */
    public static final int LEG_4_LEG_SYMBOL_OFFSET = 223;

    /**
     * Where {@link #leg4LegSide()} starts, from the message's start.
     */
    public static final int LEG_4_LEG_SIDE_OFFSET = 255;

    /**
     * Where {@link #leg4LegRatio()} starts, from the message's start.
     */
    public static final int LEG_4_LEG_RATIO_OFFSET = 256;

    private final TextView symbolView = new TextView(32, (byte) ' ', false, true);

    private final TextView longNameView = new TextView(32, (byte) ' ', false, true);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView tradingCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView leg1LegSymbolView = new TextView(32, (byte) ' ', false, true);

    private final TextView leg2LegSymbolView = new TextView(32, (byte) ' ', false, true);

    private final TextView leg3LegSymbolView = new TextView(32, (byte) ' ', false, true);

    private final TextView leg4LegSymbolView = new TextView(32, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CombinationOrderBookDirectoryMessage() {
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
     * Denotes the primary identifier of an order book (instrument).
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique instrument series name (ins_id_s in ASX Trade).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Additional instrument series information. May be blank and may not necessarily be unique across all series (long_ins_id_s in ASX Trade).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView longName() {
        return longNameView.wrap(buffer, offset + LONG_NAME_OFFSET);
    }

    /**
     * ISIN code identifying the instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Financial Product value
     *
     * @return the value, or null when the protocol declares none for {@link #financialProductRaw()}
     */
    public FinancialProduct financialProduct() {
        return FinancialProduct.get(financialProductRaw());
    }

    /**
     * Financial Product value
     *
     * @return the value as it was sent
     */
    public short financialProductRaw() {
        return (short) (buffer.getByte(offset + FINANCIAL_PRODUCT_OFFSET) & 0xFF);
    }

    /**
     * Trading currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingCurrency() {
        return tradingCurrencyView.wrap(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * Trading currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * This value defines the number of decimals used in price for this order book.
     *
     * @return the value
     */
    public int numberOfDecimalsInPrice() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * This value defines the number of decimals used in the nominal value for this order book.
     *
     * @return the value
     */
    public int numberOfDecimalsInNominalValue() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_NOMINAL_VALUE_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates the number of securities that represent an odd lot for the order book.
     *
     * @return the value
     */
    public long oddLotSize() {
        return Codec.getIntBE(buffer, offset + ODD_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the number of shares that represent a round lot for the order book.
     *
     * @return the value
     */
    public long roundLotSize() {
        return Codec.getIntBE(buffer, offset + ROUND_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the number of securities that represent a block lot for the order book.
     *
     * @return the value
     */
    public long blockLotSize() {
        return Codec.getIntBE(buffer, offset + BLOCK_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nominal value
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long nominalValue() {
        return Codec.getLongBE(buffer, offset + NOMINAL_VALUE_OFFSET);
    }

    /**
     * The unique series name of the leg
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView leg1LegSymbol() {
        return leg1LegSymbolView.wrap(buffer, offset + LEG_1_LEG_SYMBOL_OFFSET);
    }

    /**
     * Leg Side
     *
     * @return the value, or null when the protocol declares none for {@link #leg1LegSideRaw()}
     */
    public LegSide leg1LegSide() {
        return LegSide.get(leg1LegSideRaw());
    }

    /**
     * Leg Side
     *
     * @return the value as it was sent
     */
    public char leg1LegSideRaw() {
        return (char) (buffer.getByte(offset + LEG_1_LEG_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Relative numbers of contracts in comparison to other legs
     *
     * @return the value
     */
    public long leg1LegRatio() {
        return Codec.getIntBE(buffer, offset + LEG_1_LEG_RATIO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique series name of the leg
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView leg2LegSymbol() {
        return leg2LegSymbolView.wrap(buffer, offset + LEG_2_LEG_SYMBOL_OFFSET);
    }

    /**
     * Leg Side
     *
     * @return the value, or null when the protocol declares none for {@link #leg2LegSideRaw()}
     */
    public LegSide leg2LegSide() {
        return LegSide.get(leg2LegSideRaw());
    }

    /**
     * Leg Side
     *
     * @return the value as it was sent
     */
    public char leg2LegSideRaw() {
        return (char) (buffer.getByte(offset + LEG_2_LEG_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Relative numbers of contracts in comparison to other legs
     *
     * @return the value
     */
    public long leg2LegRatio() {
        return Codec.getIntBE(buffer, offset + LEG_2_LEG_RATIO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique series name of the leg
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView leg3LegSymbol() {
        return leg3LegSymbolView.wrap(buffer, offset + LEG_3_LEG_SYMBOL_OFFSET);
    }

    /**
     * Leg Side
     *
     * @return the value, or null when the protocol declares none for {@link #leg3LegSideRaw()}
     */
    public LegSide leg3LegSide() {
        return LegSide.get(leg3LegSideRaw());
    }

    /**
     * Leg Side
     *
     * @return the value as it was sent
     */
    public char leg3LegSideRaw() {
        return (char) (buffer.getByte(offset + LEG_3_LEG_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Relative numbers of contracts in comparison to other legs
     *
     * @return the value
     */
    public long leg3LegRatio() {
        return Codec.getIntBE(buffer, offset + LEG_3_LEG_RATIO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique series name of the leg
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView leg4LegSymbol() {
        return leg4LegSymbolView.wrap(buffer, offset + LEG_4_LEG_SYMBOL_OFFSET);
    }

    /**
     * Leg Side
     *
     * @return the value, or null when the protocol declares none for {@link #leg4LegSideRaw()}
     */
    public LegSide leg4LegSide() {
        return LegSide.get(leg4LegSideRaw());
    }

    /**
     * Leg Side
     *
     * @return the value as it was sent
     */
    public char leg4LegSideRaw() {
        return (char) (buffer.getByte(offset + LEG_4_LEG_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Relative numbers of contracts in comparison to other legs
     *
     * @return the value
     */
    public long leg4LegRatio() {
        return Codec.getIntBE(buffer, offset + LEG_4_LEG_RATIO_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", symbol=").append(symbol());
        builder.append(", longName=").append(longName());
        builder.append(", isin=").append(isin());
        FinancialProduct financialProduct = financialProduct();
        if (financialProduct == null) {
            builder.append(", financialProduct=").append(financialProductRaw());
        }
        else {
            builder.append(", financialProduct=").append(financialProduct.name());
        }
        builder.append(", tradingCurrency=").append(tradingCurrency());
        builder.append(", numberOfDecimalsInPrice=").append(numberOfDecimalsInPrice());
        builder.append(", numberOfDecimalsInNominalValue=").append(numberOfDecimalsInNominalValue());
        builder.append(", oddLotSize=").append(oddLotSize());
        builder.append(", roundLotSize=").append(roundLotSize());
        builder.append(", blockLotSize=").append(blockLotSize());
        builder.append(", nominalValue=").append(Long.toUnsignedString(nominalValue()));
        builder.append(", leg1LegSymbol=").append(leg1LegSymbol());
        LegSide leg1LegSide = leg1LegSide();
        if (leg1LegSide == null) {
            builder.append(", leg1LegSide=").append(leg1LegSideRaw());
        }
        else {
            builder.append(", leg1LegSide=").append(leg1LegSide.name());
        }
        builder.append(", leg1LegRatio=").append(leg1LegRatio());
        builder.append(", leg2LegSymbol=").append(leg2LegSymbol());
        LegSide leg2LegSide = leg2LegSide();
        if (leg2LegSide == null) {
            builder.append(", leg2LegSide=").append(leg2LegSideRaw());
        }
        else {
            builder.append(", leg2LegSide=").append(leg2LegSide.name());
        }
        builder.append(", leg2LegRatio=").append(leg2LegRatio());
        builder.append(", leg3LegSymbol=").append(leg3LegSymbol());
        LegSide leg3LegSide = leg3LegSide();
        if (leg3LegSide == null) {
            builder.append(", leg3LegSide=").append(leg3LegSideRaw());
        }
        else {
            builder.append(", leg3LegSide=").append(leg3LegSide.name());
        }
        builder.append(", leg3LegRatio=").append(leg3LegRatio());
        builder.append(", leg4LegSymbol=").append(leg4LegSymbol());
        LegSide leg4LegSide = leg4LegSide();
        if (leg4LegSide == null) {
            builder.append(", leg4LegSide=").append(leg4LegSideRaw());
        }
        else {
            builder.append(", leg4LegSide=").append(leg4LegSide.name());
        }
        builder.append(", leg4LegRatio=").append(leg4LegRatio());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
