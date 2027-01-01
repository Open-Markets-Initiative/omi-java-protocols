package omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.messages.application;

import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums.SaleCondition1;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums.SaleCondition2;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums.SaleCondition3;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums.SaleCondition4;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.types.Codec;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.types.Flyweight;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.types.Message;

/**
 * Represents the TradeCancelMessage message from the MemoirLastSaleSequenced protocol.
 *
 * <p>
 * The exchange busted an execution found to be clearly erroneous; a broken trade cannot be reinstated
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 10;

    /**
     * Where {@link #tradeQty()} starts, from the message's start.
     */
    public static final int TRADE_QTY_OFFSET = 18;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #lastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #saleCondition1()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_1_OFFSET = 30;

    /**
     * Where {@link #saleCondition2()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_2_OFFSET = 31;

    /**
     * Where {@link #saleCondition3()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_3_OFFSET = 32;

    /**
     * Where {@link #saleCondition4()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_4_OFFSET = 33;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCancelMessage() {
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
     * The timestamp when the event occurred, nanoseconds since the unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * An instrument code uniquely identifying the security from the Instrument Directory
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * The unique identifier of the execution message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * The quantity of the trade
     *
     * @return the value
     */
    public long tradeQty() {
        return Codec.getIntBE(buffer, offset + TRADE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price of the trade being cancelled, a signed mantissa scaled by a constant exponent of -6
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_DECIMALS
     */
    public long lastPrice() {
        return Codec.getLongBE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * The sale condition code level 1, Settlement Type, as transmitted by the Utp and Cts
     *
     * @return the value, or null when the protocol declares none for {@link #saleCondition1Raw()}
     */
    public SaleCondition1 saleCondition1() {
        return SaleCondition1.get(saleCondition1Raw());
    }

    /**
     * The sale condition code level 1, Settlement Type, as transmitted by the Utp and Cts
     *
     * @return the value as it was sent
     */
    public char saleCondition1Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_1_OFFSET) & 0xFF);
    }

    /**
     * The sale condition code level 2, Trade Through Exemption Type, the exemption rule that allowed a trade through
     *
     * @return the value, or null when the protocol declares none for {@link #saleCondition2Raw()}
     */
    public SaleCondition2 saleCondition2() {
        return SaleCondition2.get(saleCondition2Raw());
    }

    /**
     * The sale condition code level 2, Trade Through Exemption Type, the exemption rule that allowed a trade through
     *
     * @return the value as it was sent
     */
    public char saleCondition2Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_2_OFFSET) & 0xFF);
    }

    /**
     * The sale condition code level 3, Extended Hours Type, the extended trading hour sale condition from the Cts
     *
     * @return the value, or null when the protocol declares none for {@link #saleCondition3Raw()}
     */
    public SaleCondition3 saleCondition3() {
        return SaleCondition3.get(saleCondition3Raw());
    }

    /**
     * The sale condition code level 3, Extended Hours Type, the extended trading hour sale condition from the Cts
     *
     * @return the value as it was sent
     */
    public char saleCondition3Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_3_OFFSET) & 0xFF);
    }

    /**
     * The sale condition code level 4, Sro Trade Detail Type, the self regulatory organization trade reporting category
     *
     * @return the value, or null when the protocol declares none for {@link #saleCondition4Raw()}
     */
    public SaleCondition4 saleCondition4() {
        return SaleCondition4.get(saleCondition4Raw());
    }

    /**
     * The sale condition code level 4, Sro Trade Detail Type, the self regulatory organization trade reporting category
     *
     * @return the value as it was sent
     */
    public char saleCondition4Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_4_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", securityId=").append(securityId());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", tradeQty=").append(tradeQty());
        builder.append(", lastPrice=").append(lastPrice());
        SaleCondition1 saleCondition1 = saleCondition1();
        if (saleCondition1 == null) {
            builder.append(", saleCondition1=").append(saleCondition1Raw());
        }
        else {
            builder.append(", saleCondition1=").append(saleCondition1.name());
        }
        SaleCondition2 saleCondition2 = saleCondition2();
        if (saleCondition2 == null) {
            builder.append(", saleCondition2=").append(saleCondition2Raw());
        }
        else {
            builder.append(", saleCondition2=").append(saleCondition2.name());
        }
        SaleCondition3 saleCondition3 = saleCondition3();
        if (saleCondition3 == null) {
            builder.append(", saleCondition3=").append(saleCondition3Raw());
        }
        else {
            builder.append(", saleCondition3=").append(saleCondition3.name());
        }
        SaleCondition4 saleCondition4 = saleCondition4();
        if (saleCondition4 == null) {
            builder.append(", saleCondition4=").append(saleCondition4Raw());
        }
        else {
            builder.append(", saleCondition4=").append(saleCondition4.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
