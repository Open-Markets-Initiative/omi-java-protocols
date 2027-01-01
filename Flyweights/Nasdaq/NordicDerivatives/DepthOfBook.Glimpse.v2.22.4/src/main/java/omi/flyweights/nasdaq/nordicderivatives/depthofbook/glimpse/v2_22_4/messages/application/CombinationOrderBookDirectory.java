package omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.application;

import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.enums.FinancialProduct;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.enums.Leg1Side;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.enums.Leg2Side;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.enums.Leg3Side;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.enums.Leg4Side;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.Codec;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.Flyweight;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.Message;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.TextView;

/**
 * Represents the CombinationOrderBookDirectory message from the DepthOfBook protocol.
 *
 * <p>
 * Specialized directory message used when Combination order books are traded in the marketplace. It represents both standard combinations defined by the exchange and tailor-made combinations created by members. Intra-day transmissions may occur when new combination order books are added, typically for tailor-made combinations
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CombinationOrderBookDirectory extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Combination Order Book Directory";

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
     * Where {@link #leg1Symbol()} starts, from the message's start.
     */
    public static final int LEG_1_SYMBOL_OFFSET = 112;

    /**
     * Where {@link #leg1Side()} starts, from the message's start.
     */
    public static final int LEG_1_SIDE_OFFSET = 144;

    /**
     * Where {@link #leg1Ratio()} starts, from the message's start.
     */
    public static final int LEG_1_RATIO_OFFSET = 145;

    /**
     * Where {@link #leg2Symbol()} starts, from the message's start.
     */
    public static final int LEG_2_SYMBOL_OFFSET = 149;

    /**
     * Where {@link #leg2Side()} starts, from the message's start.
     */
    public static final int LEG_2_SIDE_OFFSET = 181;

    /**
     * Where {@link #leg2Ratio()} starts, from the message's start.
     */
    public static final int LEG_2_RATIO_OFFSET = 182;

    /**
     * Where {@link #leg3Symbol()} starts, from the message's start.
     */
    public static final int LEG_3_SYMBOL_OFFSET = 186;

    /**
     * Where {@link #leg3Side()} starts, from the message's start.
     */
    public static final int LEG_3_SIDE_OFFSET = 218;

    /**
     * Where {@link #leg3Ratio()} starts, from the message's start.
     */
    public static final int LEG_3_RATIO_OFFSET = 219;

    /**
     * Where {@link #leg4Symbol()} starts, from the message's start.
     */
    public static final int LEG_4_SYMBOL_OFFSET = 223;

    /**
     * Where {@link #leg4Side()} starts, from the message's start.
     */
    public static final int LEG_4_SIDE_OFFSET = 255;

    /**
     * Where {@link #leg4Ratio()} starts, from the message's start.
     */
    public static final int LEG_4_RATIO_OFFSET = 256;

    private final TextView symbolView = new TextView(32, (byte) ' ', false, true);

    private final TextView longNameView = new TextView(32, (byte) ' ', false, true);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView tradingCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView leg1SymbolView = new TextView(32, (byte) ' ', false, true);

    private final TextView leg2SymbolView = new TextView(32, (byte) ' ', false, true);

    private final TextView leg3SymbolView = new TextView(32, (byte) ' ', false, true);

    private final TextView leg4SymbolView = new TextView(32, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CombinationOrderBookDirectory() {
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
     * Timestamp - Nanoseconds. Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book. NOTE: Expired Order book IDs may be reused for new instruments
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Security short name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Human-readable long name of security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView longName() {
        return longNameView.wrap(buffer, offset + LONG_NAME_OFFSET);
    }

    /**
     * ISIN code identifying security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Financial product of the order book
     *
     * @return the value, or null when the protocol declares none for {@link #financialProductRaw()}
     */
    public FinancialProduct financialProduct() {
        return FinancialProduct.get(financialProductRaw());
    }

    /**
     * Financial product of the order book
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
     * This value defines the number of decimals used in price for this order book. NOTE: A value of 256 means that the instrument is traded in fractions (each fraction is 1/256)
     *
     * @return the value
     */
    public int numberOfDecimalsInPrice() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * This value defines the number of decimals in Nominal Value
     *
     * @return the value
     */
    public int numberOfDecimalsInNominalValue() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_NOMINAL_VALUE_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates the number of securities that represent an odd lot for the order book. NOTE: A value of 0 indicates that this lot type is undefined for the order book
     *
     * @return the value
     */
    public long oddLotSize() {
        return Codec.getIntBE(buffer, offset + ODD_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the quantity that represents a round lot for the issue
     *
     * @return the value
     */
    public long roundLotSize() {
        return Codec.getIntBE(buffer, offset + ROUND_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the number of securities that represents an odd lot for the order book (the document repeats the Odd Lot Size wording for this block lot field). NOTE: A value of 0 indicates that this lot type is undefined for the order book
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
     * Leg Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView leg1Symbol() {
        return leg1SymbolView.wrap(buffer, offset + LEG_1_SYMBOL_OFFSET);
    }

    /**
     * Leg side. Values: B = As Defined, C = Opposite
     *
     * @return the value, or null when the protocol declares none for {@link #leg1SideRaw()}
     */
    public Leg1Side leg1Side() {
        return Leg1Side.get(leg1SideRaw());
    }

    /**
     * Leg side. Values: B = As Defined, C = Opposite
     *
     * @return the value as it was sent
     */
    public char leg1SideRaw() {
        return (char) (buffer.getByte(offset + LEG_1_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Leg ratio
     *
     * @return the value
     */
    public long leg1Ratio() {
        return Codec.getIntBE(buffer, offset + LEG_1_RATIO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Leg Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView leg2Symbol() {
        return leg2SymbolView.wrap(buffer, offset + LEG_2_SYMBOL_OFFSET);
    }

    /**
     * Leg side. Values: B = As Defined, C = Opposite
     *
     * @return the value, or null when the protocol declares none for {@link #leg2SideRaw()}
     */
    public Leg2Side leg2Side() {
        return Leg2Side.get(leg2SideRaw());
    }

    /**
     * Leg side. Values: B = As Defined, C = Opposite
     *
     * @return the value as it was sent
     */
    public char leg2SideRaw() {
        return (char) (buffer.getByte(offset + LEG_2_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Leg ratio
     *
     * @return the value
     */
    public long leg2Ratio() {
        return Codec.getIntBE(buffer, offset + LEG_2_RATIO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Leg Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView leg3Symbol() {
        return leg3SymbolView.wrap(buffer, offset + LEG_3_SYMBOL_OFFSET);
    }

    /**
     * Leg side. Values: B = As Defined, C = Opposite
     *
     * @return the value, or null when the protocol declares none for {@link #leg3SideRaw()}
     */
    public Leg3Side leg3Side() {
        return Leg3Side.get(leg3SideRaw());
    }

    /**
     * Leg side. Values: B = As Defined, C = Opposite
     *
     * @return the value as it was sent
     */
    public char leg3SideRaw() {
        return (char) (buffer.getByte(offset + LEG_3_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Leg ratio
     *
     * @return the value
     */
    public long leg3Ratio() {
        return Codec.getIntBE(buffer, offset + LEG_3_RATIO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Leg Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView leg4Symbol() {
        return leg4SymbolView.wrap(buffer, offset + LEG_4_SYMBOL_OFFSET);
    }

    /**
     * Leg side. Values: B = As Defined, C = Opposite
     *
     * @return the value, or null when the protocol declares none for {@link #leg4SideRaw()}
     */
    public Leg4Side leg4Side() {
        return Leg4Side.get(leg4SideRaw());
    }

    /**
     * Leg side. Values: B = As Defined, C = Opposite
     *
     * @return the value as it was sent
     */
    public char leg4SideRaw() {
        return (char) (buffer.getByte(offset + LEG_4_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Leg ratio
     *
     * @return the value
     */
    public long leg4Ratio() {
        return Codec.getIntBE(buffer, offset + LEG_4_RATIO_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", leg1Symbol=").append(leg1Symbol());
        Leg1Side leg1Side = leg1Side();
        if (leg1Side == null) {
            builder.append(", leg1Side=").append(leg1SideRaw());
        }
        else {
            builder.append(", leg1Side=").append(leg1Side.name());
        }
        builder.append(", leg1Ratio=").append(leg1Ratio());
        builder.append(", leg2Symbol=").append(leg2Symbol());
        Leg2Side leg2Side = leg2Side();
        if (leg2Side == null) {
            builder.append(", leg2Side=").append(leg2SideRaw());
        }
        else {
            builder.append(", leg2Side=").append(leg2Side.name());
        }
        builder.append(", leg2Ratio=").append(leg2Ratio());
        builder.append(", leg3Symbol=").append(leg3Symbol());
        Leg3Side leg3Side = leg3Side();
        if (leg3Side == null) {
            builder.append(", leg3Side=").append(leg3SideRaw());
        }
        else {
            builder.append(", leg3Side=").append(leg3Side.name());
        }
        builder.append(", leg3Ratio=").append(leg3Ratio());
        builder.append(", leg4Symbol=").append(leg4Symbol());
        Leg4Side leg4Side = leg4Side();
        if (leg4Side == null) {
            builder.append(", leg4Side=").append(leg4SideRaw());
        }
        else {
            builder.append(", leg4Side=").append(leg4Side.name());
        }
        builder.append(", leg4Ratio=").append(leg4Ratio());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
